package defpackage;

import android.app.Activity;
public final class d4a extends pab {
    public final byte L;
    public final el3 M;

    public d4a(el3 el3Var, Activity activity, wn4 wn4Var, byte b) {
        super(activity, wn4Var, 1, null);
        this.L = b;
        this.M = el3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.L;
        el3 el3Var = this.M;
        switch (b) {
            case 0:
                if (el3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (el3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (el3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (el3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
