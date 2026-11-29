package defpackage;

import android.app.Activity;
public final class uz9 extends v5b {
    public final byte L;
    public final hk3 M;

    public uz9(hk3 hk3Var, Activity activity, xl4 xl4Var, byte b) {
        super(activity, xl4Var, 1, null);
        this.L = b;
        this.M = hk3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.L;
        hk3 hk3Var = this.M;
        switch (b) {
            case 0:
                if (hk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (hk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (hk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (hk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
