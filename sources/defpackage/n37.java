package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n37 implements Runnable {
    public final byte a;
    public final q57 b;
    public final long c;

    public n37(q57 q57Var, long j, byte b) {
        this.a = b;
        this.b = q57Var;
        this.c = j;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        q57 q57Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                fv6 fv6Var = q57Var.C1;
                ArrayList arrayList = (ArrayList) fv6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        int i3 = q57Var.currentAccount;
                        zs7 a = zs7.a(j, vh7.i2(i3, (TLRPC.Message) arrayList.get(i2), yg2.b0(i3, j), false));
                        q57Var.D1.remove(a);
                        q57Var.getNotificationCenter().k(72, null, a);
                    }
                }
                fv6Var.l(j);
                return;
            case 1:
                q57 q57Var2 = this.b;
                ArrayList[] arrayListArr = q57Var2.y0;
                arrayListArr[0].remove(Long.valueOf(j));
                q57Var2.z0[0].remove(Long.valueOf(j));
                long[] jArr = q57Var2.t0;
                ArrayList[] arrayListArr2 = q57Var2.w0;
                jArr[0] = q57Var2.r(arrayListArr2[0], false);
                q57Var2.getNotificationCenter().k(65, new Object[0]);
                q57Var2.L1(false, arrayListArr2[0], arrayListArr[0], q57Var2.u0[0], jArr[0], q57Var2.v0);
                return;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final q57 q57Var3 = this.b;
                q57Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = q57Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && q57Var3.getUserConfig().H != 0) {
                        d = i - q57Var3.getUserConfig().H;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                final double d2 = d;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        q57 q57Var4;
                        long j3;
                        t9c t9cVar;
                        int i5 = 0;
                        while (true) {
                            q57Var4 = q57.this;
                            int size = q57Var4.m1.size();
                            j3 = j2;
                            if (i5 < size) {
                                t9cVar = (t9c) q57Var4.m1.get(i5);
                                if (t9cVar.peer.user_id == j3) {
                                    break;
                                }
                                i5++;
                            } else {
                                t9cVar = 0;
                                break;
                            }
                        }
                        if (t9cVar == 0) {
                            t9cVar = new TLObject();
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            t9cVar.peer = tL_peerUser;
                            tL_peerUser.user_id = j3;
                            q57Var4.m1.add(t9cVar);
                        }
                        t9cVar.rating = Math.exp(d2 / q57Var4.getMessagesController().X2) + t9cVar.rating;
                        Collections.sort(q57Var4.m1, new cm6((byte) 7));
                        q57Var4.getMessagesStorage().a.b(new e47(q57Var4, j3, 0, t9cVar.rating));
                        q57Var4.getNotificationCenter().k(e38.U0, new Object[0]);
                    }
                });
                return;
            default:
                q57Var.t1.l(j);
                return;
        }
    }
}
