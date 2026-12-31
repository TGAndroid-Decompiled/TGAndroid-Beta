package defpackage;

import android.text.TextUtils;
public final class fw4 extends mw4 {
    public final nw4 y;

    public fw4(nw4 nw4Var) {
        super(nw4Var);
        this.y = nw4Var;
    }

    @Override
    public final void F(boolean z) {
        nw4 nw4Var = this.y;
        t7 t7Var = nw4Var.K;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        nw4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        r5b r5bVar = this.y.s;
        if (isEmpty) {
            r5bVar.setStickerType(11);
            r5bVar.d.setText(rf6.M0(2131745289, null));
            return;
        }
        r5bVar.setStickerType(1);
        r5bVar.d.setText(rf6.a0(null, null, 2131747702, this.f));
    }
}
