package defpackage;

import android.content.DialogInterface;
public final class eab implements DialogInterface.OnDismissListener {
    public final byte a;
    public final pcb b;

    public eab(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.e2.setLoading(false);
                return;
            default:
                pcbVar.e2.setLoading(false);
                return;
        }
    }
}
