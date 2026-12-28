package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class tj1 implements TextWatcher {
    public final byte a;
    public final uj1 b;

    public tj1(uj1 uj1Var, byte b) {
        this.a = b;
        this.b = uj1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        sj1 sj1Var;
        boolean z;
        switch (this.a) {
            case 0:
                uj1 uj1Var = this.b;
                pta ptaVar = uj1Var.a;
                if (ptaVar != null && uj1Var.l0 == 0 && (sj1Var = uj1Var.c) != null) {
                    if (sj1Var.a.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ptaVar.a(z, true);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                uj1 uj1Var = this.b;
                uj1Var.k0(uj1Var.x.getText().toString());
                return;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
