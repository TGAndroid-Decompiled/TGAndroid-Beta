package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class aj3 implements DialogInterface.OnCancelListener {
    public final dj3 a;

    public aj3(dj3 dj3Var) {
        this.a = dj3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        dj3 dj3Var = this.a;
        Dialog dialog = dj3Var.z0;
        if (dialog != null) {
            dj3Var.onCancel(dialog);
        }
    }
}
