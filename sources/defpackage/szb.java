package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
public class szb extends am3 {
    public AlertDialog E0;
    public DialogInterface.OnCancelListener F0;
    public AlertDialog G0;

    @Override
    public final Dialog P() {
        AlertDialog alertDialog = this.E0;
        if (alertDialog == null) {
            this.v0 = false;
            AlertDialog alertDialog2 = this.G0;
            if (alertDialog2 == null) {
                Context n = n();
                g4h.h(n);
                AlertDialog create = new AlertDialog.Builder(n).create();
                this.G0 = create;
                return create;
            }
            return alertDialog2;
        }
        return alertDialog;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.F0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
