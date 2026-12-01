package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;
public final class ot6 implements Runnable {
    public final byte a;
    public final nv6 b;
    public final long c;

    public ot6(nv6 nv6Var, long j, byte b) {
        this.a = b;
        this.b = nv6Var;
        this.c = j;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        nv6 nv6Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                fl6 fl6Var = nv6Var.z1;
                ArrayList arrayList = (ArrayList) fl6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        int i3 = nv6Var.currentAccount;
                        ti7 a = ti7.a(j, z77.b2(i3, (TLRPC.Message) arrayList.get(i2), ae2.b0(i3, j), false));
                        nv6Var.A1.remove(a);
                        nv6Var.getNotificationCenter().k(70, null, a);
                    }
                }
                fl6Var.l(j);
                return;
            case 1:
                nv6 nv6Var2 = this.b;
                ArrayList[] arrayListArr = nv6Var2.v0;
                arrayListArr[0].remove(Long.valueOf(j));
                nv6Var2.w0[0].remove(Long.valueOf(j));
                long[] jArr = nv6Var2.q0;
                ArrayList[] arrayListArr2 = nv6Var2.t0;
                jArr[0] = nv6Var2.q(arrayListArr2[0], false);
                nv6Var2.getNotificationCenter().k(63, new Object[0]);
                nv6Var2.K1(false, arrayListArr2[0], arrayListArr[0], nv6Var2.r0[0], jArr[0], nv6Var2.s0);
                return;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final nv6 nv6Var3 = this.b;
                nv6Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = nv6Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && nv6Var3.getUserConfig().E != 0) {
                        d = i - nv6Var3.getUserConfig().E;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                final double d2 = d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        nv6 nv6Var4;
                        long j3;
                        TLRPC.TL_topPeer tL_topPeer;
                        int i5 = 0;
                        while (true) {
                            nv6Var4 = nv6.this;
                            int size = nv6Var4.j1.size();
                            j3 = j2;
                            if (i5 < size) {
                                tL_topPeer = (TLRPC.TL_topPeer) nv6Var4.j1.get(i5);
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
                            nv6Var4.j1.add(tL_topPeer);
                        }
                        tL_topPeer.rating = Math.exp(d2 / nv6Var4.getMessagesController().S2) + tL_topPeer.rating;
                        Collections.sort(nv6Var4.j1, new ic6((byte) 6));
                        nv6Var4.getMessagesStorage().a.c(new fu6(nv6Var4, j3, 0, tL_topPeer.rating));
                        nv6Var4.getNotificationCenter().k(kr7.S0, new Object[0]);
                    }
                });
                return;
            default:
                nv6Var.q1.l(j);
                return;
        }
    }
}
