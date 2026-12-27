package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class bt2 implements TextWatcher {
    public final byte a;
    public final it2 b;

    public bt2(it2 it2Var, byte b) {
        this.a = b;
        this.b = it2Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        it2 it2Var = this.b;
        switch (b) {
            case 0:
                String obj = editable.toString();
                boolean isEmpty = TextUtils.isEmpty(it2Var.K1);
                it2Var.K1 = obj;
                it2Var.y1.h(0L, it2Var.n1, 0L, 0L, null, false, obj, isEmpty);
                return;
            default:
                it2Var.L1 = editable.toString();
                it2Var.z1.j3.O(true);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
