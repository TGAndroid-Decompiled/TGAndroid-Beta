package defpackage;
public final class ozd extends chf {
    @Override
    public final izd a(o4e o4eVar) {
        izd izdVar;
        izd izdVar2 = izd.d;
        synchronized (o4eVar) {
            izdVar = o4eVar.b;
            if (izdVar != izdVar2) {
                o4eVar.b = izdVar2;
            }
        }
        return izdVar;
    }

    @Override
    public final qzd b(o4e o4eVar) {
        qzd qzdVar;
        qzd qzdVar2 = qzd.c;
        synchronized (o4eVar) {
            qzdVar = o4eVar.c;
            if (qzdVar != qzdVar2) {
                o4eVar.c = qzdVar2;
            }
        }
        return qzdVar;
    }

    @Override
    public final void c(qzd qzdVar, qzd qzdVar2) {
        qzdVar.b = qzdVar2;
    }

    @Override
    public final void d(qzd qzdVar, Thread thread) {
        qzdVar.a = thread;
    }

    @Override
    public final boolean e(o4e o4eVar, izd izdVar, izd izdVar2) {
        synchronized (o4eVar) {
            if (o4eVar.b == izdVar) {
                o4eVar.b = izdVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(wzd wzdVar, Object obj, Object obj2) {
        synchronized (wzdVar) {
            if (wzdVar.a == obj) {
                wzdVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(wzd wzdVar, qzd qzdVar, qzd qzdVar2) {
        synchronized (wzdVar) {
            if (wzdVar.c == qzdVar) {
                wzdVar.c = qzdVar2;
                return true;
            }
            return false;
        }
    }
}
