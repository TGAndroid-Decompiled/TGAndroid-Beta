package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;
public final class u37 implements Runnable {
    public final byte a;
    public final x57 b;
    public final long c;

    public u37(x57 x57Var, long j, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = j;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        x57 x57Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                mv6 mv6Var = x57Var.C1;
                ArrayList arrayList = (ArrayList) mv6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        int i3 = x57Var.currentAccount;
                        dt7 a = dt7.a(j, fi7.i2(i3, (TLRPC.Message) arrayList.get(i2), hh2.b0(i3, j), false));
                        x57Var.D1.remove(a);
                        x57Var.getNotificationCenter().k(72, null, a);
                    }
                }
                mv6Var.l(j);
                return;
            case 1:
                x57 x57Var2 = this.b;
                ArrayList[] arrayListArr = x57Var2.y0;
                arrayListArr[0].remove(Long.valueOf(j));
                x57Var2.z0[0].remove(Long.valueOf(j));
                long[] jArr = x57Var2.t0;
                ArrayList[] arrayListArr2 = x57Var2.w0;
                jArr[0] = x57Var2.r(arrayListArr2[0], false);
                x57Var2.getNotificationCenter().k(65, new Object[0]);
                x57Var2.L1(false, arrayListArr2[0], arrayListArr[0], x57Var2.u0[0], jArr[0], x57Var2.v0);
                return;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final x57 x57Var3 = this.b;
                x57Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = x57Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && x57Var3.getUserConfig().H != 0) {
                        d = i - x57Var3.getUserConfig().H;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                final double d2 = d;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        x57 x57Var4;
                        long j3;
                        TLRPC.TL_topPeer tL_topPeer;
                        int i5 = 0;
                        while (true) {
                            x57Var4 = x57.this;
                            int size = x57Var4.m1.size();
                            j3 = j2;
                            if (i5 < size) {
                                tL_topPeer = (TLRPC.TL_topPeer) x57Var4.m1.get(i5);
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
                            x57Var4.m1.add(tL_topPeer);
                        }
                        tL_topPeer.rating = Math.exp(d2 / x57Var4.getMessagesController().X2) + tL_topPeer.rating;
                        Collections.sort(x57Var4.m1, new jm6((byte) 7));
                        x57Var4.getMessagesStorage().a.b(new l47(x57Var4, j3, 0, tL_topPeer.rating));
                        x57Var4.getNotificationCenter().k(j38.U0, new Object[0]);
                    }
                });
                return;
            default:
                x57Var.t1.l(j);
                return;
        }
    }
}
