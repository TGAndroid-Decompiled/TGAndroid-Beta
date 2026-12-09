package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class ai3 implements DialogInterface.OnCancelListener {
    public final di3 a;

    public ai3(di3 di3Var) {
        this.a = di3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        di3 di3Var = this.a;
        Dialog dialog = di3Var.w0;
        if (dialog != null) {
            di3Var.onCancel(dialog);
        }
    }
}
