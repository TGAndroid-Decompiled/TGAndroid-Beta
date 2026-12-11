package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class oj1 implements TextWatcher {
    public final byte a;
    public final pj1 b;

    public oj1(pj1 pj1Var, byte b) {
        this.a = b;
        this.b = pj1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        nj1 nj1Var;
        boolean z;
        switch (this.a) {
            case 0:
                pj1 pj1Var = this.b;
                tta ttaVar = pj1Var.a;
                if (ttaVar != null && pj1Var.i0 == 0 && (nj1Var = pj1Var.c) != null) {
                    if (nj1Var.a.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ttaVar.a(z, true);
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
                pj1 pj1Var = this.b;
                pj1Var.d0(pj1Var.x.getText().toString());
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
