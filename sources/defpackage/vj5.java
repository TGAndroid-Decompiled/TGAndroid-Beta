package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class vj5 implements TextWatcher {
    public final pl5 a;

    public vj5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        pl5 pl5Var = this.a;
        ip ipVar = pl5Var.E1;
        pl5Var.o5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i2 = pl5Var.V1;
        if (codePointCount + 25 > i2) {
            str = String.valueOf(i2 - codePointCount);
        } else {
            str = null;
        }
        ipVar.a();
        ipVar.setText(str);
        if (codePointCount >= i2) {
            i = -1280137;
        } else {
            i = -1;
        }
        ipVar.setTextColor(i);
        if (codePointCount > i2) {
            oz0.APP_ERROR.a();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
