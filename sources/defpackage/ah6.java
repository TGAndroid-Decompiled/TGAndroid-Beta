package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class ah6 implements Runnable {
    public final byte a;
    public final jh6 b;

    public ah6(jh6 jh6Var, byte b) {
        this.a = b;
        this.b = jh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                jh6 jh6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = jh6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = jh6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            t87 t87Var = new t87(jh6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = t87Var;
                            pj7.d(t87Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = uh3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (uh3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        jh6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    jh6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    ol.d3(new z95(jh6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    return;
                }
                return;
            case 1:
                jh6Var.J.clear();
                jh6Var.K.b();
                jh6.s();
                es7.e().k(284, new Object[0]);
                return;
            case 2:
                jh6Var.I = 0L;
                jh6Var.G.clear();
                jh6Var.a.b();
                jh6Var.b.clear();
                jh6Var.s = null;
                jh6Var.r(true);
                return;
            case 3:
                jh6Var.L = Boolean.FALSE;
                try {
                    ((vcd) ((gj4) jh6Var.N).b).d();
                    jh6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                jh6 f = jh6.f(jh6Var.getAccountInstance().a);
                jh6Var.getNotificationCenter().a(f, 1);
                jh6Var.getNotificationCenter().a(f, 7);
                jh6Var.getNotificationCenter().a(f, 50);
                return;
            case 5:
                ArrayList arrayList6 = jh6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    ih6 ih6Var = (ih6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = jh6Var.getMessagesController().j1(ih6Var.a);
                    tL_messages_editMessage.id = ih6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    jh6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new bh6(jh6Var, (byte) 0));
                }
                arrayList6.clear();
                jh6Var.a.b();
                jh6Var.l(null, 2);
                jh6Var.r(true);
                ol.d3(new ah6(jh6Var, (byte) 1));
                return;
            default:
                jh6Var.a(true);
                return;
        }
    }
}
