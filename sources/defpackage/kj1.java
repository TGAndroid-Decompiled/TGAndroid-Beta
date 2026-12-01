package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class kj1 implements TextWatcher {
    public final wj1 a;

    public kj1(wj1 wj1Var) {
        this.a = wj1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        wj1 wj1Var = this.a;
        cj1 cj1Var = wj1Var.f1;
        jt0 jt0Var = wj1Var.O0;
        if (wj1Var.L0) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            parseLong = 0;
        } else {
            parseLong = Long.parseLong(editable.toString());
        }
        wj1Var.N0 = parseLong;
        long j = wj1Var.D0.amount;
        int i = (parseLong > j ? 1 : (parseLong == j ? 0 : -1));
        boolean z = true;
        if (i > 0) {
            wj1Var.N0 = j;
            wj1Var.L0 = true;
            jt0Var.setText(Long.toString(j));
            jt0Var.setSelection(jt0Var.getText().length());
            wj1Var.L0 = false;
        }
        if (wj1Var.N0 != wj1Var.D0.amount) {
            z = false;
        }
        wj1Var.M0 = z;
        gl.r(cj1Var);
        cj1Var.run();
        wj1Var.M0 = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
