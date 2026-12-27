package defpackage;

import android.text.TextUtils;
public final class u25 extends b35 {
    public final c35 y;

    public u25(c35 c35Var) {
        super(c35Var);
        this.y = c35Var;
    }

    @Override
    public final void F(boolean z) {
        c35 c35Var = this.y;
        t7 t7Var = c35Var.K;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        c35Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        hmb hmbVar = this.y.s;
        if (isEmpty) {
            hmbVar.setStickerType(11);
            hmbVar.d.setText(qo6.M0(2131745322, null));
            return;
        }
        hmbVar.setStickerType(1);
        hmbVar.d.setText(qo6.a0(null, null, 2131747735, this.f));
    }
}
