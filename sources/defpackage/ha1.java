package defpackage;

import android.content.DialogInterface;
public final class ha1 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final za1 b;
    public final int c;

    public ha1(za1 za1Var, int i, byte b) {
        this.a = b;
        this.b = za1Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        za1 za1Var = this.b;
        switch (b) {
            case 0:
                za1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                za1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
