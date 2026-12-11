package defpackage;

import android.content.DialogInterface;
public final class t16 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final x16 b;
    public final boolean c;

    public t16(x16 x16Var, boolean z, byte b) {
        this.a = b;
        this.b = x16Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        x16 x16Var = this.b;
        switch (b) {
            case 0:
                x16.z0(x16Var.getContext(), x16Var.j1, x16Var.o1, z);
                return;
            default:
                x16.z0(x16Var.getContext(), x16Var.j1, x16Var.o1, z);
                return;
        }
    }
}
