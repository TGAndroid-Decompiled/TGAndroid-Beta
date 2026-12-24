package defpackage;

import android.text.style.CharacterStyle;
public final class ct1 extends l31 {
    public final byte d;
    public final int e;
    public final eg2 f;
    public final yx1 g;
    public final Object h;

    public ct1(yx1 yx1Var, int i, Object obj, eg2 eg2Var, byte b) {
        this.d = b;
        this.g = yx1Var;
        this.e = i;
        this.h = obj;
        this.f = eg2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    cn.h3(new cf(this, this.e, (byte) 15), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    cn.h3(new cf(this, this.e, (byte) 18), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        eg2 eg2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        yx1 yx1Var = this.g;
        switch (b) {
            case 0:
                yx1Var.Fc = i;
                yx1Var.Gc = 1;
                yx1Var.Hc = (CharacterStyle) obj;
                eg2Var.invalidate();
                return;
            default:
                yx1Var.Fc = i;
                yx1Var.Gc = 3;
                yx1Var.Ic = (String) obj;
                eg2Var.invalidate();
                return;
        }
    }
}
