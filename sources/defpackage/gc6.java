package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class gc6 implements TextWatcher {
    public final byte a;
    public final kc6 b;

    public gc6(kc6 kc6Var, byte b) {
        this.a = b;
        this.b = kc6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        kc6 kc6Var = this.b;
        switch (b) {
            case 0:
                if (!kc6Var.O) {
                    if (editable.toString().equals("0")) {
                        kc6Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            kc6Var.d0();
                            return;
                        } else {
                            kc6Var.c0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        kc6Var.d0();
                        return;
                    }
                }
                return;
            default:
                oy3.l(editable, kc6Var.L.getPaint().getFontMetricsInt(), false);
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
