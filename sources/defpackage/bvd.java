package defpackage;
public final class bvd extends kcf {
    @Override
    public final vud a(b0e b0eVar) {
        vud vudVar;
        vud vudVar2 = vud.d;
        synchronized (b0eVar) {
            vudVar = b0eVar.b;
            if (vudVar != vudVar2) {
                b0eVar.b = vudVar2;
            }
        }
        return vudVar;
    }

    @Override
    public final dvd b(b0e b0eVar) {
        dvd dvdVar;
        dvd dvdVar2 = dvd.c;
        synchronized (b0eVar) {
            dvdVar = b0eVar.c;
            if (dvdVar != dvdVar2) {
                b0eVar.c = dvdVar2;
            }
        }
        return dvdVar;
    }

    @Override
    public final void c(dvd dvdVar, dvd dvdVar2) {
        dvdVar.b = dvdVar2;
    }

    @Override
    public final void d(dvd dvdVar, Thread thread) {
        dvdVar.a = thread;
    }

    @Override
    public final boolean e(b0e b0eVar, vud vudVar, vud vudVar2) {
        synchronized (b0eVar) {
            if (b0eVar.b == vudVar) {
                b0eVar.b = vudVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(jvd jvdVar, Object obj, Object obj2) {
        synchronized (jvdVar) {
            if (jvdVar.a == obj) {
                jvdVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(jvd jvdVar, dvd dvdVar, dvd dvdVar2) {
        synchronized (jvdVar) {
            if (jvdVar.c == dvdVar) {
                jvdVar.c = dvdVar2;
                return true;
            }
            return false;
        }
    }
}
