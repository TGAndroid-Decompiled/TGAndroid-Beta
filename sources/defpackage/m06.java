package defpackage;

import android.content.DialogInterface;
public final class m06 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final q06 b;
    public final boolean c;

    public m06(q06 q06Var, boolean z, byte b) {
        this.a = b;
        this.b = q06Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        q06 q06Var = this.b;
        switch (b) {
            case 0:
                q06.z0(q06Var.getContext(), q06Var.j1, q06Var.o1, z);
                return;
            default:
                q06.z0(q06Var.getContext(), q06Var.j1, q06Var.o1, z);
                return;
        }
    }
}
