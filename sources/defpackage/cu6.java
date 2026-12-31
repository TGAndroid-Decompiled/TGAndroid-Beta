package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLObject;
public final class cu6 implements Runnable {
    public final byte a;
    public final cw6 b;
    public final long c;

    public cu6(cw6 cw6Var, long j, byte b) {
        this.a = b;
        this.b = cw6Var;
        this.c = j;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        cw6 cw6Var = this.b;
        long j = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                bm6 bm6Var = cw6Var.C1;
                ArrayList arrayList = (ArrayList) bm6Var.f(j);
                if (arrayList != null) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        int i4 = cw6Var.currentAccount;
                        vi7 a = vi7.a(j, z77.j2(i4, (fac) arrayList.get(i3), gd2.b0(i4, j), false));
                        cw6Var.D1.remove(a);
                        cw6Var.getNotificationCenter().k(72, null, a);
                    }
                }
                bm6Var.l(j);
                return;
            case 1:
                cw6Var.t1.l(j);
                return;
            case 2:
                cw6 cw6Var2 = this.b;
                ArrayList[] arrayListArr = cw6Var2.y0;
                arrayListArr[0].remove(Long.valueOf(j));
                cw6Var2.z0[0].remove(Long.valueOf(j));
                long[] jArr = cw6Var2.t0;
                ArrayList[] arrayListArr2 = cw6Var2.w0;
                jArr[0] = cw6Var2.r(arrayListArr2[0], false);
                cw6Var2.getNotificationCenter().k(65, new Object[0]);
                cw6Var2.L1(false, arrayListArr2[0], arrayListArr[0], cw6Var2.u0[0], jArr[0], cw6Var2.v0);
                return;
            default:
                final long j2 = this.c;
                final cw6 cw6Var3 = this.b;
                cw6Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = cw6Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i2 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i2 > 0 && cw6Var3.getUserConfig().H != 0) {
                        d = i - cw6Var3.getUserConfig().H;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                final double d2 = d;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        cw6 cw6Var4;
                        long j3;
                        v1d v1dVar;
                        int i5 = 0;
                        while (true) {
                            cw6Var4 = cw6.this;
                            int size = cw6Var4.m1.size();
                            j3 = j2;
                            if (i5 < size) {
                                v1dVar = (v1d) cw6Var4.m1.get(i5);
                                if (v1dVar.peer.user_id == j3) {
                                    break;
                                }
                                i5++;
                            } else {
                                v1dVar = 0;
                                break;
                            }
                        }
                        if (v1dVar == 0) {
                            v1dVar = new TLObject();
                            ?? tLObject = new TLObject();
                            v1dVar.peer = tLObject;
                            tLObject.user_id = j3;
                            cw6Var4.m1.add(v1dVar);
                        }
                        v1dVar.rating = Math.exp(d2 / cw6Var4.getMessagesController().X2) + v1dVar.rating;
                        Collections.sort(cw6Var4.m1, new ic6((byte) 12));
                        cw6Var4.getMessagesStorage().a.b(new uu6(cw6Var4, j3, 0, v1dVar.rating));
                        cw6Var4.getNotificationCenter().k(ws7.U0, new Object[0]);
                    }
                });
                return;
        }
    }
}
