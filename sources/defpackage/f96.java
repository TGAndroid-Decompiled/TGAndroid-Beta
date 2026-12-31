package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class f96 implements TextWatcher {
    public final byte a;
    public final i96 b;

    public f96(i96 i96Var, byte b) {
        this.a = b;
        this.b = i96Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                if (!i96Var.R) {
                    if (editable.toString().equals("0")) {
                        i96Var.J.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            i96Var.j0();
                            return;
                        } else {
                            i96Var.i0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        i96Var.j0();
                        return;
                    }
                }
                return;
            default:
                wx3.l(editable, i96Var.O.getPaint().getFontMetricsInt(), false);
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
