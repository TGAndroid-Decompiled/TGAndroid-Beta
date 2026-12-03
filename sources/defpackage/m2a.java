package defpackage;

import android.app.Activity;
public final class m2a extends t8b {
    public final byte L;
    public final zk3 M;

    public m2a(zk3 zk3Var, Activity activity, mn4 mn4Var, byte b) {
        super(activity, mn4Var, 1, null);
        this.L = b;
        this.M = zk3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.L;
        zk3 zk3Var = this.M;
        switch (b) {
            case 0:
                if (zk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (zk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (zk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (zk3Var.P0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
