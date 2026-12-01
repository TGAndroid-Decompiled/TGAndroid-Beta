package defpackage;

import android.content.DialogInterface;
public final class iz5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final mz5 b;
    public final boolean c;

    public iz5(mz5 mz5Var, boolean z, byte b) {
        this.a = b;
        this.b = mz5Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        mz5 mz5Var = this.b;
        switch (b) {
            case 0:
                mz5.z0(mz5Var.getContext(), mz5Var.j1, mz5Var.o1, z);
                return;
            default:
                mz5.z0(mz5Var.getContext(), mz5Var.j1, mz5Var.o1, z);
                return;
        }
    }
}
