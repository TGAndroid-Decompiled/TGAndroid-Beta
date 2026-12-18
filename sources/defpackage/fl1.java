package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class fl1 implements TextWatcher {
    public final rl1 a;

    public fl1(rl1 rl1Var) {
        this.a = rl1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        rl1 rl1Var = this.a;
        wk1 wk1Var = rl1Var.i1;
        uu0 uu0Var = rl1Var.R0;
        if (rl1Var.O0) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            parseLong = 0;
        } else {
            parseLong = Long.parseLong(editable.toString());
        }
        rl1Var.Q0 = parseLong;
        long j = rl1Var.G0.amount;
        int i = (parseLong > j ? 1 : (parseLong == j ? 0 : -1));
        boolean z = true;
        if (i > 0) {
            rl1Var.Q0 = j;
            rl1Var.O0 = true;
            uu0Var.setText(Long.toString(j));
            uu0Var.setSelection(uu0Var.getText().length());
            rl1Var.O0 = false;
        }
        if (rl1Var.Q0 != rl1Var.G0.amount) {
            z = false;
        }
        rl1Var.P0 = z;
        cm.r(wk1Var);
        wk1Var.run();
        rl1Var.P0 = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
