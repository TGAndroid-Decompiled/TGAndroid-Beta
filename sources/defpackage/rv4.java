package defpackage;

import android.text.TextUtils;
public final class rv4 extends yv4 {
    public final zv4 y;

    public rv4(zv4 zv4Var) {
        super(zv4Var);
        this.y = zv4Var;
    }

    @Override
    public final void F(boolean z) {
        zv4 zv4Var = this.y;
        r7 r7Var = zv4Var.H;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        zv4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        z7b z7bVar = this.y.s;
        if (isEmpty) {
            z7bVar.setStickerType(11);
            z7bVar.d.setText(ve6.M0(2131745480, null));
            return;
        }
        z7bVar.setStickerType(1);
        z7bVar.d.setText(ve6.a0(null, null, 2131747889, this.f));
    }
}
