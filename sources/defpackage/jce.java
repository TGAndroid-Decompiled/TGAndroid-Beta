package defpackage;
public final class jce extends fuf {
    @Override
    public final dce a(jhe jheVar) {
        dce dceVar;
        dce dceVar2 = dce.d;
        synchronized (jheVar) {
            dceVar = jheVar.b;
            if (dceVar != dceVar2) {
                jheVar.b = dceVar2;
            }
        }
        return dceVar;
    }

    @Override
    public final lce b(jhe jheVar) {
        lce lceVar;
        lce lceVar2 = lce.c;
        synchronized (jheVar) {
            lceVar = jheVar.c;
            if (lceVar != lceVar2) {
                jheVar.c = lceVar2;
            }
        }
        return lceVar;
    }

    @Override
    public final void c(lce lceVar, lce lceVar2) {
        lceVar.b = lceVar2;
    }

    @Override
    public final void d(lce lceVar, Thread thread) {
        lceVar.a = thread;
    }

    @Override
    public final boolean e(jhe jheVar, dce dceVar, dce dceVar2) {
        synchronized (jheVar) {
            if (jheVar.b == dceVar) {
                jheVar.b = dceVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(rce rceVar, Object obj, Object obj2) {
        synchronized (rceVar) {
            if (rceVar.a == obj) {
                rceVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(rce rceVar, lce lceVar, lce lceVar2) {
        synchronized (rceVar) {
            if (rceVar.c == lceVar) {
                rceVar.c = lceVar2;
                return true;
            }
            return false;
        }
    }
}
