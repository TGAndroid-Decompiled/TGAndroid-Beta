package defpackage;

import android.content.DialogInterface;
public final class ih7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final pk7 b;
    public final int c;

    public ih7(pk7 pk7Var, int i, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                pk7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                pk7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
