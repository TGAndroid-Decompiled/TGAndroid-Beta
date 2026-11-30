package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class cg3 implements DialogInterface.OnCancelListener {
    public final fg3 a;

    public cg3(fg3 fg3Var) {
        this.a = fg3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        fg3 fg3Var = this.a;
        Dialog dialog = fg3Var.w0;
        if (dialog != null) {
            fg3Var.onCancel(dialog);
        }
    }
}
