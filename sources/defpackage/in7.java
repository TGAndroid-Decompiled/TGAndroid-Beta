package defpackage;

import android.content.DialogInterface;
public final class in7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final pq7 b;
    public final int c;

    public in7(pq7 pq7Var, int i, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                pq7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
