package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class nhc implements Runnable {
    public final byte a;
    public final vhc b;

    public nhc(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = vhcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        vhcVar.c0[2].L(49);
                        vhcVar.c0[2].P(false, 0.0f);
                        vhcVar.a.d();
                        return;
                    }
                    vhcVar.G0(true);
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = vhcVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    vhcVar.n.requestFocus();
                    bm.H3(vhcVar.n);
                    return;
                }
                return;
            case 2:
                wl6 wl6Var = vhcVar.s;
                if (wl6Var != null && wl6Var.getVisibility() == 0) {
                    vhcVar.s.f[0].requestFocus();
                    return;
                }
                return;
            case 3:
                if (vhcVar.d0 != null) {
                    vhcVar.G0(false);
                    return;
                }
                return;
            case 4:
                vhcVar.q0();
                return;
            case 5:
                bm.g3(new nhc(vhcVar, (byte) 7), 150L);
                return;
            case 6:
                vhcVar.J0();
                return;
            case 7:
                zm2[] zm2VarArr = vhcVar.s.f;
                int length = zm2VarArr.length;
                while (i < length) {
                    zm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            zm2[] zm2VarArr2 = vhcVar.s.f;
            if (i < zm2VarArr2.length) {
                zm2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
