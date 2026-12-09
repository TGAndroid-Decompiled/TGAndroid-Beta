package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class ed5 implements TextWatcher {
    public final xe5 a;

    public ed5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        xe5 xe5Var = this.a;
        io ioVar = xe5Var.B1;
        xe5Var.l5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i2 = xe5Var.S1;
        if (codePointCount + 25 > i2) {
            str = String.valueOf(i2 - codePointCount);
        } else {
            str = null;
        }
        ioVar.a();
        ioVar.setText(str);
        if (codePointCount >= i2) {
            i = -1280137;
        } else {
            i = -1;
        }
        ioVar.setTextColor(i);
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
