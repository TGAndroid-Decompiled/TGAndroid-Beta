package defpackage;

import org.telegram.tgnet.TLObject;
public final class oh7 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final TLObject f;

    public oh7(wi7 wi7Var, long j, boolean z, h4c h4cVar, long j2) {
        this.e = wi7Var;
        this.b = j;
        this.d = z;
        this.f = h4cVar;
        this.c = j2;
    }

    @Override
    public final void run() {
        nnc nncVar;
        byte b = this.a;
        TLObject tLObject = this.f;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((wi7) obj).getMessagesController().P3(this.b, this.d, (h4c) tLObject, this.c);
                return;
            default:
                l0b l0bVar = (l0b) obj;
                int i = l0bVar.a;
                if (loa.d(flb.boolTrue, tLObject)) {
                    long j = this.b;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    long j2 = this.c;
                    if (i2 != 0) {
                        l0bVar.a0(-j, j2, this.d);
                        return;
                    }
                    t8d c2 = gg7.w1(i).c2(j2);
                    if (c2 != null && (nncVar = c2.settings) != null) {
                        nncVar.flags &= -16385;
                        nncVar.charge_paid_message_stars = 0L;
                    }
                    gg7.w1(i).c4.edit().putLong(zo6.n(j2, "dialog_bar_paying_"), 0L).apply();
                    gg7.w1(i).l3(gg7.w1(i).b2(Long.valueOf(j2)), gg7.w1(i).O0(Long.valueOf(-j2)), true);
                    uv2.r(i).D(true);
                    ws7.f(i).k(246, Long.valueOf(j2));
                    return;
                }
                return;
        }
    }

    public oh7(l0b l0bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = l0bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
