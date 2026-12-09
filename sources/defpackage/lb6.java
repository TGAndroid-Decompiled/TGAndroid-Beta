package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class lb6 implements TextWatcher {
    public final byte a;
    public final pb6 b;

    public lb6(pb6 pb6Var, byte b) {
        this.a = b;
        this.b = pb6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        pb6 pb6Var = this.b;
        switch (b) {
            case 0:
                if (!pb6Var.O) {
                    if (editable.toString().equals("0")) {
                        pb6Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            pb6Var.c0();
                            return;
                        } else {
                            pb6Var.b0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        pb6Var.c0();
                        return;
                    }
                }
                return;
            default:
                dy3.l(editable, pb6Var.L.getPaint().getFontMetricsInt(), false);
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
