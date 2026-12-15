package defpackage;

import android.content.DialogInterface;
public final class ca1 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final wa1 b;
    public final int c;

    public ca1(wa1 wa1Var, int i, byte b) {
        this.a = b;
        this.b = wa1Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        wa1 wa1Var = this.b;
        switch (b) {
            case 0:
                wa1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                wa1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
