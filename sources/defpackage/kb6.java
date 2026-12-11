package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class kb6 implements TextWatcher {
    public final byte a;
    public final ob6 b;

    public kb6(ob6 ob6Var, byte b) {
        this.a = b;
        this.b = ob6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        ob6 ob6Var = this.b;
        switch (b) {
            case 0:
                if (!ob6Var.O) {
                    if (editable.toString().equals("0")) {
                        ob6Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            ob6Var.d0();
                            return;
                        } else {
                            ob6Var.c0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        ob6Var.d0();
                        return;
                    }
                }
                return;
            default:
                ay3.l(editable, ob6Var.L.getPaint().getFontMetricsInt(), false);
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
