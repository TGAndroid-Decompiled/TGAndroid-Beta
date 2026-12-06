package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class dk1 implements TextWatcher {
    public final pk1 a;

    public dk1(pk1 pk1Var) {
        this.a = pk1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        pk1 pk1Var = this.a;
        vj1 vj1Var = pk1Var.f1;
        bu0 bu0Var = pk1Var.O0;
        if (pk1Var.L0) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            parseLong = 0;
        } else {
            parseLong = Long.parseLong(editable.toString());
        }
        pk1Var.N0 = parseLong;
        long j = pk1Var.D0.amount;
        int i = (parseLong > j ? 1 : (parseLong == j ? 0 : -1));
        boolean z = true;
        if (i > 0) {
            pk1Var.N0 = j;
            pk1Var.L0 = true;
            bu0Var.setText(Long.toString(j));
            bu0Var.setSelection(bu0Var.getText().length());
            pk1Var.L0 = false;
        }
        if (pk1Var.N0 != pk1Var.D0.amount) {
            z = false;
        }
        pk1Var.M0 = z;
        ul.r(vj1Var);
        vj1Var.run();
        pk1Var.M0 = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
