package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class jh3 implements DialogInterface.OnCancelListener {
    public final nh3 a;

    public jh3(nh3 nh3Var) {
        this.a = nh3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        nh3 nh3Var = this.a;
        Dialog dialog = nh3Var.z0;
        if (dialog != null) {
            nh3Var.onCancel(dialog);
        }
    }
}
