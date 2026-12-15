package defpackage;

import android.os.Build;
public final class az extends pcd {
    public final hz g;

    public az(hz hzVar, ez ezVar) {
        super(ezVar);
        this.g = hzVar;
    }

    @Override
    public final void b(cdd cddVar) {
        if ((cddVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.b(cddVar);
    }

    @Override
    public final void c(cdd cddVar) {
        hz hzVar = this.g;
        yy yyVar = hzVar.V;
        ez ezVar = hzVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (cddVar.a.c() & 8) != 0) {
            hzVar.U = true;
            ezVar.removeCallbacks(yyVar);
            ezVar.postDelayed(yyVar, 150L);
        }
    }

    @Override
    public final hza e(cdd cddVar, hza hzaVar) {
        if ((cddVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.e(cddVar, hzaVar);
        return hzaVar;
    }
}
