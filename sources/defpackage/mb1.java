package defpackage;

import android.content.DialogInterface;
public final class mb1 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final gc1 b;
    public final int c;

    public mb1(gc1 gc1Var, int i, byte b) {
        this.a = b;
        this.b = gc1Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        gc1 gc1Var = this.b;
        switch (b) {
            case 0:
                gc1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                gc1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
