package defpackage;

import android.text.TextUtils;
public final class qv4 extends xv4 {
    public final yv4 y;

    public qv4(yv4 yv4Var) {
        super(yv4Var);
        this.y = yv4Var;
    }

    @Override
    public final void F(boolean z) {
        yv4 yv4Var = this.y;
        r7 r7Var = yv4Var.H;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        yv4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        w7b w7bVar = this.y.s;
        if (isEmpty) {
            w7bVar.setStickerType(11);
            w7bVar.d.setText(ue6.M0(2131745480, null));
            return;
        }
        w7bVar.setStickerType(1);
        w7bVar.d.setText(ue6.a0(null, null, 2131747889, this.f));
    }
}
