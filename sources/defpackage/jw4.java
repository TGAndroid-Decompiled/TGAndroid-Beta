package defpackage;

import android.text.TextUtils;
public final class jw4 extends qw4 {
    public final rw4 y;

    public jw4(rw4 rw4Var) {
        super(rw4Var);
        this.y = rw4Var;
    }

    @Override
    public final void F(boolean z) {
        rw4 rw4Var = this.y;
        r7 r7Var = rw4Var.H;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        rw4Var.s.e(z, true);
    }

    @Override
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        s8b s8bVar = this.y.s;
        if (isEmpty) {
            s8bVar.setStickerType(11);
            s8bVar.d.setText(of6.M0(2131745475, null));
            return;
        }
        s8bVar.setStickerType(1);
        s8bVar.d.setText(of6.a0(null, null, 2131747884, this.f));
    }
}
