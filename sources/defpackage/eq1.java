package defpackage;

import android.text.style.CharacterStyle;
public final class eq1 extends m01 {
    public final byte d;
    public final int e;
    public final ec2 f;
    public final cv1 g;
    public final Object h;

    public eq1(cv1 cv1Var, int i, Object obj, ec2 ec2Var, byte b) {
        this.d = b;
        this.g = cv1Var;
        this.e = i;
        this.h = obj;
        this.f = ec2Var;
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
        ec2 ec2Var = this.f;
        Object obj = this.h;
        int i = this.e;
        cv1 cv1Var = this.g;
        switch (b) {
            case 0:
                cv1Var.mc = i;
                cv1Var.nc = 1;
                cv1Var.oc = (CharacterStyle) obj;
                ec2Var.invalidate();
                return;
            default:
                cv1Var.mc = i;
                cv1Var.nc = 3;
                cv1Var.pc = (String) obj;
                ec2Var.invalidate();
                return;
        }
    }
}
