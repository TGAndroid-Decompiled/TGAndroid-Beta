package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class si6 implements TextWatcher {
    public final byte a;
    public final wi6 b;

    public si6(wi6 wi6Var, byte b) {
        this.a = b;
        this.b = wi6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        wi6 wi6Var = this.b;
        switch (b) {
            case 0:
                if (!wi6Var.R) {
                    if (editable.toString().equals("0")) {
                        wi6Var.J.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            wi6Var.k0();
                            return;
                        } else {
                            wi6Var.j0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        wi6Var.k0();
                        return;
                    }
                }
                return;
            default:
                p24.l(editable, wi6Var.O.getPaint().getFontMetricsInt(), false);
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
