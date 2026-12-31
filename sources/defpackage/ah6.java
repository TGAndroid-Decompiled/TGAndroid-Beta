package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
public final class ah6 implements Runnable {
    public final byte a;
    public final ih6 b;

    public ah6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                ih6 ih6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = ih6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = ih6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            z77 z77Var = new z77(ih6Var2.currentAccount, fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = z77Var;
                            wi7.d(z77Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = nth.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (nth.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        ih6Var2.getMessagesStorage().T(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    ih6Var2.getMessagesStorage().o0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    pm.h3(new tb5(ih6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    return;
                }
                return;
            case 1:
                ih6Var.M.clear();
                ih6Var.N.b();
                ih6.s();
                ws7.e().k(290, new Object[0]);
                return;
            case 2:
                ih6Var.L = 0L;
                ih6Var.J.clear();
                ih6Var.a.b();
                ih6Var.b.clear();
                ih6Var.s = null;
                ih6Var.r(true);
                return;
            case 3:
                ih6Var.O = Boolean.FALSE;
                try {
                    ((gfg) ((lh3) ih6Var.Q).b).d();
                    ih6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                ih6 f = ih6.f(ih6Var.getAccountInstance().a);
                ih6Var.getNotificationCenter().a(f, 1);
                ih6Var.getNotificationCenter().a(f, 7);
                ih6Var.getNotificationCenter().a(f, 52);
                return;
            case 5:
                ArrayList arrayList6 = ih6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    hh6 hh6Var = (hh6) arrayList6.get(i);
                    y8e y8eVar = new y8e();
                    y8eVar.peer = ih6Var.getMessagesController().n1(hh6Var.a);
                    y8eVar.id = hh6Var.b;
                    w2c w2cVar = new w2c((byte) 1);
                    y8eVar.media = w2cVar;
                    w2cVar.stopped = true;
                    w2cVar.geo_point = new b2c((byte) 1);
                    ih6Var.getConnectionsManager().sendRequest(y8eVar, new bh6(ih6Var, (byte) 0));
                }
                arrayList6.clear();
                ih6Var.a.b();
                ih6Var.l(null, 2);
                ih6Var.r(true);
                pm.h3(new ah6(ih6Var, (byte) 1));
                return;
            default:
                ih6Var.a(true);
                return;
        }
    }
}
