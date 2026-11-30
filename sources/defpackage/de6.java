package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class de6 implements Runnable {
    public final byte a;
    public final me6 b;

    public de6(me6 me6Var, byte b) {
        this.a = b;
        this.b = me6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        me6 me6Var = this.b;
        switch (b) {
            case 0:
                me6 me6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = me6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = me6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            y57 y57Var = new y57(me6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = y57Var;
                            rg7.d(y57Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = fg3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (fg3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        me6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    me6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    gl.d3(new d75(me6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    return;
                }
                return;
            case 1:
                me6Var.J.clear();
                me6Var.K.b();
                me6.s();
                ep7.e().k(284, new Object[0]);
                return;
            case 2:
                me6Var.I = 0L;
                me6Var.G.clear();
                me6Var.a.b();
                me6Var.b.clear();
                me6Var.s = null;
                me6Var.r(true);
                return;
            case 3:
                me6Var.L = Boolean.FALSE;
                try {
                    ((a9d) ((jj3) me6Var.N).b).d();
                    me6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                me6 f = me6.f(me6Var.getAccountInstance().a);
                me6Var.getNotificationCenter().a(f, 1);
                me6Var.getNotificationCenter().a(f, 7);
                me6Var.getNotificationCenter().a(f, 50);
                return;
            case 5:
                ArrayList arrayList6 = me6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    le6 le6Var = (le6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = me6Var.getMessagesController().j1(le6Var.a);
                    tL_messages_editMessage.id = le6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    me6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new ee6(me6Var, (byte) 0));
                }
                arrayList6.clear();
                me6Var.a.b();
                me6Var.l(null, 2);
                me6Var.r(true);
                gl.d3(new de6(me6Var, (byte) 1));
                return;
            default:
                me6Var.a(true);
                return;
        }
    }
}
