package defpackage;

import android.os.Build;
public final class pz extends y2g {
    public final xz g;

    public pz(xz xzVar, uz uzVar) {
        super(uzVar);
        this.g = xzVar;
    }

    @Override
    public final void b(m3g m3gVar) {
        if ((m3gVar.a.c() & 8) != 0) {
            xz xzVar = this.g;
            xzVar.X = false;
            xzVar.b.removeCallbacks(xzVar.Y);
        }
        super.b(m3gVar);
    }

    @Override
    public final void c(m3g m3gVar) {
        xz xzVar = this.g;
        nz nzVar = xzVar.Y;
        uz uzVar = xzVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (m3gVar.a.c() & 8) != 0) {
            xzVar.X = true;
            uzVar.removeCallbacks(nzVar);
            uzVar.postDelayed(nzVar, 150L);
        }
    }

    @Override
    public final ul9 e(m3g m3gVar, ul9 ul9Var) {
        if ((m3gVar.a.c() & 8) != 0) {
            xz xzVar = this.g;
            xzVar.X = false;
            xzVar.b.removeCallbacks(xzVar.Y);
        }
        super.e(m3gVar, ul9Var);
        return ul9Var;
    }
}
