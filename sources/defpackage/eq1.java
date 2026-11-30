package defpackage;

import android.text.style.CharacterStyle;
public final class eq1 extends m01 {
    public final byte d;
    public final int e;
    public final fc2 f;
    public final cv1 g;
    public final Object h;

    public eq1(cv1 cv1Var, int i, Object obj, fc2 fc2Var, byte b) {
        this.d = b;
        this.g = cv1Var;
        this.e = i;
        this.h = obj;
        this.f = fc2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    hl.e3(new zd(this, this.e, (byte) 14), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    hl.e3(new zd(this, this.e, (byte) 17), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        fc2 fc2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        cv1 cv1Var = this.g;
        switch (b) {
            case 0:
                cv1Var.pc = i;
                cv1Var.qc = 1;
                cv1Var.rc = (CharacterStyle) obj;
                fc2Var.invalidate();
                return;
            default:
                cv1Var.pc = i;
                cv1Var.qc = 3;
                cv1Var.sc = (String) obj;
                fc2Var.invalidate();
                return;
        }
    }
}
