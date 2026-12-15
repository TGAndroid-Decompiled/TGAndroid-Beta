package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class ic6 implements TextWatcher {
    public final byte a;
    public final mc6 b;

    public ic6(mc6 mc6Var, byte b) {
        this.a = b;
        this.b = mc6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        mc6 mc6Var = this.b;
        switch (b) {
            case 0:
                if (!mc6Var.O) {
                    if (editable.toString().equals("0")) {
                        mc6Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            mc6Var.d0();
                            return;
                        } else {
                            mc6Var.c0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        mc6Var.d0();
                        return;
                    }
                }
                return;
            default:
                qy3.l(editable, mc6Var.L.getPaint().getFontMetricsInt(), false);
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
