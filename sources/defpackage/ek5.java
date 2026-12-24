package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class ek5 implements TextWatcher {
    public final yl5 a;

    public ek5(yl5 yl5Var) {
        this.a = yl5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        yl5 yl5Var = this.a;
        kp kpVar = yl5Var.E1;
        yl5Var.o5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i2 = yl5Var.V1;
        if (codePointCount + 25 > i2) {
            str = String.valueOf(i2 - codePointCount);
        } else {
            str = null;
        }
        kpVar.a();
        kpVar.setText(str);
        if (codePointCount >= i2) {
            i = -1280137;
        } else {
            i = -1;
        }
        kpVar.setTextColor(i);
        if (codePointCount > i2) {
            tz0.APP_ERROR.a();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
