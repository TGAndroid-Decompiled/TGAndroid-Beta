package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class il1 implements TextWatcher {
    public final byte a;
    public final jl1 b;

    public il1(jl1 jl1Var, byte b) {
        this.a = b;
        this.b = jl1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        hl1 hl1Var;
        boolean z;
        switch (this.a) {
            case 0:
                jl1 jl1Var = this.b;
                y3b y3bVar = jl1Var.a;
                if (y3bVar != null && jl1Var.l0 == 0 && (hl1Var = jl1Var.c) != null) {
                    if (hl1Var.a.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    y3bVar.a(z, true);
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
                jl1 jl1Var = this.b;
                jl1Var.j0(jl1Var.x.getText().toString());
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
