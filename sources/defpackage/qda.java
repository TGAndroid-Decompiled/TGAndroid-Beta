package defpackage;

import android.app.Activity;
public final class qda extends rkb {
    public final byte O;
    public final io3 P;

    public qda(io3 io3Var, Activity activity, js4 js4Var, byte b) {
        super(activity, js4Var, 1, null);
        this.O = b;
        this.P = io3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.O;
        io3 io3Var = this.P;
        switch (b) {
            case 0:
                if (io3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (io3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (io3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (io3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
