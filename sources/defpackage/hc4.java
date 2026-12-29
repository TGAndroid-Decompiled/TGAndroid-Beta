package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
public final class hc4 implements TextWatcher {
    public boolean a;
    public final int b;
    public final fc4 c;
    public final TextView[] d;
    public final x2c e;

    public hc4(int i, fc4 fc4Var, TextView[] textViewArr, x2c x2cVar) {
        this.b = i;
        this.c = fc4Var;
        this.d = textViewArr;
        this.e = x2cVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        int i2;
        if (!this.a) {
            int length = editable.length();
            boolean z = true;
            int i3 = this.b;
            if (length > i3) {
                this.a = true;
                editable.delete(i3, editable.length());
                fc4 fc4Var = this.c;
                nm.E3(fc4Var);
                try {
                    fc4Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                this.a = false;
            }
            TextView[] textViewArr = this.d;
            if (textViewArr[0] != null) {
                if (editable.length() <= 0 && this.e != null) {
                    z = false;
                }
                TextView textView = textViewArr[0];
                if (z) {
                    i = 2131751277;
                } else {
                    i = 2131745852;
                }
                textView.setText(fj6.M0(i, null));
                TextView textView2 = textViewArr[0];
                if (z) {
                    i2 = yle.B5;
                } else {
                    i2 = yle.k7;
                }
                textView2.setTextColor(yle.v0(null, i2, false));
            }
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
