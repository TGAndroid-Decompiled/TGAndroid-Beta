package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class jb5 implements TextWatcher {
    public final dd5 a;

    public jb5(dd5 dd5Var) {
        this.a = dd5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        dd5 dd5Var = this.a;
        un unVar = dd5Var.B1;
        dd5Var.l5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i2 = dd5Var.S1;
        if (codePointCount + 25 > i2) {
            str = String.valueOf(i2 - codePointCount);
        } else {
            str = null;
        }
        unVar.a();
        unVar.setText(str);
        if (codePointCount >= i2) {
            i = -1280137;
        } else {
            i = -1;
        }
        unVar.setTextColor(i);
        if (codePointCount > i2) {
            vx0.APP_ERROR.a();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
