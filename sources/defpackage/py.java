package defpackage;

import android.os.Build;
public final class py extends b8d {
    public final wy g;

    public py(wy wyVar, ty tyVar) {
        super(tyVar);
        this.g = wyVar;
    }

    @Override
    public final void b(o8d o8dVar) {
        if ((o8dVar.a.c() & 8) != 0) {
            wy wyVar = this.g;
            wyVar.U = false;
            wyVar.b.removeCallbacks(wyVar.V);
        }
        super.b(o8dVar);
    }

    @Override
    public final void c(o8d o8dVar) {
        wy wyVar = this.g;
        ny nyVar = wyVar.V;
        ty tyVar = wyVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (o8dVar.a.c() & 8) != 0) {
            wyVar.U = true;
            tyVar.removeCallbacks(nyVar);
            tyVar.postDelayed(nyVar, 150L);
        }
    }

    @Override
    public final ipb e(o8d o8dVar, ipb ipbVar) {
        if ((o8dVar.a.c() & 8) != 0) {
            wy wyVar = this.g;
            wyVar.U = false;
            wyVar.b.removeCallbacks(wyVar.V);
        }
        super.e(o8dVar, ipbVar);
        return ipbVar;
    }
}
