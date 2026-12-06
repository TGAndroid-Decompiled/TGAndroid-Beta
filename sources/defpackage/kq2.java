package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class kq2 implements TextWatcher {
    public final byte a;
    public final sq2 b;

    public kq2(sq2 sq2Var, byte b) {
        this.a = b;
        this.b = sq2Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        sq2 sq2Var = this.b;
        switch (b) {
            case 0:
                String obj = editable.toString();
                boolean isEmpty = TextUtils.isEmpty(sq2Var.H1);
                sq2Var.H1 = obj;
                sq2Var.v1.h(0L, sq2Var.k1, 0L, 0L, null, false, obj, isEmpty);
                return;
            default:
                sq2Var.I1 = editable.toString();
                sq2Var.w1.h3.O(true);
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
