package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class uj1 implements TextWatcher {
    public final byte a;
    public final vj1 b;

    public uj1(vj1 vj1Var, byte b) {
        this.a = b;
        this.b = vj1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        tj1 tj1Var;
        boolean z;
        switch (this.a) {
            case 0:
                vj1 vj1Var = this.b;
                jva jvaVar = vj1Var.a;
                if (jvaVar != null && vj1Var.l0 == 0 && (tj1Var = vj1Var.c) != null) {
                    if (tj1Var.a.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jvaVar.a(z, true);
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
                vj1 vj1Var = this.b;
                vj1Var.k0(vj1Var.x.getText().toString());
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
