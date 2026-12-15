package defpackage;

import android.text.style.CharacterStyle;
public final class kr1 extends u11 {
    public final byte d;
    public final int e;
    public final yd2 f;
    public final gw1 g;
    public final Object h;

    public kr1(gw1 gw1Var, int i, Object obj, yd2 yd2Var, byte b) {
        this.d = b;
        this.g = gw1Var;
        this.e = i;
        this.h = obj;
        this.f = yd2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    bm.g3(new be(this, this.e, (byte) 16), 240L);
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
        yd2 yd2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        gw1 gw1Var = this.g;
        switch (b) {
            case 0:
                gw1Var.xc = i;
                gw1Var.yc = 1;
                gw1Var.zc = (CharacterStyle) obj;
                yd2Var.invalidate();
                return;
            default:
                gw1Var.xc = i;
                gw1Var.yc = 3;
                gw1Var.Ac = (String) obj;
                yd2Var.invalidate();
                return;
        }
    }
}
