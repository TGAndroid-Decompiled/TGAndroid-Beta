package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;
public final class iu6 implements Runnable {
    public final byte a;
    public final hw6 b;
    public final long c;

    public iu6(hw6 hw6Var, long j, byte b) {
        this.a = b;
        this.b = hw6Var;
        this.c = j;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        hw6 hw6Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                am6 am6Var = hw6Var.z1;
                ArrayList arrayList = (ArrayList) am6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        int i3 = hw6Var.currentAccount;
                        oj7 a = oj7.a(j, t87.b2(i3, (TLRPC.Message) arrayList.get(i2), ne2.b0(i3, j), false));
                        hw6Var.A1.remove(a);
                        hw6Var.getNotificationCenter().k(70, null, a);
                    }
                }
                am6Var.l(j);
                return;
            case 1:
                hw6 hw6Var2 = this.b;
                ArrayList[] arrayListArr = hw6Var2.v0;
                arrayListArr[0].remove(Long.valueOf(j));
                hw6Var2.w0[0].remove(Long.valueOf(j));
                long[] jArr = hw6Var2.q0;
                ArrayList[] arrayListArr2 = hw6Var2.t0;
                jArr[0] = hw6Var2.q(arrayListArr2[0], false);
                hw6Var2.getNotificationCenter().k(63, new Object[0]);
                hw6Var2.K1(false, arrayListArr2[0], arrayListArr[0], hw6Var2.r0[0], jArr[0], hw6Var2.s0);
                return;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final hw6 hw6Var3 = this.b;
                hw6Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = hw6Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && hw6Var3.getUserConfig().E != 0) {
                        d = i - hw6Var3.getUserConfig().E;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                final double d2 = d;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        hw6 hw6Var4;
                        long j3;
                        TLRPC.TL_topPeer tL_topPeer;
                        int i5 = 0;
                        while (true) {
                            hw6Var4 = hw6.this;
                            int size = hw6Var4.j1.size();
                            j3 = j2;
                            if (i5 < size) {
                                tL_topPeer = (TLRPC.TL_topPeer) hw6Var4.j1.get(i5);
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
                            hw6Var4.j1.add(tL_topPeer);
                        }
                        tL_topPeer.rating = Math.exp(d2 / hw6Var4.getMessagesController().S2) + tL_topPeer.rating;
                        Collections.sort(hw6Var4.j1, new dd6((byte) 6));
                        hw6Var4.getMessagesStorage().a.c(new zu6(hw6Var4, j3, 0, tL_topPeer.rating));
                        hw6Var4.getNotificationCenter().k(es7.S0, new Object[0]);
                    }
                });
                return;
            default:
                hw6Var.q1.l(j);
                return;
        }
    }
}
