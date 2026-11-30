package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class u66 implements TextWatcher {
    public final byte a;
    public final y66 b;

    public u66(y66 y66Var, byte b) {
        this.a = b;
        this.b = y66Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        y66 y66Var = this.b;
        switch (b) {
            case 0:
                if (!y66Var.O) {
                    if (editable.toString().equals("0")) {
                        y66Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            y66Var.a0();
                            return;
                        } else {
                            y66Var.Z(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        y66Var.a0();
                        return;
                    }
                }
                return;
            default:
                yv3.l(editable, y66Var.L.getPaint().getFontMetricsInt(), false);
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
