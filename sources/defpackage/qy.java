package defpackage;

import android.os.Build;
public final class qy extends b8d {
    public final xy g;

    public qy(xy xyVar, uy uyVar) {
        super(uyVar);
        this.g = xyVar;
    }

    @Override
    public final void b(o8d o8dVar) {
        if ((o8dVar.a.c() & 8) != 0) {
            xy xyVar = this.g;
            xyVar.U = false;
            xyVar.b.removeCallbacks(xyVar.V);
        }
        super.b(o8dVar);
    }

    @Override
    public final void c(o8d o8dVar) {
        xy xyVar = this.g;
        oy oyVar = xyVar.V;
        uy uyVar = xyVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (o8dVar.a.c() & 8) != 0) {
            xyVar.U = true;
            uyVar.removeCallbacks(oyVar);
            uyVar.postDelayed(oyVar, 150L);
        }
    }

    @Override
    public final jpb e(o8d o8dVar, jpb jpbVar) {
        if ((o8dVar.a.c() & 8) != 0) {
            xy xyVar = this.g;
            xyVar.U = false;
            xyVar.b.removeCallbacks(xyVar.V);
        }
        super.e(o8dVar, jpbVar);
        return jpbVar;
    }
}
