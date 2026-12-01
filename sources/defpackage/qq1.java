package defpackage;

import android.text.style.CharacterStyle;
public final class qq1 extends x01 {
    public final byte d;
    public final int e;
    public final yc2 f;
    public final ov1 g;
    public final Object h;

    public qq1(ov1 ov1Var, int i, Object obj, yc2 yc2Var, byte b) {
        this.d = b;
        this.g = ov1Var;
        this.e = i;
        this.h = obj;
        this.f = yc2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    gl.e3(new yd(this, this.e, (byte) 14), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    gl.e3(new yd(this, this.e, (byte) 17), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        yc2 yc2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        ov1 ov1Var = this.g;
        switch (b) {
            case 0:
                ov1Var.pc = i;
                ov1Var.qc = 1;
                ov1Var.rc = (CharacterStyle) obj;
                yc2Var.invalidate();
                return;
            default:
                ov1Var.pc = i;
                ov1Var.qc = 3;
                ov1Var.sc = (String) obj;
                yc2Var.invalidate();
                return;
        }
    }
}
