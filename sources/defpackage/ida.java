package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
public final class ida implements TextWatcher {
    public final i30 a;
    public final n7 b;
    public String c;
    public boolean d;
    public boolean e;

    public ida(n7 n7Var, i30 i30Var) {
        this.a = i30Var;
        this.b = n7Var;
    }

    public final void a() {
        this.e = true;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        String obj = editable.toString();
        boolean isEmpty = TextUtils.isEmpty(this.c);
        boolean isEmpty2 = TextUtils.isEmpty(obj);
        if (isEmpty && !isEmpty2) {
            b(true);
        }
        this.c = obj;
        this.a.l(this.b);
        if (!isEmpty && isEmpty2 && !this.e) {
            b(false);
        }
    }

    public final void b(boolean z) {
        if (this.d != z) {
            i30 i30Var = this.a;
            if (!i30Var.c()) {
                return;
            }
            if (z) {
                i30Var.i();
            } else {
                i30Var.h();
            }
            this.d = z;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
