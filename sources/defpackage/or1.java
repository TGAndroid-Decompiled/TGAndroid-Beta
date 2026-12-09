package defpackage;

import android.text.style.CharacterStyle;
public final class or1 extends u11 {
    public final byte d;
    public final int e;
    public final vd2 f;
    public final kw1 g;
    public final Object h;

    public or1(kw1 kw1Var, int i, Object obj, vd2 vd2Var, byte b) {
        this.d = b;
        this.g = kw1Var;
        this.e = i;
        this.h = obj;
        this.f = vd2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    bm.g3(new be(this, this.e, (byte) 15), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    bm.g3(new be(this, this.e, (byte) 18), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        vd2 vd2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        kw1 kw1Var = this.g;
        switch (b) {
            case 0:
                kw1Var.uc = i;
                kw1Var.vc = 1;
                kw1Var.wc = (CharacterStyle) obj;
                vd2Var.invalidate();
                return;
            default:
                kw1Var.uc = i;
                kw1Var.vc = 3;
                kw1Var.xc = (String) obj;
                vd2Var.invalidate();
                return;
        }
    }
}
