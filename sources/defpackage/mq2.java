package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class mq2 implements TextWatcher {
    public final byte a;
    public final tq2 b;

    public mq2(tq2 tq2Var, byte b) {
        this.a = b;
        this.b = tq2Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        tq2 tq2Var = this.b;
        switch (b) {
            case 0:
                String obj = editable.toString();
                boolean isEmpty = TextUtils.isEmpty(tq2Var.K1);
                tq2Var.K1 = obj;
                tq2Var.y1.h(0L, tq2Var.n1, 0L, 0L, null, false, obj, isEmpty);
                return;
            default:
                tq2Var.L1 = editable.toString();
                tq2Var.z1.j3.O(true);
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
