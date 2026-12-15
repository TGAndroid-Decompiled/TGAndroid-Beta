package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class phc implements Runnable {
    public final byte a;
    public final xhc b;

    public phc(xhc xhcVar, byte b) {
        this.a = b;
        this.b = xhcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        xhc xhcVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = xhcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        xhcVar.c0[2].L(49);
                        xhcVar.c0[2].P(false, 0.0f);
                        xhcVar.a.d();
                        return;
                    }
                    xhcVar.G0(true);
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = xhcVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    xhcVar.n.requestFocus();
                    bm.H3(xhcVar.n);
                    return;
                }
                return;
            case 2:
                yl6 yl6Var = xhcVar.s;
                if (yl6Var != null && yl6Var.getVisibility() == 0) {
                    xhcVar.s.f[0].requestFocus();
                    return;
                }
                return;
            case 3:
                if (xhcVar.d0 != null) {
                    xhcVar.G0(false);
                    return;
                }
                return;
            case 4:
                xhcVar.q0();
                return;
            case 5:
                bm.g3(new phc(xhcVar, (byte) 7), 150L);
                return;
            case 6:
                xhcVar.J0();
                return;
            case 7:
                zm2[] zm2VarArr = xhcVar.s.f;
                int length = zm2VarArr.length;
                while (i < length) {
                    zm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            zm2[] zm2VarArr2 = xhcVar.s.f;
            if (i < zm2VarArr2.length) {
                zm2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
