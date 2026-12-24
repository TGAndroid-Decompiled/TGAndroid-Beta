package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class kl1 implements TextWatcher {
    public final byte a;
    public final ll1 b;

    public kl1(ll1 ll1Var, byte b) {
        this.a = b;
        this.b = ll1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        jl1 jl1Var;
        boolean z;
        switch (this.a) {
            case 0:
                ll1 ll1Var = this.b;
                y4b y4bVar = ll1Var.a;
                if (y4bVar != null && ll1Var.l0 == 0 && (jl1Var = ll1Var.c) != null) {
                    if (jl1Var.a.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    y4bVar.a(z, true);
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
                ll1 ll1Var = this.b;
                ll1Var.j0(ll1Var.x.getText().toString());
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
