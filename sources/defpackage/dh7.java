package defpackage;

import android.content.DialogInterface;
public final class dh7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final mk7 b;
    public final int c;

    public dh7(mk7 mk7Var, int i, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                mk7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                mk7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
