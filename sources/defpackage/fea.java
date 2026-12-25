package defpackage;

import android.app.Activity;
public final class fea extends plb {
    public final byte O;
    public final lp3 P;

    public fea(lp3 lp3Var, Activity activity, nt4 nt4Var, byte b) {
        super(activity, nt4Var, 1, null);
        this.O = b;
        this.P = lp3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.O;
        lp3 lp3Var = this.P;
        switch (b) {
            case 0:
                if (lp3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (lp3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (lp3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (lp3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
