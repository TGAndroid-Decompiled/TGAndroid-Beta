package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;
public final class tu6 implements Runnable {
    public final byte a;
    public final sw6 b;
    public final long c;

    public tu6(sw6 sw6Var, long j, byte b) {
        this.a = b;
        this.b = sw6Var;
        this.c = j;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        sw6 sw6Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                lm6 lm6Var = sw6Var.z1;
                ArrayList arrayList = (ArrayList) lm6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        int i3 = sw6Var.currentAccount;
                        zj7 a = zj7.a(j, e97.c2(i3, (TLRPC.Message) arrayList.get(i2), ne2.b0(i3, j), false));
                        sw6Var.A1.remove(a);
                        sw6Var.getNotificationCenter().k(72, null, a);
                    }
                }
                lm6Var.l(j);
                return;
            case 1:
                sw6 sw6Var2 = this.b;
                ArrayList[] arrayListArr = sw6Var2.v0;
                arrayListArr[0].remove(Long.valueOf(j));
                sw6Var2.w0[0].remove(Long.valueOf(j));
                long[] jArr = sw6Var2.q0;
                ArrayList[] arrayListArr2 = sw6Var2.t0;
                jArr[0] = sw6Var2.q(arrayListArr2[0], false);
                sw6Var2.getNotificationCenter().k(65, new Object[0]);
                sw6Var2.K1(false, arrayListArr2[0], arrayListArr[0], sw6Var2.r0[0], jArr[0], sw6Var2.s0);
                return;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final sw6 sw6Var3 = this.b;
                sw6Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = sw6Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && sw6Var3.getUserConfig().E != 0) {
                        d = i - sw6Var3.getUserConfig().E;
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                final double d2 = d;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        sw6 sw6Var4;
                        long j3;
                        TLRPC.TL_topPeer tL_topPeer;
                        int i5 = 0;
                        while (true) {
                            sw6Var4 = sw6.this;
                            int size = sw6Var4.j1.size();
                            j3 = j2;
                            if (i5 < size) {
                                tL_topPeer = (TLRPC.TL_topPeer) sw6Var4.j1.get(i5);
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
                            sw6Var4.j1.add(tL_topPeer);
                        }
                        tL_topPeer.rating = Math.exp(d2 / sw6Var4.getMessagesController().U2) + tL_topPeer.rating;
                        Collections.sort(sw6Var4.j1, new nd6((byte) 6));
                        sw6Var4.getMessagesStorage().a.b(new kv6(sw6Var4, j3, 0, tL_topPeer.rating));
                        sw6Var4.getNotificationCenter().k(rt7.U0, new Object[0]);
                    }
                });
                return;
            default:
                sw6Var.q1.l(j);
                return;
        }
    }
}
