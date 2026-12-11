package defpackage;

import android.content.DialogInterface;
public final class ef7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final li7 b;
    public final int c;

    public ef7(li7 li7Var, int i, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                li7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                li7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
