package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class p76 implements TextWatcher {
    public final byte a;
    public final t76 b;

    public p76(t76 t76Var, byte b) {
        this.a = b;
        this.b = t76Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        t76 t76Var = this.b;
        switch (b) {
            case 0:
                if (!t76Var.O) {
                    if (editable.toString().equals("0")) {
                        t76Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            t76Var.c0();
                            return;
                        } else {
                            t76Var.b0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        t76Var.c0();
                        return;
                    }
                }
                return;
            default:
                uw3.l(editable, t76Var.L.getPaint().getFontMetricsInt(), false);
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
