package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class al3 implements DialogInterface.OnCancelListener {
    public final dl3 a;

    public al3(dl3 dl3Var) {
        this.a = dl3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        dl3 dl3Var = this.a;
        Dialog dialog = dl3Var.z0;
        if (dialog != null) {
            dl3Var.onCancel(dialog);
        }
    }
}
