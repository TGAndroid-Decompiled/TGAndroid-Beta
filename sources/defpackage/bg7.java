package defpackage;

import android.content.DialogInterface;
public final class bg7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final ij7 b;
    public final int c;

    public bg7(ij7 ij7Var, int i, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ij7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ij7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
