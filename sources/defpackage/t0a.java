package defpackage;

import android.app.Activity;
public final class t0a extends u6b {
    public final byte L;
    public final mj3 M;

    public t0a(mj3 mj3Var, Activity activity, ul4 ul4Var, byte b) {
        super(activity, ul4Var, 1, null);
        this.L = b;
        this.M = mj3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.L;
        mj3 mj3Var = this.M;
        switch (b) {
            case 0:
                if (mj3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (mj3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (mj3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (mj3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
