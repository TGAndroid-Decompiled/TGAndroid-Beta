package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class bh6 implements Runnable {
    public final byte a;
    public final kh6 b;

    public bh6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                kh6 kh6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = kh6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = kh6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            u87 u87Var = new u87(kh6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = u87Var;
                            pj7.d(u87Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = vh3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (vh3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        kh6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    kh6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    pl.e3(new aa5(kh6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    return;
                }
                return;
            case 1:
                kh6Var.J.clear();
                kh6Var.K.b();
                kh6.s();
                es7.e().k(284, new Object[0]);
                return;
            case 2:
                kh6Var.I = 0L;
                kh6Var.G.clear();
                kh6Var.a.b();
                kh6Var.b.clear();
                kh6Var.s = null;
                kh6Var.r(true);
                return;
            case 3:
                kh6Var.L = Boolean.FALSE;
                try {
                    ((ucd) ((gj4) kh6Var.N).b).d();
                    kh6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                kh6 f = kh6.f(kh6Var.getAccountInstance().a);
                kh6Var.getNotificationCenter().a(f, 1);
                kh6Var.getNotificationCenter().a(f, 7);
                kh6Var.getNotificationCenter().a(f, 50);
                return;
            case 5:
                ArrayList arrayList6 = kh6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    jh6 jh6Var = (jh6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = kh6Var.getMessagesController().j1(jh6Var.a);
                    tL_messages_editMessage.id = jh6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    kh6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new ch6(kh6Var, (byte) 0));
                }
                arrayList6.clear();
                kh6Var.a.b();
                kh6Var.l(null, 2);
                kh6Var.r(true);
                pl.e3(new bh6(kh6Var, (byte) 1));
                return;
            default:
                kh6Var.a(true);
                return;
        }
    }
}
