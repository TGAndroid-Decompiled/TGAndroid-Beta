package defpackage;

import android.content.DialogInterface;
public final class ta1 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final nb1 b;
    public final int c;

    public ta1(nb1 nb1Var, int i, byte b) {
        this.a = b;
        this.b = nb1Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        nb1 nb1Var = this.b;
        switch (b) {
            case 0:
                nb1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                nb1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
