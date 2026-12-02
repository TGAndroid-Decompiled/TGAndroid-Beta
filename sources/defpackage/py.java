package defpackage;

import android.os.Build;
public final class py extends c8d {
    public final wy g;

    public py(wy wyVar, ty tyVar) {
        super(tyVar);
        this.g = wyVar;
    }

    @Override
    public final void b(p8d p8dVar) {
        if ((p8dVar.a.c() & 8) != 0) {
            wy wyVar = this.g;
            wyVar.U = false;
            wyVar.b.removeCallbacks(wyVar.V);
        }
        super.b(p8dVar);
    }

    @Override
    public final void c(p8d p8dVar) {
        wy wyVar = this.g;
        ny nyVar = wyVar.V;
        ty tyVar = wyVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (p8dVar.a.c() & 8) != 0) {
            wyVar.U = true;
            tyVar.removeCallbacks(nyVar);
            tyVar.postDelayed(nyVar, 150L);
        }
    }

    @Override
    public final jpb e(p8d p8dVar, jpb jpbVar) {
        if ((p8dVar.a.c() & 8) != 0) {
            wy wyVar = this.g;
            wyVar.U = false;
            wyVar.b.removeCallbacks(wyVar.V);
        }
        super.e(p8dVar, jpbVar);
        return jpbVar;
    }
}
