package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class lk1 implements TextWatcher {
    public final byte a;
    public final mk1 b;

    public lk1(mk1 mk1Var, byte b) {
        this.a = b;
        this.b = mk1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        kk1 kk1Var;
        boolean z;
        switch (this.a) {
            case 0:
                mk1 mk1Var = this.b;
                c3b c3bVar = mk1Var.a;
                if (c3bVar != null && mk1Var.l0 == 0 && (kk1Var = mk1Var.c) != null) {
                    if (kk1Var.a.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c3bVar.a(z, true);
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
                mk1 mk1Var = this.b;
                mk1Var.j0(mk1Var.x.getText().toString());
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
