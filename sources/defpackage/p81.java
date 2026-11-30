package defpackage;

import android.content.DialogInterface;
public final class p81 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final k91 b;
    public final int c;

    public p81(k91 k91Var, int i, byte b) {
        this.a = b;
        this.b = k91Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        k91 k91Var = this.b;
        switch (b) {
            case 0:
                k91Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                k91Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
