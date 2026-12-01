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
        a8b a8bVar = this.y.s;
        if (isEmpty) {
            a8bVar.setStickerType(11);
            a8bVar.d.setText(ue6.M0(2131745478, null));
            return;
        }
        a8bVar.setStickerType(1);
        a8bVar.d.setText(ue6.a0(null, null, 2131747887, this.f));
    }
}
