package defpackage;

import android.text.TextUtils;
public final class kw4 extends rw4 {
    public final sw4 y;

    public kw4(sw4 sw4Var) {
        super(sw4Var);
        this.y = sw4Var;
    }

    @Override
    public final void F(boolean z) {
        sw4 sw4Var = this.y;
        r7 r7Var = sw4Var.H;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        sw4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        t8b t8bVar = this.y.s;
        if (isEmpty) {
            t8bVar.setStickerType(11);
            t8bVar.d.setText(pf6.M0(2131745475, null));
            return;
        }
        t8bVar.setStickerType(1);
        t8bVar.d.setText(pf6.a0(null, null, 2131747884, this.f));
    }
}
