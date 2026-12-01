package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class u86 implements TextWatcher {
    public final byte a;
    public final y86 b;

    public u86(y86 y86Var, byte b) {
        this.a = b;
        this.b = y86Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        y86 y86Var = this.b;
        switch (b) {
            case 0:
                if (!y86Var.O) {
                    if (editable.toString().equals("0")) {
                        y86Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            y86Var.b0();
                            return;
                        } else {
                            y86Var.a0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        y86Var.b0();
                        return;
                    }
                }
                return;
            default:
                yw3.l(editable, y86Var.L.getPaint().getFontMetricsInt(), false);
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
