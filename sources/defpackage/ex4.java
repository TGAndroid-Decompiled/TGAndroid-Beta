package defpackage;

import android.text.TextUtils;
public final class ex4 extends lx4 {
    public final mx4 y;

    public ex4(mx4 mx4Var) {
        super(mx4Var);
        this.y = mx4Var;
    }

    @Override
    public final void F(boolean z) {
        mx4 mx4Var = this.y;
        t7 t7Var = mx4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        mx4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        kbb kbbVar = this.y.s;
        if (isEmpty) {
            kbbVar.setStickerType(11);
            kbbVar.d.setText(kh6.M0(2131745424, null));
            return;
        }
        kbbVar.setStickerType(1);
        kbbVar.d.setText(kh6.a0(null, null, 2131747836, this.f));
    }
}
