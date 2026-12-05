package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class aa6 implements TextWatcher {
    public final byte a;
    public final ea6 b;

    public aa6(ea6 ea6Var, byte b) {
        this.a = b;
        this.b = ea6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        ea6 ea6Var = this.b;
        switch (b) {
            case 0:
                if (!ea6Var.O) {
                    if (editable.toString().equals("0")) {
                        ea6Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            ea6Var.c0();
                            return;
                        } else {
                            ea6Var.b0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        ea6Var.c0();
                        return;
                    }
                }
                return;
            default:
                ux3.l(editable, ea6Var.L.getPaint().getFontMetricsInt(), false);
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
