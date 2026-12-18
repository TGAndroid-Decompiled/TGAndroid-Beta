package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;
public final class l27 implements Runnable {
    public final byte a;
    public final l47 b;
    public final long c;

    public l27(l47 l47Var, long j, byte b) {
        this.a = b;
        this.b = l47Var;
        this.c = j;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        l47 l47Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                cu6 cu6Var = l47Var.C1;
                ArrayList arrayList = (ArrayList) cu6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        int i3 = l47Var.currentAccount;
                        rr7 a = rr7.a(j, ug7.e2(i3, (TLRPC.Message) arrayList.get(i2), dg2.b0(i3, j), false));
                        l47Var.D1.remove(a);
                        l47Var.getNotificationCenter().k(72, null, a);
                    }
                }
                cu6Var.l(j);
                return;
            case 1:
                l47 l47Var2 = this.b;
                ArrayList[] arrayListArr = l47Var2.y0;
                arrayListArr[0].remove(Long.valueOf(j));
                l47Var2.z0[0].remove(Long.valueOf(j));
                long[] jArr = l47Var2.t0;
                ArrayList[] arrayListArr2 = l47Var2.w0;
                jArr[0] = l47Var2.q(arrayListArr2[0], false);
                l47Var2.getNotificationCenter().k(65, new Object[0]);
                l47Var2.K1(false, arrayListArr2[0], arrayListArr[0], l47Var2.u0[0], jArr[0], l47Var2.v0);
                return;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final l47 l47Var3 = this.b;
                l47Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = l47Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && l47Var3.getUserConfig().H != 0) {
                        d = i - l47Var3.getUserConfig().H;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                final double d2 = d;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        l47 l47Var4;
                        long j3;
                        TLRPC.TL_topPeer tL_topPeer;
                        int i5 = 0;
                        while (true) {
                            l47Var4 = l47.this;
                            int size = l47Var4.m1.size();
                            j3 = j2;
                            if (i5 < size) {
                                tL_topPeer = (TLRPC.TL_topPeer) l47Var4.m1.get(i5);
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
                            l47Var4.m1.add(tL_topPeer);
                        }
                        tL_topPeer.rating = Math.exp(d2 / l47Var4.getMessagesController().X2) + tL_topPeer.rating;
                        Collections.sort(l47Var4.m1, new al6((byte) 7));
                        l47Var4.getMessagesStorage().a.b(new c37(l47Var4, j3, 0, tL_topPeer.rating));
                        l47Var4.getNotificationCenter().k(v18.U0, new Object[0]);
                    }
                });
                return;
            default:
                l47Var.t1.l(j);
                return;
        }
    }
}
