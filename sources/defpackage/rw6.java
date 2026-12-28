package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rw6 implements Runnable {
    public final byte a;
    public final sy6 b;
    public final long c;

    public rw6(sy6 sy6Var, long j, byte b) {
        this.a = b;
        this.b = sy6Var;
        this.c = j;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        sy6 sy6Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                xo6 xo6Var = sy6Var.C1;
                ArrayList arrayList = (ArrayList) xo6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        int i3 = sy6Var.currentAccount;
                        wl7 a = wl7.a(j, xa7.j2(i3, (TLRPC.Message) arrayList.get(i2), pe2.b0(i3, j), false));
                        sy6Var.D1.remove(a);
                        sy6Var.getNotificationCenter().k(72, null, a);
                    }
                }
                xo6Var.l(j);
                return;
            case 1:
                sy6 sy6Var2 = this.b;
                ArrayList[] arrayListArr = sy6Var2.y0;
                arrayListArr[0].remove(Long.valueOf(j));
                sy6Var2.z0[0].remove(Long.valueOf(j));
                long[] jArr = sy6Var2.t0;
                ArrayList[] arrayListArr2 = sy6Var2.w0;
                jArr[0] = sy6Var2.r(arrayListArr2[0], false);
                sy6Var2.getNotificationCenter().k(65, new Object[0]);
                sy6Var2.L1(false, arrayListArr2[0], arrayListArr[0], sy6Var2.u0[0], jArr[0], sy6Var2.v0);
                return;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final sy6 sy6Var3 = this.b;
                sy6Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = sy6Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && sy6Var3.getUserConfig().H != 0) {
                        d = i - sy6Var3.getUserConfig().H;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                final double d2 = d;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        sy6 sy6Var4;
                        long j3;
                        tsc tscVar;
                        int i5 = 0;
                        while (true) {
                            sy6Var4 = sy6.this;
                            int size = sy6Var4.m1.size();
                            j3 = j2;
                            if (i5 < size) {
                                tscVar = (tsc) sy6Var4.m1.get(i5);
                                if (tscVar.peer.user_id == j3) {
                                    break;
                                }
                                i5++;
                            } else {
                                tscVar = 0;
                                break;
                            }
                        }
                        if (tscVar == 0) {
                            tscVar = new TLObject();
                            ?? tLObject = new TLObject();
                            tscVar.peer = tLObject;
                            tLObject.user_id = j3;
                            sy6Var4.m1.add(tscVar);
                        }
                        tscVar.rating = Math.exp(d2 / sy6Var4.getMessagesController().X2) + tscVar.rating;
                        Collections.sort(sy6Var4.m1, new uf6((byte) 9));
                        sy6Var4.getMessagesStorage().a.b(new jx6(sy6Var4, j3, 0, tscVar.rating));
                        sy6Var4.getNotificationCenter().k(yv7.U0, new Object[0]);
                    }
                });
                return;
            default:
                sy6Var.t1.l(j);
                return;
        }
    }
}
