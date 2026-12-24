package defpackage;

import android.content.DialogInterface;
public final class sb1 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final mc1 b;
    public final int c;

    public sb1(mc1 mc1Var, int i, byte b) {
        this.a = b;
        this.b = mc1Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        mc1 mc1Var = this.b;
        switch (b) {
            case 0:
                mc1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                mc1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
