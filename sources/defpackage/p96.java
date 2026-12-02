package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class p96 implements TextWatcher {
    public final byte a;
    public final t96 b;

    public p96(t96 t96Var, byte b) {
        this.a = b;
        this.b = t96Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        t96 t96Var = this.b;
        switch (b) {
            case 0:
                if (!t96Var.O) {
                    if (editable.toString().equals("0")) {
                        t96Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            t96Var.c0();
                            return;
                        } else {
                            t96Var.b0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        t96Var.c0();
                        return;
                    }
                }
                return;
            default:
                sx3.l(editable, t96Var.L.getPaint().getFontMetricsInt(), false);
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
