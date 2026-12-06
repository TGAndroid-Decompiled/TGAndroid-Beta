package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class fa6 implements TextWatcher {
    public final byte a;
    public final ja6 b;

    public fa6(ja6 ja6Var, byte b) {
        this.a = b;
        this.b = ja6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        ja6 ja6Var = this.b;
        switch (b) {
            case 0:
                if (!ja6Var.O) {
                    if (editable.toString().equals("0")) {
                        ja6Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            ja6Var.c0();
                            return;
                        } else {
                            ja6Var.b0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        ja6Var.c0();
                        return;
                    }
                }
                return;
            default:
                yx3.l(editable, ja6Var.L.getPaint().getFontMetricsInt(), false);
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
