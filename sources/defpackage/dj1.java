package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class dj1 implements TextWatcher {
    public final byte a;
    public final ej1 b;

    public dj1(ej1 ej1Var, byte b) {
        this.a = b;
        this.b = ej1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        cj1 cj1Var;
        boolean z;
        switch (this.a) {
            case 0:
                ej1 ej1Var = this.b;
                soa soaVar = ej1Var.a;
                if (soaVar != null && ej1Var.l0 == 0 && (cj1Var = ej1Var.c) != null) {
                    if (cj1Var.a.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    soaVar.a(z, true);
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
                ej1 ej1Var = this.b;
                ej1Var.j0(ej1Var.x.getText().toString());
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
