package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class ph3 implements DialogInterface.OnCancelListener {
    public final sh3 a;

    public ph3(sh3 sh3Var) {
        this.a = sh3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        sh3 sh3Var = this.a;
        Dialog dialog = sh3Var.w0;
        if (dialog != null) {
            sh3Var.onCancel(dialog);
        }
    }
}
