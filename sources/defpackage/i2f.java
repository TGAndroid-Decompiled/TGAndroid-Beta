package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class i2f implements Runnable {
    public final byte a;
    public final q2f b;

    public i2f(q2f q2fVar, byte b) {
        this.a = b;
        this.b = q2fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        q2f q2fVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = q2fVar.n;
                if (editTextBoldCursor != null && editTextBoldCursor.getVisibility() == 0) {
                    q2fVar.n.requestFocus();
                    nm.J3(q2fVar.n);
                    return;
                }
                return;
            case 1:
                zl6 zl6Var = q2fVar.s;
                if (zl6Var != null && zl6Var.getVisibility() == 0) {
                    q2fVar.s.f[0].requestFocus();
                    return;
                }
                return;
            case 2:
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = q2fVar.n;
                if (editTextBoldCursor2 != null) {
                    if (editTextBoldCursor2.length() != 0) {
                        q2fVar.f0[2].L(49);
                        q2fVar.f0[2].P(false, 0.0f);
                        q2fVar.a.d();
                        return;
                    }
                    q2fVar.N0(true);
                    return;
                }
                return;
            case 4:
                if (q2fVar.g0 != null) {
                    q2fVar.N0(false);
                    return;
                }
                return;
            case 5:
                q2fVar.x0();
                return;
            case 6:
                nm.i3(new i2f(q2fVar, (byte) 8), 150L);
                return;
            case 7:
                q2fVar.Q0();
                return;
            default:
                hm2[] hm2VarArr = q2fVar.s.f;
                int length = hm2VarArr.length;
                while (i < length) {
                    hm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            hm2[] hm2VarArr2 = q2fVar.s.f;
            if (i < hm2VarArr2.length) {
                hm2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
