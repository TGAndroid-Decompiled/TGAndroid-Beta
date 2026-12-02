package defpackage;

import android.app.Activity;
public final class m2a extends t8b {
    public final byte L;
    public final yk3 M;

    public m2a(yk3 yk3Var, Activity activity, ln4 ln4Var, byte b) {
        super(activity, ln4Var, 1, null);
        this.L = b;
        this.M = yk3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.L;
        yk3 yk3Var = this.M;
        switch (b) {
            case 0:
                if (yk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (yk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (yk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (yk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
