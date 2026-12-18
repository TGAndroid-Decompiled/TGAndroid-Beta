package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class eqc implements Runnable {
    public final byte a;
    public final mqc b;

    public eqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = mqcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        mqcVar.f0[2].L(49);
                        mqcVar.f0[2].P(false, 0.0f);
                        mqcVar.a.d();
                        return;
                    }
                    mqcVar.N0(true);
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = mqcVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    mqcVar.n.requestFocus();
                    cm.H3(mqcVar.n);
                    return;
                }
                return;
            case 2:
                dr6 dr6Var = mqcVar.s;
                if (dr6Var != null && dr6Var.getVisibility() == 0) {
                    mqcVar.s.f[0].requestFocus();
                    return;
                }
                return;
            case 3:
                if (mqcVar.g0 != null) {
                    mqcVar.N0(false);
                    return;
                }
                return;
            case 4:
                mqcVar.w0();
                return;
            case 5:
                cm.g3(new eqc(mqcVar, (byte) 7), 150L);
                return;
            case 6:
                mqcVar.Q0();
                return;
            case 7:
                co2[] co2VarArr = mqcVar.s.f;
                int length = co2VarArr.length;
                while (i < length) {
                    co2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            co2[] co2VarArr2 = mqcVar.s.f;
            if (i < co2VarArr2.length) {
                co2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
