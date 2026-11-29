package defpackage;

import android.content.DialogInterface;
public final class q91 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final ka1 b;
    public final int c;

    public q91(ka1 ka1Var, int i, byte b) {
        this.a = b;
        this.b = ka1Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ka1 ka1Var = this.b;
        switch (b) {
            case 0:
                ka1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ka1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
