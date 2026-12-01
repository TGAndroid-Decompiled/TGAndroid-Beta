package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class vg3 implements DialogInterface.OnCancelListener {
    public final yg3 a;

    public vg3(yg3 yg3Var) {
        this.a = yg3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        yg3 yg3Var = this.a;
        Dialog dialog = yg3Var.w0;
        if (dialog != null) {
            yg3Var.onCancel(dialog);
        }
    }
}
