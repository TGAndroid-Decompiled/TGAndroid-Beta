package defpackage;

import android.content.DialogInterface;
public final class ad7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final fg7 b;
    public final int c;

    public ad7(fg7 fg7Var, int i, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                fg7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                fg7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
