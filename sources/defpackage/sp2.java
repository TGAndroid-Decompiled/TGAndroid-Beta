package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class sp2 implements TextWatcher {
    public final byte a;
    public final aq2 b;

    public sp2(aq2 aq2Var, byte b) {
        this.a = b;
        this.b = aq2Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        aq2 aq2Var = this.b;
        switch (b) {
            case 0:
                String obj = editable.toString();
                boolean isEmpty = TextUtils.isEmpty(aq2Var.H1);
                aq2Var.H1 = obj;
                aq2Var.v1.h(0L, aq2Var.k1, 0L, 0L, null, false, obj, isEmpty);
                return;
            default:
                aq2Var.I1 = editable.toString();
                aq2Var.w1.g3.O(true);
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
