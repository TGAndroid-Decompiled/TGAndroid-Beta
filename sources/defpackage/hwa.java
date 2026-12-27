package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class hwa implements TextWatcher {
    public final byte a;
    public final bxa b;

    public hwa(bxa bxaVar, byte b) {
        this.a = b;
        this.b = bxaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                an.h3(new yja(this, (byte) 13));
                return;
            default:
                bxa bxaVar = this.b;
                uwa uwaVar = bxaVar.E1;
                hmb hmbVar = bxaVar.K1;
                iz4 iz4Var = bxaVar.s2;
                if (!TextUtils.isEmpty(iz4Var.r.getText())) {
                    bxaVar.z0(false);
                }
                if (bxaVar.u2) {
                    String obj = iz4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (hmbVar != null) {
                            hmbVar.d.setText(qo6.M0(2131747736, null));
                        }
                    } else if (bxaVar.z1.getAdapter() != uwaVar) {
                        int D0 = bxaVar.D0();
                        hmbVar.d.setText(qo6.M0(2131747736, null));
                        hmbVar.e(false, true);
                        bxaVar.z0(false);
                        uwaVar.f();
                        if (D0 > 0) {
                            bxaVar.B1.g1(0, -D0);
                        }
                    }
                    ywa ywaVar = bxaVar.G1;
                    if (ywaVar != null) {
                        ywaVar.E(obj);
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
