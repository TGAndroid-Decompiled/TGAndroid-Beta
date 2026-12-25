package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class bm1 implements TextWatcher {
    public final nm1 a;

    public bm1(nm1 nm1Var) {
        this.a = nm1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        nm1 nm1Var = this.a;
        tl1 tl1Var = nm1Var.i1;
        ad adVar = nm1Var.R0;
        if (nm1Var.O0) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            parseLong = 0;
        } else {
            parseLong = Long.parseLong(editable.toString());
        }
        nm1Var.Q0 = parseLong;
        long j = nm1Var.G0.amount;
        int i = (parseLong > j ? 1 : (parseLong == j ? 0 : -1));
        boolean z = true;
        if (i > 0) {
            nm1Var.Q0 = j;
            nm1Var.O0 = true;
            adVar.setText(Long.toString(j));
            adVar.setSelection(adVar.getText().length());
            nm1Var.O0 = false;
        }
        if (nm1Var.Q0 != nm1Var.G0.amount) {
            z = false;
        }
        nm1Var.P0 = z;
        cn.r(tl1Var);
        tl1Var.run();
        nm1Var.P0 = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
