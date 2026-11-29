package defpackage;

import android.content.DialogInterface;
public final class c06 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final spa c;
    public final Object d;

    public c06(spa spaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = spaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        spa spaVar = this.c;
        switch (b) {
            case 0:
                t06 t06Var = (t06) spaVar;
                if (t06Var.Q1 == ((h06) obj)) {
                    t06Var.Q1 = null;
                }
                t06Var.q0(false);
                t06Var.E0(i);
                return;
            default:
                mz7 mz7Var = (mz7) spaVar;
                mz7Var.e2 = null;
                if (((boolean[]) obj)[0]) {
                    mz7Var.y0(false);
                }
                mz7Var.Q0(i);
                return;
        }
    }
}
