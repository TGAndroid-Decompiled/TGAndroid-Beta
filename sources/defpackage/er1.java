package defpackage;

import android.text.style.CharacterStyle;
public final class er1 extends k11 {
    public final byte d;
    public final int e;
    public final md2 f;
    public final cw1 g;
    public final Object h;

    public er1(cw1 cw1Var, int i, Object obj, md2 md2Var, byte b) {
        this.d = b;
        this.g = cw1Var;
        this.e = i;
        this.h = obj;
        this.f = md2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    pl.f3(new he(this, this.e, (byte) 14), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    pl.f3(new he(this, this.e, (byte) 17), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        md2 md2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        cw1 cw1Var = this.g;
        switch (b) {
            case 0:
                cw1Var.pc = i;
                cw1Var.qc = 1;
                cw1Var.rc = (CharacterStyle) obj;
                md2Var.invalidate();
                return;
            default:
                cw1Var.pc = i;
                cw1Var.qc = 3;
                cw1Var.sc = (String) obj;
                md2Var.invalidate();
                return;
        }
    }
}
