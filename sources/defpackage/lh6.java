package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class lh6 implements Runnable {
    public final byte a;
    public final uh6 b;

    public lh6(uh6 uh6Var, byte b) {
        this.a = b;
        this.b = uh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uh6 uh6Var = this.b;
        switch (b) {
            case 0:
                uh6 uh6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = uh6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = uh6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            e97 e97Var = new e97(uh6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = e97Var;
                            ak7.d(e97Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = uh3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (uh3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        uh6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    uh6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    pl.e3(new ia5(uh6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    return;
                }
                return;
            case 1:
                uh6Var.J.clear();
                uh6Var.K.b();
                uh6.s();
                rt7.e().k(286, new Object[0]);
                return;
            case 2:
                uh6Var.I = 0L;
                uh6Var.G.clear();
                uh6Var.a.b();
                uh6Var.b.clear();
                uh6Var.s = null;
                uh6Var.r(true);
                return;
            case 3:
                uh6Var.L = Boolean.FALSE;
                try {
                    ((jed) ((qj4) uh6Var.N).b).d();
                    uh6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                uh6 f = uh6.f(uh6Var.getAccountInstance().a);
                uh6Var.getNotificationCenter().a(f, 1);
                uh6Var.getNotificationCenter().a(f, 7);
                uh6Var.getNotificationCenter().a(f, 52);
                return;
            case 5:
                ArrayList arrayList6 = uh6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    th6 th6Var = (th6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = uh6Var.getMessagesController().j1(th6Var.a);
                    tL_messages_editMessage.id = th6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    uh6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new mh6(uh6Var, (byte) 0));
                }
                arrayList6.clear();
                uh6Var.a.b();
                uh6Var.l(null, 2);
                uh6Var.r(true);
                pl.e3(new lh6(uh6Var, (byte) 1));
                return;
            default:
                uh6Var.a(true);
                return;
        }
    }
}
