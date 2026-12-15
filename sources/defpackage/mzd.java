package defpackage;
public final class mzd extends ahf {
    @Override
    public final gzd a(m4e m4eVar) {
        gzd gzdVar;
        gzd gzdVar2 = gzd.d;
        synchronized (m4eVar) {
            gzdVar = m4eVar.b;
            if (gzdVar != gzdVar2) {
                m4eVar.b = gzdVar2;
            }
        }
        return gzdVar;
    }

    @Override
    public final ozd b(m4e m4eVar) {
        ozd ozdVar;
        ozd ozdVar2 = ozd.c;
        synchronized (m4eVar) {
            ozdVar = m4eVar.c;
            if (ozdVar != ozdVar2) {
                m4eVar.c = ozdVar2;
            }
        }
        return ozdVar;
    }

    @Override
    public final void c(ozd ozdVar, ozd ozdVar2) {
        ozdVar.b = ozdVar2;
    }

    @Override
    public final void d(ozd ozdVar, Thread thread) {
        ozdVar.a = thread;
    }

    @Override
    public final boolean e(m4e m4eVar, gzd gzdVar, gzd gzdVar2) {
        synchronized (m4eVar) {
            if (m4eVar.b == gzdVar) {
                m4eVar.b = gzdVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(uzd uzdVar, Object obj, Object obj2) {
        synchronized (uzdVar) {
            if (uzdVar.a == obj) {
                uzdVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(uzd uzdVar, ozd ozdVar, ozd ozdVar2) {
        synchronized (uzdVar) {
            if (uzdVar.c == ozdVar) {
                uzdVar.c = ozdVar2;
                return true;
            }
            return false;
        }
    }
}
