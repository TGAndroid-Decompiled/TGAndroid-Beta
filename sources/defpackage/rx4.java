package defpackage;

import android.text.TextUtils;
public final class rx4 extends zx4 {
    public final ay4 y;

    public rx4(ay4 ay4Var) {
        super(ay4Var);
        this.y = ay4Var;
    }

    @Override
    public final void F(boolean z) {
        ay4 ay4Var = this.y;
        t7 t7Var = ay4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        ay4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        wcb wcbVar = this.y.s;
        if (isEmpty) {
            wcbVar.setStickerType(11);
            wcbVar.d.setText(hi6.M0(2131745400, null));
            return;
        }
        wcbVar.setStickerType(1);
        wcbVar.d.setText(hi6.a0(null, null, 2131747812, this.f));
    }
}
