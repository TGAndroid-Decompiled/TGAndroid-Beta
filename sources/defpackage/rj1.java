package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class rj1 implements TextWatcher {
    public final byte a;
    public final sj1 b;

    public rj1(sj1 sj1Var, byte b) {
        this.a = b;
        this.b = sj1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        qj1 qj1Var;
        boolean z;
        switch (this.a) {
            case 0:
                sj1 sj1Var = this.b;
                bva bvaVar = sj1Var.a;
                if (bvaVar != null && sj1Var.i0 == 0 && (qj1Var = sj1Var.c) != null) {
                    if (qj1Var.a.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bvaVar.a(z, true);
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
                sj1 sj1Var = this.b;
                sj1Var.d0(sj1Var.x.getText().toString());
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
