package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class lc6 implements TextWatcher {
    public final byte a;
    public final pc6 b;

    public lc6(pc6 pc6Var, byte b) {
        this.a = b;
        this.b = pc6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        pc6 pc6Var = this.b;
        switch (b) {
            case 0:
                if (!pc6Var.O) {
                    if (editable.toString().equals("0")) {
                        pc6Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            pc6Var.d0();
                            return;
                        } else {
                            pc6Var.c0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        pc6Var.d0();
                        return;
                    }
                }
                return;
            default:
                ry3.l(editable, pc6Var.L.getPaint().getFontMetricsInt(), false);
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
