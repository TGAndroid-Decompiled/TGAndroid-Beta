package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class ui6 implements Runnable {
    public final byte a;
    public final dj6 b;

    public ui6(dj6 dj6Var, byte b) {
        this.a = b;
        this.b = dj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                dj6 dj6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = dj6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = dj6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            ca7 ca7Var = new ca7(dj6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = ca7Var;
                            zk7.d(ca7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = fi3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (fi3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        dj6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    dj6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    am.f3(new tb5(dj6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    return;
                }
                return;
            case 1:
                dj6Var.J.clear();
                dj6Var.K.b();
                dj6.s();
                ru7.e().k(286, new Object[0]);
                return;
            case 2:
                dj6Var.I = 0L;
                dj6Var.G.clear();
                dj6Var.a.b();
                dj6Var.b.clear();
                dj6Var.s = null;
                dj6Var.r(true);
                return;
            case 3:
                dj6Var.L = Boolean.FALSE;
                try {
                    ((bfd) ((fj4) dj6Var.N).b).d();
                    dj6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                dj6 f = dj6.f(dj6Var.getAccountInstance().a);
                dj6Var.getNotificationCenter().a(f, 1);
                dj6Var.getNotificationCenter().a(f, 7);
                dj6Var.getNotificationCenter().a(f, 52);
                return;
            case 5:
                ArrayList arrayList6 = dj6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    cj6 cj6Var = (cj6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = dj6Var.getMessagesController().j1(cj6Var.a);
                    tL_messages_editMessage.id = cj6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    dj6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new vi6(dj6Var, (byte) 0));
                }
                arrayList6.clear();
                dj6Var.a.b();
                dj6Var.l(null, 2);
                dj6Var.r(true);
                am.f3(new ui6(dj6Var, (byte) 1));
                return;
            default:
                dj6Var.a(true);
                return;
        }
    }
}
