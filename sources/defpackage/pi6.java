package defpackage;

import android.content.DialogInterface;
public final class pi6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final vi6 b;

    public pi6(vi6 vi6Var, byte b) {
        this.a = b;
        this.b = vi6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                vi6Var.v0.finishFragment();
                return;
            default:
                vi6Var.v0.finishFragment();
                return;
        }
    }
}
