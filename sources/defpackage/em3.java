package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class em3 implements DialogInterface.OnCancelListener {
    public final hm3 a;

    public em3(hm3 hm3Var) {
        this.a = hm3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        hm3 hm3Var = this.a;
        Dialog dialog = hm3Var.z0;
        if (dialog != null) {
            hm3Var.onCancel(dialog);
        }
    }
}
