package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class nk1 implements TextWatcher {
    public final zk1 a;

    public nk1(zk1 zk1Var) {
        this.a = zk1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        zk1 zk1Var = this.a;
        fk1 fk1Var = zk1Var.i1;
        wc wcVar = zk1Var.R0;
        if (zk1Var.O0) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            parseLong = 0;
        } else {
            parseLong = Long.parseLong(editable.toString());
        }
        zk1Var.Q0 = parseLong;
        long j = zk1Var.G0.amount;
        int i = (parseLong > j ? 1 : (parseLong == j ? 0 : -1));
        boolean z = true;
        if (i > 0) {
            zk1Var.Q0 = j;
            zk1Var.O0 = true;
            wcVar.setText(Long.toString(j));
            wcVar.setSelection(wcVar.getText().length());
            zk1Var.O0 = false;
        }
        if (zk1Var.Q0 != zk1Var.G0.amount) {
            z = false;
        }
        zk1Var.P0 = z;
        nm.r(fk1Var);
        fk1Var.run();
        zk1Var.P0 = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
