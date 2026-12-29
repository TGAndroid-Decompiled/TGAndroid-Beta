package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class a6f implements Runnable {
    public final byte a;
    public final i6f b;

    public a6f(i6f i6fVar, byte b) {
        this.a = b;
        this.b = i6fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        i6f i6fVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = i6fVar.n;
                if (editTextBoldCursor != null && editTextBoldCursor.getVisibility() == 0) {
                    i6fVar.n.requestFocus();
                    nm.J3(i6fVar.n);
                    return;
                }
                return;
            case 1:
                tm6 tm6Var = i6fVar.s;
                if (tm6Var != null && tm6Var.getVisibility() == 0) {
                    i6fVar.s.f[0].requestFocus();
                    return;
                }
                return;
            case 2:
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = i6fVar.n;
                if (editTextBoldCursor2 != null) {
                    if (editTextBoldCursor2.length() != 0) {
                        i6fVar.f0[2].L(49);
                        i6fVar.f0[2].P(false, 0.0f);
                        i6fVar.a.d();
                        return;
                    }
                    i6fVar.N0(true);
                    return;
                }
                return;
            case 4:
                if (i6fVar.g0 != null) {
                    i6fVar.N0(false);
                    return;
                }
                return;
            case 5:
                i6fVar.x0();
                return;
            case 6:
                nm.i3(new a6f(i6fVar, (byte) 8), 150L);
                return;
            case 7:
                i6fVar.Q0();
                return;
            default:
                im2[] im2VarArr = i6fVar.s.f;
                int length = im2VarArr.length;
                while (i < length) {
                    im2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            im2[] im2VarArr2 = i6fVar.s.f;
            if (i < im2VarArr2.length) {
                im2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
