package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class pwa implements TextWatcher {
    public final byte a;
    public final jxa b;

    public pwa(jxa jxaVar, byte b) {
        this.a = b;
        this.b = jxaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                cn.g3(new fka(this, (byte) 13));
                return;
            default:
                jxa jxaVar = this.b;
                cxa cxaVar = jxaVar.E1;
                omb ombVar = jxaVar.K1;
                oz4 oz4Var = jxaVar.s2;
                if (!TextUtils.isEmpty(oz4Var.r.getText())) {
                    jxaVar.z0(false);
                }
                if (jxaVar.u2) {
                    String obj = oz4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (ombVar != null) {
                            ombVar.d.setText(xo6.M0(2131747733, null));
                        }
                    } else if (jxaVar.z1.getAdapter() != cxaVar) {
                        int D0 = jxaVar.D0();
                        ombVar.d.setText(xo6.M0(2131747733, null));
                        ombVar.e(false, true);
                        jxaVar.z0(false);
                        cxaVar.f();
                        if (D0 > 0) {
                            jxaVar.B1.g1(0, -D0);
                        }
                    }
                    gxa gxaVar = jxaVar.G1;
                    if (gxaVar != null) {
                        gxaVar.E(obj);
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
