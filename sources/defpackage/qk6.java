package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class qk6 implements Runnable {
    public final byte a;
    public final zk6 b;

    public qk6(zk6 zk6Var, byte b) {
        this.a = b;
        this.b = zk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                zk6 zk6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = zk6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = zk6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            dc7 dc7Var = new dc7(zk6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = dc7Var;
                            cn7.d(dc7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = gj3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (gj3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        zk6Var2.getMessagesStorage().T(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    zk6Var2.getMessagesStorage().o0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    nm.h3(new me5(zk6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    return;
                }
                return;
            case 1:
                zk6Var.M.clear();
                zk6Var.N.b();
                zk6.s();
                ex7.e().k(290, new Object[0]);
                return;
            case 2:
                zk6Var.L = 0L;
                zk6Var.J.clear();
                zk6Var.a.b();
                zk6Var.b.clear();
                zk6Var.s = null;
                zk6Var.r(true);
                return;
            case 3:
                zk6Var.O = Boolean.FALSE;
                try {
                    ((q7g) ((cf3) zk6Var.Q).b).d();
                    zk6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                zk6 f = zk6.f(zk6Var.getAccountInstance().a);
                zk6Var.getNotificationCenter().a(f, 1);
                zk6Var.getNotificationCenter().a(f, 7);
                zk6Var.getNotificationCenter().a(f, 52);
                return;
            case 5:
                ArrayList arrayList6 = zk6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    yk6 yk6Var = (yk6) arrayList6.get(i);
                    xzd xzdVar = new xzd();
                    xzdVar.peer = zk6Var.getMessagesController().n1(yk6Var.a);
                    xzdVar.id = yk6Var.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    xzdVar.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new x6c((byte) 1);
                    zk6Var.getConnectionsManager().sendRequest(xzdVar, new rk6(zk6Var, (byte) 0));
                }
                arrayList6.clear();
                zk6Var.a.b();
                zk6Var.l(null, 2);
                zk6Var.r(true);
                nm.h3(new qk6(zk6Var, (byte) 1));
                return;
            default:
                zk6Var.a(true);
                return;
        }
    }
}
