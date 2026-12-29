package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class sc6 implements TextWatcher {
    public final byte a;
    public final wc6 b;

    public sc6(wc6 wc6Var, byte b) {
        this.a = b;
        this.b = wc6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        wc6 wc6Var = this.b;
        switch (b) {
            case 0:
                if (!wc6Var.R) {
                    if (editable.toString().equals("0")) {
                        wc6Var.J.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            wc6Var.k0();
                            return;
                        } else {
                            wc6Var.j0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        wc6Var.k0();
                        return;
                    }
                }
                return;
            default:
                oz3.l(editable, wc6Var.O.getPaint().getFontMetricsInt(), false);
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
