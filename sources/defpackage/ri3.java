package defpackage;

import android.content.DialogInterface;
public final class ri3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final rl3 b;

    public ri3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.X3();
                return;
            case 1:
                if (rl3Var.Y3 != null) {
                    rl3Var.getMessagesController().w4(0L, rl3Var.Y3);
                    rl3Var.Y3 = null;
                    rl3Var.g5();
                    return;
                }
                return;
            case 2:
                rl3Var.A3(true);
                return;
            default:
                rl3Var.A3(true);
                return;
        }
    }
}
