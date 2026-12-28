package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class oc6 implements TextWatcher {
    public final byte a;
    public final sc6 b;

    public oc6(sc6 sc6Var, byte b) {
        this.a = b;
        this.b = sc6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        sc6 sc6Var = this.b;
        switch (b) {
            case 0:
                if (!sc6Var.R) {
                    if (editable.toString().equals("0")) {
                        sc6Var.J.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            sc6Var.k0();
                            return;
                        } else {
                            sc6Var.j0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        sc6Var.k0();
                        return;
                    }
                }
                return;
            default:
                nz3.l(editable, sc6Var.O.getPaint().getFontMetricsInt(), false);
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
