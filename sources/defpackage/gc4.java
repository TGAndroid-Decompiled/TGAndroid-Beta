package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
public final class gc4 implements TextWatcher {
    public boolean a;
    public final int b;
    public final ec4 c;
    public final TextView[] d;
    public final g0c e;

    public gc4(int i, ec4 ec4Var, TextView[] textViewArr, g0c g0cVar) {
        this.b = i;
        this.c = ec4Var;
        this.d = textViewArr;
        this.e = g0cVar;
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
                ec4 ec4Var = this.c;
                nm.E3(ec4Var);
                try {
                    ec4Var.performHapticFeedback(3, 2);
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
                    i = 2131745885;
                }
                textView.setText(ki6.M0(i, null));
                TextView textView2 = textViewArr[0];
                if (z) {
                    i2 = aje.B5;
                } else {
                    i2 = aje.k7;
                }
                textView2.setTextColor(aje.v0(null, i2, false));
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
