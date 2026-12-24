package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class dkc implements Runnable {
    public final byte a;
    public final lkc b;

    public dkc(lkc lkcVar, byte b) {
        this.a = b;
        this.b = lkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        lkc lkcVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = lkcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        lkcVar.c0[2].L(49);
                        lkcVar.c0[2].P(false, 0.0f);
                        lkcVar.a.d();
                        return;
                    }
                    lkcVar.G0(true);
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = lkcVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    lkcVar.n.requestFocus();
                    bm.I3(lkcVar.n);
                    return;
                }
                return;
            case 2:
                lm6 lm6Var = lkcVar.s;
                if (lm6Var != null && lm6Var.getVisibility() == 0) {
                    lkcVar.s.f[0].requestFocus();
                    return;
                }
                return;
            case 3:
                if (lkcVar.d0 != null) {
                    lkcVar.G0(false);
                    return;
                }
                return;
            case 4:
                lkcVar.q0();
                return;
            case 5:
                bm.h3(new dkc(lkcVar, (byte) 7), 150L);
                return;
            case 6:
                lkcVar.J0();
                return;
            case 7:
                ym2[] ym2VarArr = lkcVar.s.f;
                int length = ym2VarArr.length;
                while (i < length) {
                    ym2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            ym2[] ym2VarArr2 = lkcVar.s.f;
            if (i < ym2VarArr2.length) {
                ym2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
