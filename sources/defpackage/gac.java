package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class gac implements Runnable {
    public final byte a;
    public final rac b;

    public gac(rac racVar, byte b) {
        this.a = b;
        this.b = racVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        rac racVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = racVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        racVar.g0[2].K(49);
                        racVar.g0[2].O(false, 0.0f);
                        racVar.a.d();
                        return;
                    }
                    racVar.K0(true);
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = racVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    racVar.n.requestFocus();
                    hm.E3(racVar.n);
                    return;
                }
                return;
            case 3:
                bh6 bh6Var = racVar.x;
                if (bh6Var != null && bh6Var.getVisibility() == 0) {
                    racVar.x.f[0].requestFocus();
                    return;
                }
                return;
            case 4:
                if (racVar.h0 != null) {
                    racVar.K0(false);
                    return;
                }
                return;
            case 5:
                racVar.v0();
                return;
            case 6:
                hm.d3(new gac(racVar, (byte) 7), 150L);
                return;
            default:
                vl2[] vl2VarArr = racVar.x.f;
                int length = vl2VarArr.length;
                while (i < length) {
                    vl2VarArr[i].A(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            vl2[] vl2VarArr2 = racVar.x.f;
            if (i < vl2VarArr2.length) {
                vl2VarArr2[i].A(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
