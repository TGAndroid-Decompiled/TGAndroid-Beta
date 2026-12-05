package defpackage;

import android.content.DialogInterface;
public final class de7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final kh7 b;
    public final int c;

    public de7(kh7 kh7Var, int i, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                kh7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                kh7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
