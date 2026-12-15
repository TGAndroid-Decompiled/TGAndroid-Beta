package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class sj6 implements Runnable {
    public final byte a;
    public final bk6 b;

    public sj6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                bk6 bk6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = bk6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = bk6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            ab7 ab7Var = new ab7(bk6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = ab7Var;
                            zl7.d(ab7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = si3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (si3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        bk6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    bk6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    bg4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    bm.f3(new gb5(bk6Var2, arrayList2, arrayList3, arrayList, (byte) 15));
                    return;
                }
                return;
            case 1:
                bk6Var.J.clear();
                bk6Var.K.b();
                bk6.s();
                rv7.e().k(286, new Object[0]);
                return;
            case 2:
                bk6Var.I = 0L;
                bk6Var.G.clear();
                bk6Var.a.b();
                bk6Var.b.clear();
                bk6Var.s = null;
                bk6Var.r(true);
                return;
            case 3:
                bk6Var.L = Boolean.FALSE;
                try {
                    ((chd) ((xl4) bk6Var.N).b).g();
                    bk6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                bk6 f = bk6.f(bk6Var.getAccountInstance().a);
                bk6Var.getNotificationCenter().a(f, 1);
                bk6Var.getNotificationCenter().a(f, 7);
                bk6Var.getNotificationCenter().a(f, 52);
                return;
            case 5:
                ArrayList arrayList6 = bk6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    ak6 ak6Var = (ak6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = bk6Var.getMessagesController().j1(ak6Var.a);
                    tL_messages_editMessage.id = ak6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    bk6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new tj6(bk6Var, (byte) 0));
                }
                arrayList6.clear();
                bk6Var.a.b();
                bk6Var.l(null, 2);
                bk6Var.r(true);
                bm.f3(new sj6(bk6Var, (byte) 1));
                return;
            default:
                bk6Var.a(true);
                return;
        }
    }
}
