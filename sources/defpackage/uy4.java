package defpackage;

import android.text.TextUtils;
public final class uy4 extends bz4 {
    public final cz4 y;

    public uy4(cz4 cz4Var) {
        super(cz4Var);
        this.y = cz4Var;
    }

    @Override
    public final void F(boolean z) {
        cz4 cz4Var = this.y;
        r7 r7Var = cz4Var.K;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        cz4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        zab zabVar = this.y.s;
        if (isEmpty) {
            zabVar.setStickerType(11);
            zabVar.d.setText(ki6.M0(2131745322, null));
            return;
        }
        zabVar.setStickerType(1);
        zabVar.d.setText(ki6.a0(null, null, 2131747735, this.f));
    }
}
