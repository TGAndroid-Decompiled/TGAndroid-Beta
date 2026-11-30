package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class n68 implements ggc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final hq7 d;
    public final Object e;
    public final Object f;

    public n68(hq7 hq7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = hq7Var;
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
        hq7 hq7Var = this.d;
        switch (b) {
            case 0:
                ((n78) hq7Var).G0((boolean[]) obj4, this.b, this.c, (k68) obj3, (vxa) obj, (m01) obj2);
                return;
            default:
                sya syaVar = (sya) hq7Var;
                zx4 zx4Var = (zx4) obj3;
                String str = (String) obj2;
                ((m01) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    exa exaVar = syaVar.M2;
                    if (exaVar != null) {
                        if (zx4Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        exaVar.b(this.b, this.c, z);
                    }
                    if (zx4Var != null) {
                        hl.d3(new sx4(zx4Var, (byte) 3));
                        syaVar.O0 = true;
                    }
                    syaVar.dismiss();
                    return;
                }
                return;
        }
    }
}
