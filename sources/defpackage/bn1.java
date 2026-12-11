package defpackage;

import android.content.DialogInterface;
public final class bn1 implements DialogInterface.OnShowListener {
    public final byte a;
    public final hw1 b;

    public bn1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.rc(false);
                return;
            default:
                hw1Var.rc(false);
                return;
        }
    }
}
