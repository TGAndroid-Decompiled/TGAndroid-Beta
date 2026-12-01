package defpackage;

import android.app.Activity;
public final class s1a extends w7b {
    public final byte L;
    public final fk3 M;

    public s1a(fk3 fk3Var, Activity activity, rm4 rm4Var, byte b) {
        super(activity, rm4Var, 1, null);
        this.L = b;
        this.M = fk3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.L;
        fk3 fk3Var = this.M;
        switch (b) {
            case 0:
                if (fk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (fk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (fk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (fk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
