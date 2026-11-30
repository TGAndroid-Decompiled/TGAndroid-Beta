package defpackage;

import android.content.DialogInterface;
public final class k06 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final sqa c;
    public final Object d;

    public k06(sqa sqaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = sqaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        sqa sqaVar = this.c;
        switch (b) {
            case 0:
                b16 b16Var = (b16) sqaVar;
                if (b16Var.Q1 == ((p06) obj)) {
                    b16Var.Q1 = null;
                }
                b16Var.q0(false);
                b16Var.E0(i);
                return;
            default:
                h08 h08Var = (h08) sqaVar;
                h08Var.e2 = null;
                if (((boolean[]) obj)[0]) {
                    h08Var.y0(false);
                }
                h08Var.Q0(i);
                return;
        }
    }
}
