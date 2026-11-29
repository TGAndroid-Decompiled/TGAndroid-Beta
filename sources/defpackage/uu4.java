package defpackage;

import android.text.TextUtils;
public final class uu4 extends bv4 {
    public final cv4 y;

    public uu4(cv4 cv4Var) {
        super(cv4Var);
        this.y = cv4Var;
    }

    @Override
    public final void F(boolean z) {
        cv4 cv4Var = this.y;
        r7 r7Var = cv4Var.H;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        cv4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        v5b v5bVar = this.y.s;
        if (isEmpty) {
            v5bVar.setStickerType(11);
            v5bVar.d.setText(nd6.M0(2131745456, null));
            return;
        }
        v5bVar.setStickerType(1);
        v5bVar.d.setText(nd6.a0(null, null, 2131747865, this.f));
    }
}
