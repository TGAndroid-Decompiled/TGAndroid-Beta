package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class tb5 implements TextWatcher {
    public final nd5 a;

    public tb5(nd5 nd5Var) {
        this.a = nd5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        nd5 nd5Var = this.a;
        vn vnVar = nd5Var.B1;
        nd5Var.l5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i2 = nd5Var.S1;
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
