package defpackage;

import android.content.DialogInterface;
public final class f36 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final j36 b;
    public final boolean c;

    public f36(j36 j36Var, boolean z, byte b) {
        this.a = b;
        this.b = j36Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        j36 j36Var = this.b;
        switch (b) {
            case 0:
                j36.A0(j36Var.getContext(), j36Var.j1, j36Var.o1, z);
                return;
            default:
                j36.A0(j36Var.getContext(), j36Var.j1, j36Var.o1, z);
                return;
        }
    }
}
