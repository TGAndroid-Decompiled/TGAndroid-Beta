package defpackage;

import android.text.TextUtils;
public final class ux4 extends cy4 {
    public final dy4 y;

    public ux4(dy4 dy4Var) {
        super(dy4Var);
        this.y = dy4Var;
    }

    @Override
    public final void F(boolean z) {
        dy4 dy4Var = this.y;
        t7 t7Var = dy4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        dy4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        zcb zcbVar = this.y.s;
        if (isEmpty) {
            zcbVar.setStickerType(11);
            zcbVar.d.setText(ki6.M0(2131745400, null));
            return;
        }
        zcbVar.setStickerType(1);
        zcbVar.d.setText(ki6.a0(null, null, 2131747812, this.f));
    }
}
