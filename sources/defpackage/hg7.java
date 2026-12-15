package defpackage;

import android.content.DialogInterface;
public final class hg7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final oj7 b;
    public final int c;

    public hg7(oj7 oj7Var, int i, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                oj7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                oj7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
