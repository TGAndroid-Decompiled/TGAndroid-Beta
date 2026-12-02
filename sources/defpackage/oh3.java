package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class oh3 implements DialogInterface.OnCancelListener {
    public final rh3 a;

    public oh3(rh3 rh3Var) {
        this.a = rh3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        rh3 rh3Var = this.a;
        Dialog dialog = rh3Var.w0;
        if (dialog != null) {
            rh3Var.onCancel(dialog);
        }
    }
}
