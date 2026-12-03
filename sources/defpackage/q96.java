package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class q96 implements TextWatcher {
    public final byte a;
    public final u96 b;

    public q96(u96 u96Var, byte b) {
        this.a = b;
        this.b = u96Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        u96 u96Var = this.b;
        switch (b) {
            case 0:
                if (!u96Var.O) {
                    if (editable.toString().equals("0")) {
                        u96Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            u96Var.c0();
                            return;
                        } else {
                            u96Var.b0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        u96Var.c0();
                        return;
                    }
                }
                return;
            default:
                tx3.l(editable, u96Var.L.getPaint().getFontMetricsInt(), false);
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
