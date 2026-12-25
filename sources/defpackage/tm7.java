package defpackage;

import android.content.DialogInterface;
public final class tm7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final cq7 b;
    public final int c;

    public tm7(cq7 cq7Var, int i, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cq7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                cq7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
