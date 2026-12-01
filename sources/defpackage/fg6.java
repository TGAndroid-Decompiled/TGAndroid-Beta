package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class fg6 implements Runnable {
    public final byte a;
    public final og6 b;

    public fg6(og6 og6Var, byte b) {
        this.a = b;
        this.b = og6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        og6 og6Var = this.b;
        switch (b) {
            case 0:
                og6 og6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = og6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = og6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            z77 z77Var = new z77(og6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = z77Var;
                            vi7.d(z77Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = bh3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (bh3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        og6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    og6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    gl.d3(new e95(og6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    return;
                }
                return;
            case 1:
                og6Var.J.clear();
                og6Var.K.b();
                og6.s();
                or7.e().k(284, new Object[0]);
                return;
            case 2:
                og6Var.I = 0L;
                og6Var.G.clear();
                og6Var.a.b();
                og6Var.b.clear();
                og6Var.s = null;
                og6Var.r(true);
                return;
            case 3:
                og6Var.L = Boolean.FALSE;
                try {
                    ((wbd) ((li4) og6Var.N).b).d();
                    og6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                og6 f = og6.f(og6Var.getAccountInstance().a);
                og6Var.getNotificationCenter().a(f, 1);
                og6Var.getNotificationCenter().a(f, 7);
                og6Var.getNotificationCenter().a(f, 50);
                return;
            case 5:
                ArrayList arrayList6 = og6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    ng6 ng6Var = (ng6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = og6Var.getMessagesController().j1(ng6Var.a);
                    tL_messages_editMessage.id = ng6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    og6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new gg6(og6Var, (byte) 0));
                }
                arrayList6.clear();
                og6Var.a.b();
                og6Var.l(null, 2);
                og6Var.r(true);
                gl.d3(new fg6(og6Var, (byte) 1));
                return;
            default:
                og6Var.a(true);
                return;
        }
    }
}
