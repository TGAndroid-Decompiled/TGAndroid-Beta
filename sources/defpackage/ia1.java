package defpackage;

import android.content.DialogInterface;
public final class ia1 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final ab1 b;
    public final int c;

    public ia1(ab1 ab1Var, int i, byte b) {
        this.a = b;
        this.b = ab1Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ab1 ab1Var = this.b;
        switch (b) {
            case 0:
                ab1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ab1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
