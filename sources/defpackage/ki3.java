package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
public final class ki3 implements DialogInterface.OnCancelListener {
    public final ni3 a;

    public ki3(ni3 ni3Var) {
        this.a = ni3Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        ni3 ni3Var = this.a;
        Dialog dialog = ni3Var.w0;
        if (dialog != null) {
            ni3Var.onCancel(dialog);
        }
    }
}
