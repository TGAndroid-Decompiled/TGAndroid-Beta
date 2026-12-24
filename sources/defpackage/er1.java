package defpackage;

import android.text.style.CharacterStyle;
public final class er1 extends r11 {
    public final byte d;
    public final int e;
    public final yd2 f;
    public final zv1 g;
    public final Object h;

    public er1(zv1 zv1Var, int i, Object obj, yd2 yd2Var, byte b) {
        this.d = b;
        this.g = zv1Var;
        this.e = i;
        this.h = obj;
        this.f = yd2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    bm.h3(new be(this, this.e, (byte) 15), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    bm.h3(new be(this, this.e, (byte) 18), 240L);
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
        zv1 zv1Var = this.g;
        switch (b) {
            case 0:
                zv1Var.Ac = i;
                zv1Var.Bc = 1;
                zv1Var.Cc = (CharacterStyle) obj;
                yd2Var.invalidate();
                return;
            default:
                zv1Var.Ac = i;
                zv1Var.Bc = 3;
                zv1Var.Dc = (String) obj;
                yd2Var.invalidate();
                return;
        }
    }
}
