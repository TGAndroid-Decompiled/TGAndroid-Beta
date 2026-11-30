package defpackage;

import android.content.DialogInterface;
public final class hz5 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final kpa c;
    public final Object d;

    public hz5(kpa kpaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = kpaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        kpa kpaVar = this.c;
        switch (b) {
            case 0:
                yz5 yz5Var = (yz5) kpaVar;
                if (yz5Var.K1 == ((mz5) obj)) {
                    yz5Var.K1 = null;
                }
                yz5Var.q0(false);
                yz5Var.E0(i);
                return;
            default:
                az7 az7Var = (az7) kpaVar;
                az7Var.Y1 = null;
                if (((boolean[]) obj)[0]) {
                    az7Var.y0(false);
                }
                az7Var.Q0(i);
                return;
        }
    }
}
