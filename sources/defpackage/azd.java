package defpackage;
public final class azd extends ogf {
    @Override
    public final uyd a(a4e a4eVar) {
        uyd uydVar;
        uyd uydVar2 = uyd.d;
        synchronized (a4eVar) {
            uydVar = a4eVar.b;
            if (uydVar != uydVar2) {
                a4eVar.b = uydVar2;
            }
        }
        return uydVar;
    }

    @Override
    public final czd b(a4e a4eVar) {
        czd czdVar;
        czd czdVar2 = czd.c;
        synchronized (a4eVar) {
            czdVar = a4eVar.c;
            if (czdVar != czdVar2) {
                a4eVar.c = czdVar2;
            }
        }
        return czdVar;
    }

    @Override
    public final void c(czd czdVar, czd czdVar2) {
        czdVar.b = czdVar2;
    }

    @Override
    public final void d(czd czdVar, Thread thread) {
        czdVar.a = thread;
    }

    @Override
    public final boolean e(a4e a4eVar, uyd uydVar, uyd uydVar2) {
        synchronized (a4eVar) {
            if (a4eVar.b == uydVar) {
                a4eVar.b = uydVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(izd izdVar, Object obj, Object obj2) {
        synchronized (izdVar) {
            if (izdVar.a == obj) {
                izdVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(izd izdVar, czd czdVar, czd czdVar2) {
        synchronized (izdVar) {
            if (izdVar.c == czdVar) {
                izdVar.c = czdVar2;
                return true;
            }
            return false;
        }
    }
}
