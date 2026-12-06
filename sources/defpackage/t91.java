package defpackage;

import android.content.DialogInterface;
public final class t91 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final oa1 b;
    public final int c;

    public t91(oa1 oa1Var, int i, byte b) {
        this.a = b;
        this.b = oa1Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        oa1 oa1Var = this.b;
        switch (b) {
            case 0:
                oa1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                oa1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
