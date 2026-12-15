package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class ee5 implements TextWatcher {
    public final xf5 a;

    public ee5(xf5 xf5Var) {
        this.a = xf5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        xf5 xf5Var = this.a;
        jo joVar = xf5Var.B1;
        xf5Var.l5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i2 = xf5Var.S1;
        if (codePointCount + 25 > i2) {
            str = String.valueOf(i2 - codePointCount);
        } else {
            str = null;
        }
        joVar.a();
        joVar.setText(str);
        if (codePointCount >= i2) {
            i = -1280137;
        } else {
            i = -1;
        }
        joVar.setTextColor(i);
        if (codePointCount > i2) {
            gy0.APP_ERROR.a();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
