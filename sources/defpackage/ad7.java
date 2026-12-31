package defpackage;

import android.content.DialogInterface;
public final class ad7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final gg7 b;
    public final int c;

    public ad7(gg7 gg7Var, int i, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                gg7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                gg7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
