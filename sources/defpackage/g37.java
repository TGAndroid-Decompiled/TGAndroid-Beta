package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;
public final class g37 implements Runnable {
    public final byte a;
    public final i57 b;
    public final long c;

    public g37(i57 i57Var, long j, byte b) {
        this.a = b;
        this.b = i57Var;
        this.c = j;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        i57 i57Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                jv6 jv6Var = i57Var.C1;
                ArrayList arrayList = (ArrayList) jv6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        int i3 = i57Var.currentAccount;
                        ps7 a = ps7.a(j, qh7.i2(i3, (TLRPC.Message) arrayList.get(i2), fh2.b0(i3, j), false));
                        i57Var.D1.remove(a);
                        i57Var.getNotificationCenter().k(72, null, a);
                    }
                }
                jv6Var.l(j);
                return;
            case 1:
                i57 i57Var2 = this.b;
                ArrayList[] arrayListArr = i57Var2.y0;
                arrayListArr[0].remove(Long.valueOf(j));
                i57Var2.z0[0].remove(Long.valueOf(j));
                long[] jArr = i57Var2.t0;
                ArrayList[] arrayListArr2 = i57Var2.w0;
                jArr[0] = i57Var2.r(arrayListArr2[0], false);
                i57Var2.getNotificationCenter().k(65, new Object[0]);
                i57Var2.L1(false, arrayListArr2[0], arrayListArr[0], i57Var2.u0[0], jArr[0], i57Var2.v0);
                return;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final i57 i57Var3 = this.b;
                i57Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = i57Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && i57Var3.getUserConfig().H != 0) {
                        d = i - i57Var3.getUserConfig().H;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                final double d2 = d;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        i57 i57Var4;
                        long j3;
                        TLRPC.TL_topPeer tL_topPeer;
                        int i5 = 0;
                        while (true) {
                            i57Var4 = i57.this;
                            int size = i57Var4.m1.size();
                            j3 = j2;
                            if (i5 < size) {
                                tL_topPeer = (TLRPC.TL_topPeer) i57Var4.m1.get(i5);
                                if (tL_topPeer.peer.user_id == j3) {
                                    break;
                                }
                                i5++;
                            } else {
                                tL_topPeer = null;
                                break;
                            }
                        }
                        if (tL_topPeer == null) {
                            tL_topPeer = new TLRPC.TL_topPeer();
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_topPeer.peer = tL_peerUser;
                            tL_peerUser.user_id = j3;
                            i57Var4.m1.add(tL_topPeer);
                        }
                        tL_topPeer.rating = Math.exp(d2 / i57Var4.getMessagesController().X2) + tL_topPeer.rating;
                        Collections.sort(i57Var4.m1, new gm6((byte) 7));
                        i57Var4.getMessagesStorage().a.b(new x37(i57Var4, j3, 0, tL_topPeer.rating));
                        i57Var4.getNotificationCenter().k(v28.U0, new Object[0]);
                    }
                });
                return;
            default:
                i57Var.t1.l(j);
                return;
        }
    }
}
