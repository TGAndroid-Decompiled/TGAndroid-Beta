package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class jc6 implements TextWatcher {
    public final byte a;
    public final nc6 b;

    public jc6(nc6 nc6Var, byte b) {
        this.a = b;
        this.b = nc6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        nc6 nc6Var = this.b;
        switch (b) {
            case 0:
                if (!nc6Var.O) {
                    if (editable.toString().equals("0")) {
                        nc6Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            nc6Var.d0();
                            return;
                        } else {
                            nc6Var.c0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        nc6Var.d0();
                        return;
                    }
                }
                return;
            default:
                ry3.l(editable, nc6Var.L.getPaint().getFontMetricsInt(), false);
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
