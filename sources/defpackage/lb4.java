package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class lb4 implements TextWatcher {
    public boolean a;
    public final int b;
    public final jb4 c;
    public final TextView[] d;
    public final TLRPC.TL_factCheck e;

    public lb4(int i, jb4 jb4Var, TextView[] textViewArr, TLRPC.TL_factCheck tL_factCheck) {
        this.b = i;
        this.c = jb4Var;
        this.d = textViewArr;
        this.e = tL_factCheck;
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
                jb4 jb4Var = this.c;
                bm.C3(jb4Var);
                try {
                    jb4Var.performHapticFeedback(3, 2);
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
                    i = 2131751313;
                } else {
                    i = 2131745963;
                }
                textView.setText(hi6.M0(i, null));
                TextView textView2 = textViewArr[0];
                if (z) {
                    i2 = cyb.B5;
                } else {
                    i2 = cyb.k7;
                }
                textView2.setTextColor(cyb.v0(null, i2, false));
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
