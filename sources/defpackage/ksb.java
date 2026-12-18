package defpackage;

import android.content.DialogInterface;
public final class ksb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final qtb b;

    public ksb(qtb qtbVar, byte b) {
        this.a = b;
        this.b = qtbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                qtbVar.b1.x(3, false);
                qtbVar.u0 = null;
                return;
            default:
                gtb gtbVar = qtbVar.b1;
                if (gtbVar != null) {
                    gtbVar.x(4, false);
                    return;
                }
                return;
        }
    }
}
