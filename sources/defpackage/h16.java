package defpackage;

import android.content.DialogInterface;
public final class h16 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final tra c;
    public final Object d;

    public h16(tra traVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = traVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        tra traVar = this.c;
        switch (b) {
            case 0:
                y16 y16Var = (y16) traVar;
                if (y16Var.Q1 == ((m16) obj)) {
                    y16Var.Q1 = null;
                }
                y16Var.q0(false);
                y16Var.E0(i);
                return;
            default:
                i18 i18Var = (i18) traVar;
                i18Var.e2 = null;
                if (((boolean[]) obj)[0]) {
                    i18Var.y0(false);
                }
                i18Var.Q0(i);
                return;
        }
    }
}
