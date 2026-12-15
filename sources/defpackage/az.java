package defpackage;

import android.os.Build;
public final class az extends ccd {
    public final hz g;

    public az(hz hzVar, ez ezVar) {
        super(ezVar);
        this.g = hzVar;
    }

    @Override
    public final void b(pcd pcdVar) {
        if ((pcdVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.b(pcdVar);
    }

    @Override
    public final void c(pcd pcdVar) {
        hz hzVar = this.g;
        yy yyVar = hzVar.V;
        ez ezVar = hzVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (pcdVar.a.c() & 8) != 0) {
            hzVar.U = true;
            ezVar.removeCallbacks(yyVar);
            ezVar.postDelayed(yyVar, 150L);
        }
    }

    @Override
    public final jgc e(pcd pcdVar, jgc jgcVar) {
        if ((pcdVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.e(pcdVar, jgcVar);
        return jgcVar;
    }
}
