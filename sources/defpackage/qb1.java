package defpackage;

import android.content.DialogInterface;
public final class qb1 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final kc1 b;
    public final int c;

    public qb1(kc1 kc1Var, int i, byte b) {
        this.a = b;
        this.b = kc1Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        kc1 kc1Var = this.b;
        switch (b) {
            case 0:
                kc1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                kc1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
