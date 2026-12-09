package defpackage;

import android.content.DialogInterface;
public final class v16 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final z16 b;
    public final boolean c;

    public v16(z16 z16Var, boolean z, byte b) {
        this.a = b;
        this.b = z16Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        z16 z16Var = this.b;
        switch (b) {
            case 0:
                z16.z0(z16Var.getContext(), z16Var.j1, z16Var.o1, z);
                return;
            default:
                z16.z0(z16Var.getContext(), z16Var.j1, z16Var.o1, z);
                return;
        }
    }
}
