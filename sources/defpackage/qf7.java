package defpackage;

import android.content.DialogInterface;
public final class qf7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final xi7 b;
    public final int c;

    public qf7(xi7 xi7Var, int i, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                xi7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                xi7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
