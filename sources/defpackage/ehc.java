package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class ehc implements Runnable {
    public final byte a;
    public final mhc b;

    public ehc(mhc mhcVar, byte b) {
        this.a = b;
        this.b = mhcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        mhc mhcVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = mhcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        mhcVar.c0[2].L(49);
                        mhcVar.c0[2].P(false, 0.0f);
                        mhcVar.a.d();
                        return;
                    }
                    mhcVar.G0(true);
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = mhcVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    mhcVar.n.requestFocus();
                    bm.H3(mhcVar.n);
                    return;
                }
                return;
            case 2:
                tl6 tl6Var = mhcVar.s;
                if (tl6Var != null && tl6Var.getVisibility() == 0) {
                    mhcVar.s.f[0].requestFocus();
                    return;
                }
                return;
            case 3:
                if (mhcVar.d0 != null) {
                    mhcVar.G0(false);
                    return;
                }
                return;
            case 4:
                mhcVar.q0();
                return;
            case 5:
                bm.g3(new ehc(mhcVar, (byte) 7), 150L);
                return;
            case 6:
                mhcVar.J0();
                return;
            case 7:
                zm2[] zm2VarArr = mhcVar.s.f;
                int length = zm2VarArr.length;
                while (i < length) {
                    zm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            zm2[] zm2VarArr2 = mhcVar.s.f;
            if (i < zm2VarArr2.length) {
                zm2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
