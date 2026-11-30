package defpackage;

import android.app.Activity;
public final class mz9 extends o5b {
    public final byte L;
    public final kj3 M;

    public mz9(kj3 kj3Var, Activity activity, pl4 pl4Var, byte b) {
        super(activity, pl4Var, 1, null);
        this.L = b;
        this.M = kj3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.L;
        kj3 kj3Var = this.M;
        switch (b) {
            case 0:
                if (kj3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (kj3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (kj3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (kj3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
