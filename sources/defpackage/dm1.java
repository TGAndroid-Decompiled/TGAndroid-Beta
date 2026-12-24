package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class dm1 implements TextWatcher {
    public final pm1 a;

    public dm1(pm1 pm1Var) {
        this.a = pm1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        pm1 pm1Var = this.a;
        vl1 vl1Var = pm1Var.i1;
        ad adVar = pm1Var.R0;
        if (pm1Var.O0) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            parseLong = 0;
        } else {
            parseLong = Long.parseLong(editable.toString());
        }
        pm1Var.Q0 = parseLong;
        long j = pm1Var.G0.amount;
        int i = (parseLong > j ? 1 : (parseLong == j ? 0 : -1));
        boolean z = true;
        if (i > 0) {
            pm1Var.Q0 = j;
            pm1Var.O0 = true;
            adVar.setText(Long.toString(j));
            adVar.setSelection(adVar.getText().length());
            pm1Var.O0 = false;
        }
        if (pm1Var.Q0 != pm1Var.G0.amount) {
            z = false;
        }
        pm1Var.P0 = z;
        cn.r(vl1Var);
        vl1Var.run();
        pm1Var.P0 = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
