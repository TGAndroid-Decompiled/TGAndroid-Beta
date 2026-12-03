package defpackage;

import android.content.DialogInterface;
public final class td7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final ah7 b;
    public final int c;

    public td7(ah7 ah7Var, int i, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                ah7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ah7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
