package defpackage;

import android.text.TextUtils;
public final class cx4 extends jx4 {
    public final kx4 y;

    public cx4(kx4 kx4Var) {
        super(kx4Var);
        this.y = kx4Var;
    }

    @Override
    public final void F(boolean z) {
        kx4 kx4Var = this.y;
        t7 t7Var = kx4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        kx4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        gbb gbbVar = this.y.s;
        if (isEmpty) {
            gbbVar.setStickerType(11);
            gbbVar.d.setText(jh6.M0(2131745416, null));
            return;
        }
        gbbVar.setStickerType(1);
        gbbVar.d.setText(jh6.a0(null, null, 2131747828, this.f));
    }
}
