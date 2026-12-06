package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class uh3 implements DialogInterface.OnCancelListener {
    public final xh3 a;

    public uh3(xh3 xh3Var) {
        this.a = xh3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        xh3 xh3Var = this.a;
        Dialog dialog = xh3Var.w0;
        if (dialog != null) {
            xh3Var.onCancel(dialog);
        }
    }
}
