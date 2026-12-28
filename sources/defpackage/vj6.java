package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class vj6 implements Runnable {
    public final byte a;
    public final ek6 b;

    public vj6(ek6 ek6Var, byte b) {
        this.a = b;
        this.b = ek6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                ek6 ek6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = ek6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = ek6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            xa7 xa7Var = new xa7(ek6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = xa7Var;
                            xl7.d(xa7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = fj3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (fj3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        ek6Var2.getMessagesStorage().S(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    ek6Var2.getMessagesStorage().n0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    nm.h3(new ke5(ek6Var2, arrayList2, arrayList3, arrayList, (byte) 13));
                    return;
                }
                return;
            case 1:
                ek6Var.M.clear();
                ek6Var.N.b();
                ek6.s();
                yv7.e().k(290, new Object[0]);
                return;
            case 2:
                ek6Var.L = 0L;
                ek6Var.J.clear();
                ek6Var.a.b();
                ek6Var.b.clear();
                ek6Var.s = null;
                ek6Var.r(true);
                return;
            case 3:
                ek6Var.O = Boolean.FALSE;
                try {
                    ((w3g) ((bf3) ek6Var.Q).b).d();
                    ek6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                ek6 f = ek6.f(ek6Var.getAccountInstance().a);
                ek6Var.getNotificationCenter().a(f, 1);
                ek6Var.getNotificationCenter().a(f, 7);
                ek6Var.getNotificationCenter().a(f, 52);
                return;
            case 5:
                ArrayList arrayList6 = ek6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    dk6 dk6Var = (dk6) arrayList6.get(i);
                    cxd cxdVar = new cxd();
                    cxdVar.peer = ek6Var.getMessagesController().n1(dk6Var.a);
                    cxdVar.id = dk6Var.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    cxdVar.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new g4c((byte) 1);
                    ek6Var.getConnectionsManager().sendRequest(cxdVar, new wj6(ek6Var, (byte) 0));
                }
                arrayList6.clear();
                ek6Var.a.b();
                ek6Var.l(null, 2);
                ek6Var.r(true);
                nm.h3(new vj6(ek6Var, (byte) 1));
                return;
            default:
                ek6Var.a(true);
                return;
        }
    }
}
