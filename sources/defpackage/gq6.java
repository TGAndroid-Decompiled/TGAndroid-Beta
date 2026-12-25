package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_editMessage;
public final class gq6 implements Runnable {
    public final byte a;
    public final pq6 b;

    public gq6(pq6 pq6Var, byte b) {
        this.a = b;
        this.b = pq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pq6 pq6Var = this.b;
        switch (b) {
            case 0:
                pq6 pq6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = pq6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = pq6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            qh7 qh7Var = new qh7(pq6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = qh7Var;
                            qs7.d(qh7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = im3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (im3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        pq6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    pq6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    cn.g3(new ti5(pq6Var2, arrayList2, arrayList3, arrayList, (byte) 13));
                    return;
                }
                return;
            case 1:
                pq6Var.M.clear();
                pq6Var.N.b();
                pq6.s();
                v28.e().k(290, new Object[0]);
                return;
            case 2:
                pq6Var.L = 0L;
                pq6Var.J.clear();
                pq6Var.a.b();
                pq6Var.b.clear();
                pq6Var.s = null;
                pq6Var.r(true);
                return;
            case 3:
                pq6Var.O = Boolean.FALSE;
                try {
                    ((kc5) pq6Var.Q).a.d();
                    pq6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                pq6 f = pq6.f(pq6Var.getAccountInstance().a);
                pq6Var.getNotificationCenter().a(f, 1);
                pq6Var.getNotificationCenter().a(f, 7);
                pq6Var.getNotificationCenter().a(f, 52);
                return;
            case 5:
                ArrayList arrayList6 = pq6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    oq6 oq6Var = (oq6) arrayList6.get(i);
                    TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                    tLMethod_messages_editMessage.peer = pq6Var.getMessagesController().n1(oq6Var.a);
                    tLMethod_messages_editMessage.id = oq6Var.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tLMethod_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    pq6Var.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new hq6(pq6Var, (byte) 0));
                }
                arrayList6.clear();
                pq6Var.a.b();
                pq6Var.l(null, 2);
                pq6Var.r(true);
                cn.g3(new gq6(pq6Var, (byte) 1));
                return;
            default:
                pq6Var.a(true);
                return;
        }
    }
}
