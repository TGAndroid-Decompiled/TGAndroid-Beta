package defpackage;

import android.text.TextUtils;
public final class sx4 extends ay4 {
    public final by4 y;

    public sx4(by4 by4Var) {
        super(by4Var);
        this.y = by4Var;
    }

    @Override
    public final void F(boolean z) {
        by4 by4Var = this.y;
        t7 t7Var = by4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        by4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        xcb xcbVar = this.y.s;
        if (isEmpty) {
            xcbVar.setStickerType(11);
            xcbVar.d.setText(ii6.M0(2131745400, null));
            return;
        }
        xcbVar.setStickerType(1);
        xcbVar.d.setText(ii6.a0(null, null, 2131747812, this.f));
    }
}
