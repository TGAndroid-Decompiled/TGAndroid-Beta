package defpackage;

import android.content.DialogInterface;
public final class sd7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final yg7 b;
    public final int c;

    public sd7(yg7 yg7Var, int i, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                yg7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                yg7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
