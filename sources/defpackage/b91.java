package defpackage;

import android.content.DialogInterface;
public final class b91 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final w91 b;
    public final int c;

    public b91(w91 w91Var, int i, byte b) {
        this.a = b;
        this.b = w91Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        w91 w91Var = this.b;
        switch (b) {
            case 0:
                w91Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                w91Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
