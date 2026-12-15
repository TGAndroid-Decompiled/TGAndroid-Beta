package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;
public final class nw6 implements Runnable {
    public final byte a;
    public final my6 b;
    public final long c;

    public nw6(my6 my6Var, long j, byte b) {
        this.a = b;
        this.b = my6Var;
        this.c = j;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        my6 my6Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                ro6 ro6Var = my6Var.z1;
                ArrayList arrayList = (ArrayList) ro6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        int i3 = my6Var.currentAccount;
                        vl7 a = vl7.a(j, xa7.c2(i3, (TLRPC.Message) arrayList.get(i2), bf2.b0(i3, j), false));
                        my6Var.A1.remove(a);
                        my6Var.getNotificationCenter().k(72, null, a);
                    }
                }
                ro6Var.l(j);
                return;
            case 1:
                my6 my6Var2 = this.b;
                ArrayList[] arrayListArr = my6Var2.v0;
                arrayListArr[0].remove(Long.valueOf(j));
                my6Var2.w0[0].remove(Long.valueOf(j));
                long[] jArr = my6Var2.q0;
                ArrayList[] arrayListArr2 = my6Var2.t0;
                jArr[0] = my6Var2.q(arrayListArr2[0], false);
                my6Var2.getNotificationCenter().k(65, new Object[0]);
                my6Var2.K1(false, arrayListArr2[0], arrayListArr[0], my6Var2.r0[0], jArr[0], my6Var2.s0);
                return;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final my6 my6Var3 = this.b;
                my6Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = my6Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && my6Var3.getUserConfig().E != 0) {
                        d = i - my6Var3.getUserConfig().E;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                final double d2 = d;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        my6 my6Var4;
                        long j3;
                        TLRPC.TL_topPeer tL_topPeer;
                        int i5 = 0;
                        while (true) {
                            my6Var4 = my6.this;
                            int size = my6Var4.j1.size();
                            j3 = j2;
                            if (i5 < size) {
                                tL_topPeer = (TLRPC.TL_topPeer) my6Var4.j1.get(i5);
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
                            my6Var4.j1.add(tL_topPeer);
                        }
                        tL_topPeer.rating = Math.exp(d2 / my6Var4.getMessagesController().U2) + tL_topPeer.rating;
                        Collections.sort(my6Var4.j1, new rf6((byte) 7));
                        my6Var4.getMessagesStorage().a.b(new ex6(my6Var4, j3, 0, tL_topPeer.rating));
                        my6Var4.getNotificationCenter().k(ov7.U0, new Object[0]);
                    }
                });
                return;
            default:
                my6Var.q1.l(j);
                return;
        }
    }
}
