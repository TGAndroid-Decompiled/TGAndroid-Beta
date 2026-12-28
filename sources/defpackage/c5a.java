package defpackage;

import android.app.Activity;
public final class c5a extends zab {
    public final byte O;
    public final hm3 P;

    public c5a(hm3 hm3Var, Activity activity, kp4 kp4Var, byte b) {
        super(activity, kp4Var, 1, null);
        this.O = b;
        this.P = hm3Var;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.O;
        hm3 hm3Var = this.P;
        switch (b) {
            case 0:
                if (hm3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 1:
                if (hm3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            case 2:
                if (hm3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
            default:
                if (hm3Var.S0.getTag() != null) {
                    super.setVisibility(8);
                    return;
                } else {
                    super.setVisibility(i);
                    return;
                }
        }
    }
}
