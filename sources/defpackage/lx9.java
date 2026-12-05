package defpackage;

import android.view.Surface;
public final class lx9 implements iy9 {
    public final wx9 a;

    public lx9(wx9 wx9Var) {
        this.a = wx9Var;
    }

    @Override
    public final void a(int i, int i2) {
        pl.e3(new vt(this, i / i2, (byte) 4));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final Surface getSurface() {
        return this.a.r0;
    }
}
