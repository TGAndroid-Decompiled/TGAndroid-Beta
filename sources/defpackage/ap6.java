package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class ap6 implements Runnable {
    public final byte a;
    public final jp6 b;

    public ap6(jp6 jp6Var, byte b) {
        this.a = b;
        this.b = jp6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                jp6 jp6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = jp6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = jp6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            ug7 ug7Var = new ug7(jp6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = ug7Var;
                            sr7.d(ug7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = gl3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (gl3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        jp6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    jp6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    cm.f3(new yf5(jp6Var2, arrayList2, arrayList3, arrayList, (byte) 15));
                    return;
                }
                return;
            case 1:
                jp6Var.M.clear();
                jp6Var.N.b();
                jp6.s();
                v18.e().k(286, new Object[0]);
                return;
            case 2:
                jp6Var.L = 0L;
                jp6Var.J.clear();
                jp6Var.a.b();
                jp6Var.b.clear();
                jp6Var.s = null;
                jp6Var.r(true);
                return;
            case 3:
                jp6Var.O = Boolean.FALSE;
                try {
                    ((trd) ((kn4) jp6Var.Q).a).d();
                    jp6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                jp6 f = jp6.f(jp6Var.getAccountInstance().a);
                jp6Var.getNotificationCenter().a(f, 1);
                jp6Var.getNotificationCenter().a(f, 7);
                jp6Var.getNotificationCenter().a(f, 52);
                return;
            case 5:
                ArrayList arrayList6 = jp6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    ip6 ip6Var = (ip6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = jp6Var.getMessagesController().j1(ip6Var.a);
                    tL_messages_editMessage.id = ip6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    jp6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new bp6(jp6Var, (byte) 0));
                }
                arrayList6.clear();
                jp6Var.a.b();
                jp6Var.l(null, 2);
                jp6Var.r(true);
                cm.f3(new ap6(jp6Var, (byte) 1));
                return;
            default:
                jp6Var.a(true);
                return;
        }
    }
}
