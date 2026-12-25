package defpackage;

import android.text.style.CharacterStyle;
public final class at1 extends j31 {
    public final byte d;
    public final int e;
    public final dg2 f;
    public final wx1 g;
    public final Object h;

    public at1(wx1 wx1Var, int i, Object obj, dg2 dg2Var, byte b) {
        this.d = b;
        this.g = wx1Var;
        this.e = i;
        this.h = obj;
        this.f = dg2Var;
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
        dg2 dg2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        wx1 wx1Var = this.g;
        switch (b) {
            case 0:
                wx1Var.Fc = i;
                wx1Var.Gc = 1;
                wx1Var.Hc = (CharacterStyle) obj;
                dg2Var.invalidate();
                return;
            default:
                wx1Var.Fc = i;
                wx1Var.Gc = 3;
                wx1Var.Ic = (String) obj;
                dg2Var.invalidate();
                return;
        }
    }
}
