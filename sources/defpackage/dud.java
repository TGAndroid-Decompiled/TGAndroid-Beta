package defpackage;
public final class dud extends lbf {
    @Override
    public final xtd a(czd czdVar) {
        xtd xtdVar;
        xtd xtdVar2 = xtd.d;
        synchronized (czdVar) {
            xtdVar = czdVar.b;
            if (xtdVar != xtdVar2) {
                czdVar.b = xtdVar2;
            }
        }
        return xtdVar;
    }

    @Override
    public final fud b(czd czdVar) {
        fud fudVar;
        fud fudVar2 = fud.c;
        synchronized (czdVar) {
            fudVar = czdVar.c;
            if (fudVar != fudVar2) {
                czdVar.c = fudVar2;
            }
        }
        return fudVar;
    }

    @Override
    public final void c(fud fudVar, fud fudVar2) {
        fudVar.b = fudVar2;
    }

    @Override
    public final void d(fud fudVar, Thread thread) {
        fudVar.a = thread;
    }

    @Override
    public final boolean e(czd czdVar, xtd xtdVar, xtd xtdVar2) {
        synchronized (czdVar) {
            if (czdVar.b == xtdVar) {
                czdVar.b = xtdVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(lud ludVar, Object obj, Object obj2) {
        synchronized (ludVar) {
            if (ludVar.a == obj) {
                ludVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(lud ludVar, fud fudVar, fud fudVar2) {
        synchronized (ludVar) {
            if (ludVar.c == fudVar) {
                ludVar.c = fudVar2;
                return true;
            }
            return false;
        }
    }
}
