package defpackage;

import android.app.Activity;
public final class v7a extends teb {
    public final byte L;
    public final ul3 M;

    public v7a(ul3 ul3Var, Activity activity, po4 po4Var, byte b) {
        super(activity, po4Var, 1, null);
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
