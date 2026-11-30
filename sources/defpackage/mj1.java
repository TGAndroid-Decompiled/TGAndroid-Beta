package defpackage;

import android.view.View;
public final class mj1 extends w41 {
    public final byte k;
    public final Object l;

    public mj1(mu8 mu8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = mu8Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((ec2) obj).r2();
                return;
            case 1:
                ((ec2) obj).r2();
                return;
            default:
                ((mu8) obj).invalidateSelf();
                return;
        }
    }

    public mj1(ec2 ec2Var, ec2 ec2Var2, byte b) {
        super(ec2Var);
        this.k = b;
        this.l = ec2Var2;
    }
}
