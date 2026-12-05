package defpackage;

import android.os.Build;
public final class qy extends r9d {
    public final xy g;

    public qy(xy xyVar, uy uyVar) {
        super(uyVar);
        this.g = xyVar;
    }

    @Override
    public final void b(ead eadVar) {
        if ((eadVar.a.c() & 8) != 0) {
            xy xyVar = this.g;
            xyVar.U = false;
            xyVar.b.removeCallbacks(xyVar.V);
        }
        super.b(eadVar);
    }

    @Override
    public final void c(ead eadVar) {
        xy xyVar = this.g;
        oy oyVar = xyVar.V;
        uy uyVar = xyVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (eadVar.a.c() & 8) != 0) {
            xyVar.U = true;
            uyVar.removeCallbacks(oyVar);
            uyVar.postDelayed(oyVar, 150L);
        }
    }

    @Override
    public final wqb e(ead eadVar, wqb wqbVar) {
        if ((eadVar.a.c() & 8) != 0) {
            xy xyVar = this.g;
            xyVar.U = false;
            xyVar.b.removeCallbacks(xyVar.V);
        }
        super.e(eadVar, wqbVar);
        return wqbVar;
    }
}
