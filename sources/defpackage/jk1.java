package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class jk1 implements TextWatcher {
    public final vk1 a;

    public jk1(vk1 vk1Var) {
        this.a = vk1Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        long parseLong;
        vk1 vk1Var = this.a;
        ak1 ak1Var = vk1Var.f1;
        gu0 gu0Var = vk1Var.O0;
        if (vk1Var.L0) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            parseLong = 0;
        } else {
            parseLong = Long.parseLong(editable.toString());
        }
        vk1Var.N0 = parseLong;
        long j = vk1Var.D0.amount;
        int i = (parseLong > j ? 1 : (parseLong == j ? 0 : -1));
        boolean z = true;
        if (i > 0) {
            vk1Var.N0 = j;
            vk1Var.L0 = true;
            gu0Var.setText(Long.toString(j));
            gu0Var.setSelection(gu0Var.getText().length());
            vk1Var.L0 = false;
        }
        if (vk1Var.N0 != vk1Var.D0.amount) {
            z = false;
        }
        vk1Var.M0 = z;
        bm.r(ak1Var);
        ak1Var.run();
        vk1Var.M0 = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
