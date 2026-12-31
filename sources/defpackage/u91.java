package defpackage;

import android.content.DialogInterface;
public final class u91 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final la1 b;
    public final int c;

    public u91(la1 la1Var, int i, byte b) {
        this.a = b;
        this.b = la1Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        la1 la1Var = this.b;
        switch (b) {
            case 0:
                la1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                la1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
