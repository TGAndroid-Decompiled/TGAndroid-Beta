package defpackage;

import android.text.TextUtils;
public final class uw4 extends bx4 {
    public final cx4 y;

    public uw4(cx4 cx4Var) {
        super(cx4Var);
        this.y = cx4Var;
    }

    @Override
    public final void F(boolean z) {
        cx4 cx4Var = this.y;
        s7 s7Var = cx4Var.H;
        if (s7Var != null) {
            s7Var.setShowSearchProgress(z);
        }
        cx4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        gab gabVar = this.y.s;
        if (isEmpty) {
            gabVar.setStickerType(11);
            gabVar.d.setText(ag6.M0(2131745432, null));
            return;
        }
        gabVar.setStickerType(1);
        gabVar.d.setText(ag6.a0(null, null, 2131747844, this.f));
    }
}
