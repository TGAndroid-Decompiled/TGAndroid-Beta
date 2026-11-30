package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class dga implements TextWatcher {
    public final byte a;
    public final xga b;

    public dga(xga xgaVar, byte b) {
        this.a = b;
        this.b = xgaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                gl.d3(new jz9(this, (byte) 19));
                return;
            default:
                xga xgaVar = this.b;
                qga qgaVar = xgaVar.F1;
                o5b o5bVar = xgaVar.L1;
                or4 or4Var = xgaVar.t2;
                if (!TextUtils.isEmpty(or4Var.r.getText())) {
                    xgaVar.E0(false);
                }
                if (xgaVar.v2) {
                    String obj = or4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (o5bVar != null) {
                            o5bVar.d.setText(sc6.M0(2131747890, null));
                        }
                    } else if (xgaVar.A1.getAdapter() != qgaVar) {
                        int I0 = xgaVar.I0();
                        o5bVar.d.setText(sc6.M0(2131747890, null));
                        o5bVar.e(false, true);
                        xgaVar.E0(false);
                        qgaVar.f();
                        if (I0 > 0) {
                            xgaVar.C1.g1(0, -I0);
                        }
                    }
                    uga ugaVar = xgaVar.H1;
                    if (ugaVar != null) {
                        ugaVar.E(obj);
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
