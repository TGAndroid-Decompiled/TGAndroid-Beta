package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class cm3 implements DialogInterface.OnCancelListener {
    public final fm3 a;

    public cm3(fm3 fm3Var) {
        this.a = fm3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        fm3 fm3Var = this.a;
        Dialog dialog = fm3Var.z0;
        if (dialog != null) {
            fm3Var.onCancel(dialog);
        }
    }
}
