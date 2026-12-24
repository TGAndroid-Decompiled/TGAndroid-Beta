package defpackage;

import android.content.DialogInterface;
public final class lub implements DialogInterface.OnDismissListener {
    public final byte a;
    public final svb b;

    public lub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.b1.x(3, false);
                svbVar.u0 = null;
                return;
            default:
                ivb ivbVar = svbVar.b1;
                if (ivbVar != null) {
                    ivbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
