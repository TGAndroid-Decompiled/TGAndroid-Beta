package defpackage;

import android.text.TextUtils;
public final class px4 extends xx4 {
    public final yx4 y;

    public px4(yx4 yx4Var) {
        super(yx4Var);
        this.y = yx4Var;
    }

    @Override
    public final void F(boolean z) {
        yx4 yx4Var = this.y;
        t7 t7Var = yx4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        yx4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        tcb tcbVar = this.y.s;
        if (isEmpty) {
            tcbVar.setStickerType(11);
            tcbVar.d.setText(fi6.M0(2131745400, null));
            return;
        }
        tcbVar.setStickerType(1);
        tcbVar.d.setText(fi6.a0(null, null, 2131747812, this.f));
    }
}
