package defpackage;

import org.telegram.tgnet.TLObject;
public final class tl7 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final TLObject f;

    public tl7(cn7 cn7Var, long j, boolean z, g8c g8cVar, long j2) {
        this.e = cn7Var;
        this.b = j;
        this.d = z;
        this.f = g8cVar;
        this.c = j2;
    }

    @Override
    public final void run() {
        clc clcVar;
        byte b = this.a;
        TLObject tLObject = this.f;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((cn7) obj).getMessagesController().P3(this.b, this.d, (g8c) tLObject, this.c);
                return;
            default:
                h7b h7bVar = (h7b) obj;
                int i = h7bVar.a;
                if (mob.d(psb.boolTrue, tLObject)) {
                    long j = this.b;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    long j2 = this.c;
                    if (i2 != 0) {
                        h7bVar.a0(-j, j2, this.d);
                        return;
                    }
                    l2d c2 = mk7.w1(i).c2(j2);
                    if (c2 != null && (clcVar = c2.settings) != null) {
                        clcVar.flags &= -16385;
                        clcVar.charge_paid_message_stars = 0L;
                    }
                    mk7.w1(i).c4.edit().putLong(zt6.n(j2, "dialog_bar_paying_"), 0L).apply();
                    mk7.w1(i).l3(mk7.w1(i).b2(Long.valueOf(j2)), mk7.w1(i).O0(Long.valueOf(-j2)), true);
                    jx2.r(i).D(true);
                    ex7.f(i).k(246, Long.valueOf(j2));
                    return;
                }
                return;
        }
    }

    public tl7(h7b h7bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = h7bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
