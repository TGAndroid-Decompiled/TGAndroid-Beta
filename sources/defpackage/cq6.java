package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class cq6 implements Runnable {
    public final byte a;
    public final lq6 b;

    public cq6(lq6 lq6Var, byte b) {
        this.a = b;
        this.b = lq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lq6 lq6Var = this.b;
        switch (b) {
            case 0:
                lq6 lq6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = lq6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = lq6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            vh7 vh7Var = new vh7(lq6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = vh7Var;
                            at7.d(vh7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = dm3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (dm3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        lq6Var2.getMessagesStorage().S(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    lq6Var2.getMessagesStorage().n0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    an.h3(new oi5(lq6Var2, arrayList2, arrayList3, arrayList, (byte) 13));
                    return;
                }
                return;
            case 1:
                lq6Var.M.clear();
                lq6Var.N.b();
                lq6.s();
                e38.e().k(290, new Object[0]);
                return;
            case 2:
                lq6Var.L = 0L;
                lq6Var.J.clear();
                lq6Var.a.b();
                lq6Var.b.clear();
                lq6Var.s = null;
                lq6Var.r(true);
                return;
            case 3:
                lq6Var.O = Boolean.FALSE;
                try {
                    ((mdf) ((hk3) lq6Var.Q).b).d();
                    lq6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                lq6 f = lq6.f(lq6Var.getAccountInstance().a);
                lq6Var.getNotificationCenter().a(f, 1);
                lq6Var.getNotificationCenter().a(f, 7);
                lq6Var.getNotificationCenter().a(f, 52);
                return;
            case 5:
                ArrayList arrayList6 = lq6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    kq6 kq6Var = (kq6) arrayList6.get(i);
                    a5d a5dVar = new a5d();
                    a5dVar.peer = lq6Var.getMessagesController().n1(kq6Var.a);
                    a5dVar.id = kq6Var.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    a5dVar.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    lq6Var.getConnectionsManager().sendRequest(a5dVar, new dq6(lq6Var, (byte) 0));
                }
                arrayList6.clear();
                lq6Var.a.b();
                lq6Var.l(null, 2);
                lq6Var.r(true);
                an.h3(new cq6(lq6Var, (byte) 1));
                return;
            default:
                lq6Var.a(true);
                return;
        }
    }
}
