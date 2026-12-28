package defpackage;

import android.os.Build;
public final class pz extends ezf {
    public final xz g;

    public pz(xz xzVar, uz uzVar) {
        super(uzVar);
        this.g = xzVar;
    }

    @Override
    public final void b(rzf rzfVar) {
        if ((rzfVar.a.c() & 8) != 0) {
            xz xzVar = this.g;
            xzVar.X = false;
            xzVar.b.removeCallbacks(xzVar.Y);
        }
        super.b(rzfVar);
    }

    @Override
    public final void c(rzf rzfVar) {
        xz xzVar = this.g;
        nz nzVar = xzVar.Y;
        uz uzVar = xzVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (rzfVar.a.c() & 8) != 0) {
            xzVar.X = true;
            uzVar.removeCallbacks(nzVar);
            uzVar.postDelayed(nzVar, 150L);
        }
    }

    @Override
    public final ck9 e(rzf rzfVar, ck9 ck9Var) {
        if ((rzfVar.a.c() & 8) != 0) {
            xz xzVar = this.g;
            xzVar.X = false;
            xzVar.b.removeCallbacks(xzVar.Y);
        }
        super.e(rzfVar, ck9Var);
        return ck9Var;
    }
}
