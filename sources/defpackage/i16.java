package defpackage;

import android.content.DialogInterface;
public final class i16 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final wra c;
    public final Object d;

    public i16(wra wraVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = wraVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        wra wraVar = this.c;
        switch (b) {
            case 0:
                z16 z16Var = (z16) wraVar;
                if (z16Var.Q1 == ((n16) obj)) {
                    z16Var.Q1 = null;
                }
                z16Var.r0(false);
                z16Var.F0(i);
                return;
            default:
                l18 l18Var = (l18) wraVar;
                l18Var.e2 = null;
                if (((boolean[]) obj)[0]) {
                    l18Var.y0(false);
                }
                l18Var.Q0(i);
                return;
        }
    }
}
