package defpackage;

import android.content.DialogInterface;
public final class le7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final qh7 b;
    public final int c;

    public le7(qh7 qh7Var, int i, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qh7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                qh7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
