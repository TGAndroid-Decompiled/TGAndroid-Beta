package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class mi3 implements DialogInterface.OnCancelListener {
    public final pi3 a;

    public mi3(pi3 pi3Var) {
        this.a = pi3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        pi3 pi3Var = this.a;
        Dialog dialog = pi3Var.w0;
        if (dialog != null) {
            pi3Var.onCancel(dialog);
        }
    }
}
