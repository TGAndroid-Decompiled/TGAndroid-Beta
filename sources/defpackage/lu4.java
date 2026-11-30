package defpackage;

import android.text.TextUtils;
public final class lu4 extends su4 {
    public final tu4 y;

    public lu4(tu4 tu4Var) {
        super(tu4Var);
        this.y = tu4Var;
    }

    @Override
    public final void F(boolean z) {
        tu4 tu4Var = this.y;
        r7 r7Var = tu4Var.H;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        tu4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        o5b o5bVar = this.y.s;
        if (isEmpty) {
            o5bVar.setStickerType(11);
            o5bVar.d.setText(sc6.M0(2131745480, null));
            return;
        }
        o5bVar.setStickerType(1);
        o5bVar.d.setText(sc6.a0(null, null, 2131747889, this.f));
    }
}
