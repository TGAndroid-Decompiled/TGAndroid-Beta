package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class pva implements TextWatcher {
    public final byte a;
    public final jwa b;

    public pva(jwa jwaVar, byte b) {
        this.a = b;
        this.b = jwaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                cn.g3(new kia(this, (byte) 15));
                return;
            default:
                jwa jwaVar = this.b;
                cwa cwaVar = jwaVar.E1;
                plb plbVar = jwaVar.K1;
                mz4 mz4Var = jwaVar.s2;
                if (!TextUtils.isEmpty(mz4Var.r.getText())) {
                    jwaVar.z0(false);
                }
                if (jwaVar.u2) {
                    String obj = mz4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (plbVar != null) {
                            plbVar.d.setText(uo6.M0(2131747736, null));
                        }
                    } else if (jwaVar.z1.getAdapter() != cwaVar) {
                        int D0 = jwaVar.D0();
                        plbVar.d.setText(uo6.M0(2131747736, null));
                        plbVar.e(false, true);
                        jwaVar.z0(false);
                        cwaVar.f();
                        if (D0 > 0) {
                            jwaVar.B1.g1(0, -D0);
                        }
                    }
                    gwa gwaVar = jwaVar.G1;
                    if (gwaVar != null) {
                        gwaVar.E(obj);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
