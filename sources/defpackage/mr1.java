package defpackage;

import android.text.style.CharacterStyle;
public final class mr1 extends u11 {
    public final byte d;
    public final int e;
    public final td2 f;
    public final hw1 g;
    public final Object h;

    public mr1(hw1 hw1Var, int i, Object obj, td2 td2Var, byte b) {
        this.d = b;
        this.g = hw1Var;
        this.e = i;
        this.h = obj;
        this.f = td2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    am.g3(new ae(this, this.e, (byte) 16), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    am.g3(new ae(this, this.e, (byte) 18), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        td2 td2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        hw1 hw1Var = this.g;
        switch (b) {
            case 0:
                hw1Var.yc = i;
                hw1Var.zc = 1;
                hw1Var.Ac = (CharacterStyle) obj;
                td2Var.invalidate();
                return;
            default:
                hw1Var.yc = i;
                hw1Var.zc = 3;
                hw1Var.Bc = (String) obj;
                td2Var.invalidate();
                return;
        }
    }
}
