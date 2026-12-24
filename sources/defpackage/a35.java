package defpackage;

import android.text.TextUtils;
public final class a35 extends h35 {
    public final i35 y;

    public a35(i35 i35Var) {
        super(i35Var);
        this.y = i35Var;
    }

    @Override
    public final void F(boolean z) {
        i35 i35Var = this.y;
        t7 t7Var = i35Var.K;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        i35Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        omb ombVar = this.y.s;
        if (isEmpty) {
            ombVar.setStickerType(11);
            ombVar.d.setText(xo6.M0(2131745319, null));
            return;
        }
        ombVar.setStickerType(1);
        ombVar.d.setText(xo6.a0(null, null, 2131747732, this.f));
    }
}
