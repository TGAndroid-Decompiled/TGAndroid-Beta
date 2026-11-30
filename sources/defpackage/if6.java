package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class if6 implements Runnable {
    public final byte a;
    public final rf6 b;

    public if6(rf6 rf6Var, byte b) {
        this.a = b;
        this.b = rf6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                rf6 rf6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = rf6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = rf6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            a77 a77Var = new a77(rf6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = a77Var;
                            uh7.d(a77Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = ig3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (ig3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        rf6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    rf6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    hl.d3(new h85(rf6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    return;
                }
                return;
            case 1:
                rf6Var.J.clear();
                rf6Var.K.b();
                rf6.s();
                lq7.e().k(284, new Object[0]);
                return;
            case 2:
                rf6Var.I = 0L;
                rf6Var.G.clear();
                rf6Var.a.b();
                rf6Var.b.clear();
                rf6Var.s = null;
                rf6Var.r(true);
                return;
            case 3:
                rf6Var.L = Boolean.FALSE;
                try {
                    ((sad) ((h44) rf6Var.N).b).d();
                    rf6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                rf6 f = rf6.f(rf6Var.getAccountInstance().a);
                rf6Var.getNotificationCenter().a(f, 1);
                rf6Var.getNotificationCenter().a(f, 7);
                rf6Var.getNotificationCenter().a(f, 50);
                return;
            case 5:
                ArrayList arrayList6 = rf6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    qf6 qf6Var = (qf6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = rf6Var.getMessagesController().j1(qf6Var.a);
                    tL_messages_editMessage.id = qf6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    rf6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new jf6(rf6Var, (byte) 0));
                }
                arrayList6.clear();
                rf6Var.a.b();
                rf6Var.l(null, 2);
                rf6Var.r(true);
                hl.d3(new if6(rf6Var, (byte) 1));
                return;
            default:
                rf6Var.a(true);
                return;
        }
    }
}
