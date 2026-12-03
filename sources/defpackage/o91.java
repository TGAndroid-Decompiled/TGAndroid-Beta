package defpackage;

import android.content.DialogInterface;
public final class o91 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final ja1 b;
    public final int c;

    public o91(ja1 ja1Var, int i, byte b) {
        this.a = b;
        this.b = ja1Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ja1 ja1Var = this.b;
        switch (b) {
            case 0:
                ja1Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                ja1Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
