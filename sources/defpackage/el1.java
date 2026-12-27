package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class el1 implements TextWatcher {
    public final byte a;
    public final fl1 b;

    public el1(fl1 fl1Var, byte b) {
        this.a = b;
        this.b = fl1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        dl1 dl1Var;
        boolean z;
        switch (this.a) {
            case 0:
                fl1 fl1Var = this.b;
                q4b q4bVar = fl1Var.a;
                if (q4bVar != null && fl1Var.l0 == 0 && (dl1Var = fl1Var.c) != null) {
                    if (dl1Var.a.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q4bVar.a(z, true);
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
                fl1 fl1Var = this.b;
                fl1Var.k0(fl1Var.x.getText().toString());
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
