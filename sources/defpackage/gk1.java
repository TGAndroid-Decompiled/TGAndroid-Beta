package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class gk1 implements TextWatcher {
    public final sk1 a;

    public gk1(sk1 sk1Var) {
        this.a = sk1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        sk1 sk1Var = this.a;
        xj1 xj1Var = sk1Var.f1;
        gu0 gu0Var = sk1Var.O0;
        if (sk1Var.L0) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            parseLong = 0;
        } else {
            parseLong = Long.parseLong(editable.toString());
        }
        sk1Var.N0 = parseLong;
        long j = sk1Var.D0.amount;
        int i = (parseLong > j ? 1 : (parseLong == j ? 0 : -1));
        boolean z = true;
        if (i > 0) {
            sk1Var.N0 = j;
            sk1Var.L0 = true;
            gu0Var.setText(Long.toString(j));
            gu0Var.setSelection(gu0Var.getText().length());
            sk1Var.L0 = false;
        }
        if (sk1Var.N0 != sk1Var.D0.amount) {
            z = false;
        }
        sk1Var.M0 = z;
        am.r(xj1Var);
        xj1Var.run();
        sk1Var.M0 = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
