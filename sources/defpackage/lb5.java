package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class lb5 implements TextWatcher {
    public final fd5 a;

    public lb5(fd5 fd5Var) {
        this.a = fd5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        fd5 fd5Var = this.a;
        vn vnVar = fd5Var.B1;
        fd5Var.l5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i2 = fd5Var.S1;
        if (codePointCount + 25 > i2) {
            str = String.valueOf(i2 - codePointCount);
        } else {
            str = null;
        }
        vnVar.a();
        vnVar.setText(str);
        if (codePointCount >= i2) {
            i = -1280137;
        } else {
            i = -1;
        }
        vnVar.setTextColor(i);
        if (codePointCount > i2) {
            wx0.APP_ERROR.a();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
