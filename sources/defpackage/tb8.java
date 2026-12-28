package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class tb8 implements w7f {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final uv7 d;
    public final Object e;
    public final Object f;

    public tb8(uv7 uv7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = uv7Var;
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
        uv7 uv7Var = this.d;
        switch (b) {
            case 0:
                ((uc8) uv7Var).P0((boolean[]) obj4, this.b, this.c, (qb8) obj3, (f2b) obj, (d21) obj2);
                return;
            default:
                c3b c3bVar = (c3b) uv7Var;
                f35 f35Var = (f35) obj3;
                String str = (String) obj2;
                ((d21) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    n1b n1bVar = c3bVar.O2;
                    if (n1bVar != null) {
                        if (f35Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        n1bVar.a(this.b, this.c, z);
                    }
                    if (f35Var != null) {
                        nm.h3(new x25(f35Var, (byte) 3));
                        c3bVar.P0 = true;
                    }
                    c3bVar.dismiss();
                    return;
                }
                return;
        }
    }
}
