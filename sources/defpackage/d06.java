package defpackage;

import android.content.DialogInterface;
public final class d06 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final h06 b;
    public final boolean c;

    public d06(h06 h06Var, boolean z, byte b) {
        this.a = b;
        this.b = h06Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        h06 h06Var = this.b;
        switch (b) {
            case 0:
                h06.z0(h06Var.getContext(), h06Var.j1, h06Var.o1, z);
                return;
            default:
                h06.z0(h06Var.getContext(), h06Var.j1, h06Var.o1, z);
                return;
        }
    }
}
