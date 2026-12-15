package defpackage;

import android.content.DialogInterface;
public final class fg7 implements DialogInterface.OnCancelListener {
    public final byte a;
    public final mj7 b;
    public final int c;

    public fg7(mj7 mj7Var, int i, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = i;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7Var.getConnectionsManager().cancelRequest(i, true);
                return;
            default:
                mj7Var.getConnectionsManager().cancelRequest(i, true);
                return;
        }
    }
}
