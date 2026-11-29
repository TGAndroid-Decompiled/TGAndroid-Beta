package defpackage;

import android.text.style.CharacterStyle;
public final class cr1 extends l11 {
    public final byte d;
    public final int e;
    public final bd2 f;
    public final zv1 g;
    public final Object h;

    public cr1(zv1 zv1Var, int i, Object obj, bd2 bd2Var, byte b) {
        this.d = b;
        this.g = zv1Var;
        this.e = i;
        this.h = obj;
        this.f = bd2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    hm.d3(new ze(this, this.e, (byte) 14), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    hm.d3(new ze(this, this.e, (byte) 17), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        bd2 bd2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        zv1 zv1Var = this.g;
        switch (b) {
            case 0:
                zv1Var.oc = i;
                zv1Var.pc = 1;
                zv1Var.qc = (CharacterStyle) obj;
                bd2Var.invalidate();
                return;
            default:
                zv1Var.oc = i;
                zv1Var.pc = 3;
                zv1Var.rc = (String) obj;
                bd2Var.invalidate();
                return;
        }
    }
}
