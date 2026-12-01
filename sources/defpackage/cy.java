package defpackage;

import android.os.Build;
public final class cy extends c7d {
    public final jy g;

    public cy(jy jyVar, gy gyVar) {
        super(gyVar);
        this.g = jyVar;
    }

    @Override
    public final void b(p7d p7dVar) {
        if ((p7dVar.a.c() & 8) != 0) {
            jy jyVar = this.g;
            jyVar.U = false;
            jyVar.b.removeCallbacks(jyVar.V);
        }
        super.b(p7dVar);
    }

    @Override
    public final void c(p7d p7dVar) {
        jy jyVar = this.g;
        zx zxVar = jyVar.V;
        gy gyVar = jyVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (p7dVar.a.c() & 8) != 0) {
            jyVar.U = true;
            gyVar.removeCallbacks(zxVar);
            gyVar.postDelayed(zxVar, 150L);
        }
    }

    @Override
    public final whb e(p7d p7dVar, whb whbVar) {
        if ((p7dVar.a.c() & 8) != 0) {
            jy jyVar = this.g;
            jyVar.U = false;
            jyVar.b.removeCallbacks(jyVar.V);
        }
        super.e(p7dVar, whbVar);
        return whbVar;
    }
}
