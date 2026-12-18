package defpackage;

import android.os.Build;
public final class lia implements y85, x85 {
    public final mia a;

    public lia(mia miaVar) {
        this.a = miaVar;
    }

    @Override
    public final int h() {
        return j6c.u0(j6c.X5, this.a.K0);
    }

    @Override
    public final void r(int i) {
        mia miaVar = this.a;
        jw3 jw3Var = miaVar.f2;
        if (Build.VERSION.SDK_INT >= 31 && jw3Var != null) {
            if (dfe.a(i, 4)) {
                jw3Var.h(miaVar.Y0.e());
            }
            jw3Var.e(miaVar.h2, miaVar.b.getWidth(), miaVar.b.getHeight());
        }
    }
}
