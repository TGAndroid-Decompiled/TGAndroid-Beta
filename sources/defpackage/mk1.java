package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class mk1 implements TextWatcher {
    public final yk1 a;

    public mk1(yk1 yk1Var) {
        this.a = yk1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        yk1 yk1Var = this.a;
        ek1 ek1Var = yk1Var.i1;
        wc wcVar = yk1Var.R0;
        if (yk1Var.O0) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            parseLong = 0;
        } else {
            parseLong = Long.parseLong(editable.toString());
        }
        yk1Var.Q0 = parseLong;
        long j = yk1Var.G0.amount;
        int i = (parseLong > j ? 1 : (parseLong == j ? 0 : -1));
        boolean z = true;
        if (i > 0) {
            yk1Var.Q0 = j;
            yk1Var.O0 = true;
            wcVar.setText(Long.toString(j));
            wcVar.setSelection(wcVar.getText().length());
            yk1Var.O0 = false;
        }
        if (yk1Var.Q0 != yk1Var.G0.amount) {
            z = false;
        }
        yk1Var.P0 = z;
        nm.r(ek1Var);
        ek1Var.run();
        yk1Var.P0 = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
