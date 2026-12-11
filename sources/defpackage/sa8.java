package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class sa8 implements qkc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final nu7 d;
    public final Object e;
    public final Object f;

    public sa8(nu7 nu7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = nu7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        nu7 nu7Var = this.d;
        switch (b) {
            case 0:
                ((sb8) nu7Var).I0((boolean[]) obj4, this.b, this.c, (pa8) obj3, (f2b) obj, (u11) obj2);
                return;
            default:
                d3b d3bVar = (d3b) nu7Var;
                j15 j15Var = (j15) obj3;
                String str = (String) obj2;
                ((u11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    o1b o1bVar = d3bVar.L2;
                    if (o1bVar != null) {
                        if (j15Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        o1bVar.a(this.b, this.c, z);
                    }
                    if (j15Var != null) {
                        am.f3(new c15(j15Var, (byte) 3));
                        d3bVar.M0 = true;
                    }
                    d3bVar.dismiss();
                    return;
                }
                return;
        }
    }
}
