package defpackage;

import android.content.DialogInterface;
public final class td7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final zg7 b;
    public final int c;

    public td7(zg7 zg7Var, int i, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                zg7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                zg7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
