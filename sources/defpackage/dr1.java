package defpackage;

import android.text.style.CharacterStyle;
public final class dr1 extends j11 {
    public final byte d;
    public final int e;
    public final ld2 f;
    public final bw1 g;
    public final Object h;

    public dr1(bw1 bw1Var, int i, Object obj, ld2 ld2Var, byte b) {
        this.d = b;
        this.g = bw1Var;
        this.e = i;
        this.h = obj;
        this.f = ld2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    ol.e3(new ge(this, this.e, (byte) 14), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    ol.e3(new ge(this, this.e, (byte) 17), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        ld2 ld2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        bw1 bw1Var = this.g;
        switch (b) {
            case 0:
                bw1Var.pc = i;
                bw1Var.qc = 1;
                bw1Var.rc = (CharacterStyle) obj;
                ld2Var.invalidate();
                return;
            default:
                bw1Var.pc = i;
                bw1Var.qc = 3;
                bw1Var.sc = (String) obj;
                ld2Var.invalidate();
                return;
        }
    }
}
