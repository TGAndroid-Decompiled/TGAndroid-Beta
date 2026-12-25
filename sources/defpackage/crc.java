package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class crc implements Runnable {
    public final byte a;
    public final lrc b;

    public crc(lrc lrcVar, byte b) {
        this.a = b;
        this.b = lrcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        lrc lrcVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = lrcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        lrcVar.f0[2].L(49);
                        lrcVar.f0[2].P(false, 0.0f);
                        lrcVar.a.d();
                        return;
                    }
                    lrcVar.N0(true);
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = lrcVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    lrcVar.n.requestFocus();
                    cn.I3(lrcVar.n);
                    return;
                }
                return;
            case 2:
                ks6 ks6Var = lrcVar.s;
                if (ks6Var != null && ks6Var.getVisibility() == 0) {
                    lrcVar.s.f[0].requestFocus();
                    return;
                }
                return;
            case 3:
                if (lrcVar.g0 != null) {
                    lrcVar.N0(false);
                    return;
                }
                return;
            case 4:
                lrcVar.x0();
                return;
            case 5:
                cn.h3(new crc(lrcVar, (byte) 7), 150L);
                return;
            case 6:
                lrcVar.Q0();
                return;
            case 7:
                cp2[] cp2VarArr = lrcVar.s.f;
                int length = cp2VarArr.length;
                while (i < length) {
                    cp2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            cp2[] cp2VarArr2 = lrcVar.s.f;
            if (i < cp2VarArr2.length) {
                cp2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
