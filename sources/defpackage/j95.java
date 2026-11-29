package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class j95 implements TextWatcher {
    public final db5 a;

    public j95(db5 db5Var) {
        this.a = db5Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String str;
        int i;
        db5 db5Var = this.a;
        jo joVar = db5Var.F1;
        db5Var.p5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i2 = db5Var.W1;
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
            xx0.APP_ERROR.a();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
