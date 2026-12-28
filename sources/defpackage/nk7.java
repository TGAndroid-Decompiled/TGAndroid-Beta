package defpackage;

import org.telegram.tgnet.TLObject;
public final class nk7 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final TLObject f;

    public nk7(xl7 xl7Var, long j, boolean z, p5c p5cVar, long j2) {
        this.e = xl7Var;
        this.b = j;
        this.d = z;
        this.f = p5cVar;
        this.c = j2;
    }

    @Override
    public final void run() {
        kic kicVar;
        byte b = this.a;
        TLObject tLObject = this.f;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((xl7) obj).getMessagesController().R3(this.b, this.d, (p5c) tLObject, this.c);
                return;
            default:
                o5b o5bVar = (o5b) obj;
                int i = o5bVar.a;
                if (emb.d(hqb.boolTrue, tLObject)) {
                    long j = this.b;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    long j2 = this.c;
                    if (i2 != 0) {
                        o5bVar.a0(-j, j2, this.d);
                        return;
                    }
                    rzc c2 = gj7.w1(i).c2(j2);
                    if (c2 != null && (kicVar = c2.settings) != null) {
                        kicVar.flags &= -16385;
                        kicVar.charge_paid_message_stars = 0L;
                    }
                    gj7.w1(i).c4.edit().putLong(ss6.n(j2, "dialog_bar_paying_"), 0L).apply();
                    gj7.w1(i).n3(gj7.w1(i).b2(Long.valueOf(j2)), gj7.w1(i).O0(Long.valueOf(-j2)), true);
                    hx2.r(i).D(true);
                    yv7.f(i).k(246, Long.valueOf(j2));
                    return;
                }
                return;
        }
    }

    public nk7(o5b o5bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = o5bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
