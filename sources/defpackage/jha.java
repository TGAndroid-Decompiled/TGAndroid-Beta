package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class jha implements TextWatcher {
    public final byte a;
    public final dia b;

    public jha(dia diaVar, byte b) {
        this.a = b;
        this.b = diaVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                hl.d3(new q0a(this, (byte) 19));
                return;
            default:
                dia diaVar = this.b;
                wha whaVar = diaVar.F1;
                u6b u6bVar = diaVar.L1;
                tr4 tr4Var = diaVar.t2;
                if (!TextUtils.isEmpty(tr4Var.r.getText())) {
                    diaVar.E0(false);
                }
                if (diaVar.v2) {
                    String obj = tr4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (u6bVar != null) {
                            u6bVar.d.setText(xd6.M0(2131747890, null));
                        }
                    } else if (diaVar.A1.getAdapter() != whaVar) {
                        int I0 = diaVar.I0();
                        u6bVar.d.setText(xd6.M0(2131747890, null));
                        u6bVar.e(false, true);
                        diaVar.E0(false);
                        whaVar.f();
                        if (I0 > 0) {
                            diaVar.C1.g1(0, -I0);
                        }
                    }
                    aia aiaVar = diaVar.H1;
                    if (aiaVar != null) {
                        aiaVar.E(obj);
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
