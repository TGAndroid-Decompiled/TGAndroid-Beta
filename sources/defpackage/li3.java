package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class li3 implements DialogInterface.OnCancelListener {
    public final oi3 a;

    public li3(oi3 oi3Var) {
        this.a = oi3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        oi3 oi3Var = this.a;
        Dialog dialog = oi3Var.w0;
        if (dialog != null) {
            oi3Var.onCancel(dialog);
        }
    }
}
