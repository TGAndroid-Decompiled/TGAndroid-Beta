package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class v86 implements TextWatcher {
    public final byte a;
    public final z86 b;

    public v86(z86 z86Var, byte b) {
        this.a = b;
        this.b = z86Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        z86 z86Var = this.b;
        switch (b) {
            case 0:
                if (!z86Var.O) {
                    if (editable.toString().equals("0")) {
                        z86Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            z86Var.b0();
                            return;
                        } else {
                            z86Var.a0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        z86Var.b0();
                        return;
                    }
                }
                return;
            default:
                zw3.l(editable, z86Var.L.getPaint().getFontMetricsInt(), false);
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
