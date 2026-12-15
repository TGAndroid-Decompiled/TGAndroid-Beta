package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class ac8 implements vmc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final qv7 d;
    public final Object e;
    public final Object f;

    public ac8(qv7 qv7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = qv7Var;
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
        qv7 qv7Var = this.d;
        switch (b) {
            case 0:
                ((ad8) qv7Var).I0((boolean[]) obj4, this.b, this.c, (xb8) obj3, (x3b) obj, (u11) obj2);
                return;
            default:
                v4b v4bVar = (v4b) qv7Var;
                d25 d25Var = (d25) obj3;
                String str = (String) obj2;
                ((u11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    f3b f3bVar = v4bVar.L2;
                    if (f3bVar != null) {
                        if (d25Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        f3bVar.a(this.b, this.c, z);
                    }
                    if (d25Var != null) {
                        bm.f3(new w15(d25Var, (byte) 3));
                        v4bVar.M0 = true;
                    }
                    v4bVar.dismiss();
                    return;
                }
                return;
        }
    }
}
