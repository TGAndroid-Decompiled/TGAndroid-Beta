package defpackage;

import android.app.Activity;
public final class p4a extends gbb {
    public final byte L;
    public final hl3 M;

    public p4a(hl3 hl3Var, Activity activity, ao4 ao4Var, byte b) {
        super(activity, ao4Var, 1, null);
        this.L = b;
        this.M = hl3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.L;
        hl3 hl3Var = this.M;
        switch (b) {
            case 0:
                if (hl3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (hl3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (hl3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (hl3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
