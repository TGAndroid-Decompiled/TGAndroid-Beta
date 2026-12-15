package defpackage;

import android.content.DialogInterface;
public final class eg7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final lj7 b;
    public final int c;

    public eg7(lj7 lj7Var, int i, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                lj7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
