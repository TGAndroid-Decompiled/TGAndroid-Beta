package defpackage;

import android.text.style.CharacterStyle;
public final class tq1 extends t11 {
    public final byte d;
    public final int e;
    public final hc2 f;
    public final wu1 g;
    public final Object h;

    public tq1(wu1 wu1Var, int i, Object obj, hc2 hc2Var, byte b) {
        this.d = b;
        this.g = wu1Var;
        this.e = i;
        this.h = obj;
        this.f = hc2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    pm.i3(new ze(this, this.e, (byte) 15), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    pm.i3(new ze(this, this.e, (byte) 18), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        hc2 hc2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        wu1 wu1Var = this.g;
        switch (b) {
            case 0:
                wu1Var.Gc = i;
                wu1Var.Hc = 1;
                wu1Var.Ic = (CharacterStyle) obj;
                hc2Var.invalidate();
                return;
            default:
                wu1Var.Gc = i;
                wu1Var.Hc = 3;
                wu1Var.Jc = (String) obj;
                hc2Var.invalidate();
                return;
        }
    }
}
