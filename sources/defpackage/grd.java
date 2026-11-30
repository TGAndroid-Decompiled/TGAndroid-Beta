package defpackage;
public final class grd extends m8f {
    @Override
    public final ard a(gwd gwdVar) {
        ard ardVar;
        ard ardVar2 = ard.d;
        synchronized (gwdVar) {
            ardVar = gwdVar.b;
            if (ardVar != ardVar2) {
                gwdVar.b = ardVar2;
            }
        }
        return ardVar;
    }

    @Override
    public final ird b(gwd gwdVar) {
        ird irdVar;
        ird irdVar2 = ird.c;
        synchronized (gwdVar) {
            irdVar = gwdVar.c;
            if (irdVar != irdVar2) {
                gwdVar.c = irdVar2;
            }
        }
        return irdVar;
    }

    @Override
    public final void c(ird irdVar, ird irdVar2) {
        irdVar.b = irdVar2;
    }

    @Override
    public final void d(ird irdVar, Thread thread) {
        irdVar.a = thread;
    }

    @Override
    public final boolean e(gwd gwdVar, ard ardVar, ard ardVar2) {
        synchronized (gwdVar) {
            if (gwdVar.b == ardVar) {
                gwdVar.b = ardVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(ord ordVar, Object obj, Object obj2) {
        synchronized (ordVar) {
            if (ordVar.a == obj) {
                ordVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(ord ordVar, ird irdVar, ird irdVar2) {
        synchronized (ordVar) {
            if (ordVar.c == irdVar) {
                ordVar.c = irdVar2;
                return true;
            }
            return false;
        }
    }
}
