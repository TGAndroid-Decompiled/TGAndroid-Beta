package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class pa5 implements TextWatcher {
    public final jc5 a;

    public pa5(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        jc5 jc5Var = this.a;
        hn hnVar = jc5Var.B1;
        jc5Var.l5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i2 = jc5Var.S1;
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
            jx0.APP_ERROR.a();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
