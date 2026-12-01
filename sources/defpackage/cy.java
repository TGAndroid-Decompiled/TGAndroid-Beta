package defpackage;

import android.os.Build;
public final class cy extends d7d {
    public final jy g;

    public cy(jy jyVar, gy gyVar) {
        super(gyVar);
        this.g = jyVar;
    }

    @Override
    public final void b(q7d q7dVar) {
        if ((q7dVar.a.c() & 8) != 0) {
            jy jyVar = this.g;
            jyVar.U = false;
            jyVar.b.removeCallbacks(jyVar.V);
        }
        super.b(q7dVar);
    }

    @Override
    public final void c(q7d q7dVar) {
        jy jyVar = this.g;
        zx zxVar = jyVar.V;
        gy gyVar = jyVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (q7dVar.a.c() & 8) != 0) {
            jyVar.U = true;
            gyVar.removeCallbacks(zxVar);
            gyVar.postDelayed(zxVar, 150L);
        }
    }

    @Override
    public final xhb e(q7d q7dVar, xhb xhbVar) {
        if ((q7dVar.a.c() & 8) != 0) {
            jy jyVar = this.g;
            jyVar.U = false;
            jyVar.b.removeCallbacks(jyVar.V);
        }
        super.e(q7dVar, xhbVar);
        return xhbVar;
    }
}
