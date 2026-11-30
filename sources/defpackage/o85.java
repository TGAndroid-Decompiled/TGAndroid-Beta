package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class o85 implements TextWatcher {
    public final ha5 a;

    public o85(ha5 ha5Var) {
        this.a = ha5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        ha5 ha5Var = this.a;
        hn hnVar = ha5Var.F1;
        ha5Var.p5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i2 = ha5Var.W1;
        if (codePointCount + 25 > i2) {
            str = String.valueOf(i2 - codePointCount);
        } else {
            str = null;
        }
        hnVar.a();
        hnVar.setText(str);
        if (codePointCount >= i2) {
            i = -1280137;
        } else {
            i = -1;
        }
        hnVar.setTextColor(i);
        if (codePointCount > i2) {
            yw0.APP_ERROR.a();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
