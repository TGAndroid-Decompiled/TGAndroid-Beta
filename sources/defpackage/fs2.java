package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class fs2 implements TextWatcher {
    public final byte a;
    public final ns2 b;

    public fs2(ns2 ns2Var, byte b) {
        this.a = b;
        this.b = ns2Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        ns2 ns2Var = this.b;
        switch (b) {
            case 0:
                String obj = editable.toString();
                boolean isEmpty = TextUtils.isEmpty(ns2Var.K1);
                ns2Var.K1 = obj;
                ns2Var.y1.h(0L, ns2Var.n1, 0L, 0L, null, false, obj, isEmpty);
                return;
            default:
                ns2Var.L1 = editable.toString();
                ns2Var.z1.k3.O(true);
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
