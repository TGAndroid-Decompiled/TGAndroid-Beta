package defpackage;

import android.content.DialogInterface;
public final class b06 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final f06 b;
    public final boolean c;

    public b06(f06 f06Var, boolean z, byte b) {
        this.a = b;
        this.b = f06Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        f06 f06Var = this.b;
        switch (b) {
            case 0:
                f06.z0(f06Var.getContext(), f06Var.j1, f06Var.o1, z);
                return;
            default:
                f06.z0(f06Var.getContext(), f06Var.j1, f06Var.o1, z);
                return;
        }
    }
}
