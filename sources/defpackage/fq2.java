package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class fq2 implements TextWatcher {
    public final byte a;
    public final nq2 b;

    public fq2(nq2 nq2Var, byte b) {
        this.a = b;
        this.b = nq2Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        nq2 nq2Var = this.b;
        switch (b) {
            case 0:
                String obj = editable.toString();
                boolean isEmpty = TextUtils.isEmpty(nq2Var.H1);
                nq2Var.H1 = obj;
                nq2Var.v1.h(0L, nq2Var.k1, 0L, 0L, null, false, obj, isEmpty);
                return;
            default:
                nq2Var.I1 = editable.toString();
                nq2Var.w1.g3.O(true);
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
