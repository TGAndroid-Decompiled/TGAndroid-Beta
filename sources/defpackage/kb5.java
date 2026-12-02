package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class kb5 implements TextWatcher {
    public final ed5 a;

    public kb5(ed5 ed5Var) {
        this.a = ed5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        ed5 ed5Var = this.a;
        un unVar = ed5Var.B1;
        ed5Var.l5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i2 = ed5Var.S1;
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
