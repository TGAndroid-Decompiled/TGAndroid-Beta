package defpackage;

import android.app.Activity;
public final class t5a extends tcb {
    public final byte L;
    public final ul3 M;

    public t5a(ul3 ul3Var, Activity activity, oo4 oo4Var, byte b) {
        super(activity, oo4Var, 1, null);
        this.L = b;
        this.M = ul3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.L;
        ul3 ul3Var = this.M;
        switch (b) {
            case 0:
                if (ul3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (ul3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (ul3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (ul3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
