package defpackage;

import android.content.DialogInterface;
public final class tb7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final ye7 b;
    public final int c;

    public tb7(ye7 ye7Var, int i, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                ye7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ye7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
