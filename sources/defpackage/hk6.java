package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_editMessage;
public final class hk6 implements Runnable {
    public final byte a;
    public final qk6 b;

    public hk6(qk6 qk6Var, byte b) {
        this.a = b;
        this.b = qk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qk6 qk6Var = this.b;
        switch (b) {
            case 0:
                qk6 qk6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = qk6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = qk6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            fc7 fc7Var = new fc7(qk6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = fc7Var;
                            en7.d(fc7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = qi3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (qi3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        qk6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    qk6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    bm.g3(new hd5(qk6Var2, arrayList2, arrayList3, arrayList, (byte) 13));
                    return;
                }
                return;
            case 1:
                qk6Var.J.clear();
                qk6Var.K.b();
                qk6.s();
                xw7.e().k(289, new Object[0]);
                return;
            case 2:
                qk6Var.I = 0L;
                qk6Var.G.clear();
                qk6Var.a.b();
                qk6Var.b.clear();
                qk6Var.s = null;
                qk6Var.r(true);
                return;
            case 3:
                qk6Var.L = Boolean.FALSE;
                try {
                    ((qkd) ((gm3) qk6Var.N).b).e();
                    qk6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                qk6 f = qk6.f(qk6Var.getAccountInstance().a);
                qk6Var.getNotificationCenter().a(f, 1);
                qk6Var.getNotificationCenter().a(f, 7);
                qk6Var.getNotificationCenter().a(f, 52);
                return;
            case 5:
                ArrayList arrayList6 = qk6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    pk6 pk6Var = (pk6) arrayList6.get(i);
                    TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                    tLMethod_messages_editMessage.peer = qk6Var.getMessagesController().l1(pk6Var.a);
                    tLMethod_messages_editMessage.id = pk6Var.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tLMethod_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    qk6Var.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new ik6(qk6Var, (byte) 0));
                }
                arrayList6.clear();
                qk6Var.a.b();
                qk6Var.l(null, 2);
                qk6Var.r(true);
                bm.g3(new hk6(qk6Var, (byte) 1));
                return;
            default:
                qk6Var.a(true);
                return;
        }
    }
}
