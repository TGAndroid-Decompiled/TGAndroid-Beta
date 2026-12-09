package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class pq2 implements TextWatcher {
    public final byte a;
    public final xq2 b;

    public pq2(xq2 xq2Var, byte b) {
        this.a = b;
        this.b = xq2Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        xq2 xq2Var = this.b;
        switch (b) {
            case 0:
                String obj = editable.toString();
                boolean isEmpty = TextUtils.isEmpty(xq2Var.H1);
                xq2Var.H1 = obj;
                xq2Var.v1.h(0L, xq2Var.k1, 0L, 0L, null, false, obj, isEmpty);
                return;
            default:
                xq2Var.I1 = editable.toString();
                xq2Var.w1.h3.O(true);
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
