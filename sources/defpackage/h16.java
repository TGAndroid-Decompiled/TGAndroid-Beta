package defpackage;

import android.content.DialogInterface;
public final class h16 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final xra c;
    public final Object d;

    public h16(xra xraVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = xraVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        xra xraVar = this.c;
        switch (b) {
            case 0:
                y16 y16Var = (y16) xraVar;
                if (y16Var.Q1 == ((m16) obj)) {
                    y16Var.Q1 = null;
                }
                y16Var.q0(false);
                y16Var.E0(i);
                return;
            default:
                m18 m18Var = (m18) xraVar;
                m18Var.e2 = null;
                if (((boolean[]) obj)[0]) {
                    m18Var.y0(false);
                }
                m18Var.Q0(i);
                return;
        }
    }
}
