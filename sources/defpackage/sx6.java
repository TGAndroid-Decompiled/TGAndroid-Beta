package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;
public final class sx6 implements Runnable {
    public final byte a;
    public final uz6 b;
    public final long c;

    public sx6(uz6 uz6Var, long j, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = j;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        uz6 uz6Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                kp6 kp6Var = uz6Var.z1;
                ArrayList arrayList = (ArrayList) kp6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        int i3 = uz6Var.currentAccount;
                        dn7 a = dn7.a(j, fc7.f2(i3, (TLRPC.Message) arrayList.get(i2), bf2.b0(i3, j), false));
                        uz6Var.A1.remove(a);
                        uz6Var.getNotificationCenter().k(72, null, a);
                    }
                }
                kp6Var.l(j);
                return;
            case 1:
                uz6 uz6Var2 = this.b;
                ArrayList[] arrayListArr = uz6Var2.v0;
                arrayListArr[0].remove(Long.valueOf(j));
                uz6Var2.w0[0].remove(Long.valueOf(j));
                long[] jArr = uz6Var2.q0;
                ArrayList[] arrayListArr2 = uz6Var2.t0;
                jArr[0] = uz6Var2.r(arrayListArr2[0], false);
                uz6Var2.getNotificationCenter().k(65, new Object[0]);
                uz6Var2.L1(false, arrayListArr2[0], arrayListArr[0], uz6Var2.r0[0], jArr[0], uz6Var2.s0);
                return;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final uz6 uz6Var3 = this.b;
                uz6Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = uz6Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && uz6Var3.getUserConfig().E != 0) {
                        d = i - uz6Var3.getUserConfig().E;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                final double d2 = d;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        uz6 uz6Var4;
                        long j3;
                        TLRPC.TL_topPeer tL_topPeer;
                        int i5 = 0;
                        while (true) {
                            uz6Var4 = uz6.this;
                            int size = uz6Var4.j1.size();
                            j3 = j2;
                            if (i5 < size) {
                                tL_topPeer = (TLRPC.TL_topPeer) uz6Var4.j1.get(i5);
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
                            uz6Var4.j1.add(tL_topPeer);
                        }
                        tL_topPeer.rating = Math.exp(d2 / uz6Var4.getMessagesController().U2) + tL_topPeer.rating;
                        Collections.sort(uz6Var4.j1, new ig6((byte) 7));
                        uz6Var4.getMessagesStorage().a.b(new jy6(uz6Var4, j3, 0, tL_topPeer.rating));
                        uz6Var4.getNotificationCenter().k(xw7.U0, new Object[0]);
                    }
                });
                return;
            default:
                uz6Var.q1.l(j);
                return;
        }
    }
}
