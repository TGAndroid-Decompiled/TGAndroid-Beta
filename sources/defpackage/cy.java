package defpackage;

import android.os.Build;
public final class cy extends z6d {
    public final jy g;

    public cy(jy jyVar, gy gyVar) {
        super(gyVar);
        this.g = jyVar;
    }

    @Override
    public final void b(m7d m7dVar) {
        if ((m7dVar.a.c() & 8) != 0) {
            jy jyVar = this.g;
            jyVar.U = false;
            jyVar.b.removeCallbacks(jyVar.V);
        }
        super.b(m7dVar);
    }

    @Override
    public final void c(m7d m7dVar) {
        jy jyVar = this.g;
        zx zxVar = jyVar.V;
        gy gyVar = jyVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (m7dVar.a.c() & 8) != 0) {
            jyVar.U = true;
            gyVar.removeCallbacks(zxVar);
            gyVar.postDelayed(zxVar, 150L);
        }
    }

    @Override
    public final thb e(m7d m7dVar, thb thbVar) {
        if ((m7dVar.a.c() & 8) != 0) {
            jy jyVar = this.g;
            jyVar.U = false;
            jyVar.b.removeCallbacks(jyVar.V);
        }
        super.e(m7dVar, thbVar);
        return thbVar;
    }
}
