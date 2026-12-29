package defpackage;

import android.text.style.CharacterStyle;
public final class mr1 extends e21 {
    public final byte d;
    public final int e;
    public final pd2 f;
    public final yv1 g;
    public final Object h;

    public mr1(yv1 yv1Var, int i, Object obj, pd2 pd2Var, byte b) {
        this.d = b;
        this.g = yv1Var;
        this.e = i;
        this.h = obj;
        this.f = pd2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    nm.i3(new xe(this, this.e, (byte) 15), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    nm.i3(new xe(this, this.e, (byte) 18), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        pd2 pd2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        yv1 yv1Var = this.g;
        switch (b) {
            case 0:
                yv1Var.Gc = i;
                yv1Var.Hc = 1;
                yv1Var.Ic = (CharacterStyle) obj;
                pd2Var.invalidate();
                return;
            default:
                yv1Var.Gc = i;
                yv1Var.Hc = 3;
                yv1Var.Jc = (String) obj;
                pd2Var.invalidate();
                return;
        }
    }
}
