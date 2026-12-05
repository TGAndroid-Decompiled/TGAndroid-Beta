package defpackage;
public final class rwd extends def {
    @Override
    public final lwd a(r1e r1eVar) {
        lwd lwdVar;
        lwd lwdVar2 = lwd.d;
        synchronized (r1eVar) {
            lwdVar = r1eVar.b;
            if (lwdVar != lwdVar2) {
                r1eVar.b = lwdVar2;
            }
        }
        return lwdVar;
    }

    @Override
    public final twd b(r1e r1eVar) {
        twd twdVar;
        twd twdVar2 = twd.c;
        synchronized (r1eVar) {
            twdVar = r1eVar.c;
            if (twdVar != twdVar2) {
                r1eVar.c = twdVar2;
            }
        }
        return twdVar;
    }

    @Override
    public final void c(twd twdVar, twd twdVar2) {
        twdVar.b = twdVar2;
    }

    @Override
    public final void d(twd twdVar, Thread thread) {
        twdVar.a = thread;
    }

    @Override
    public final boolean e(r1e r1eVar, lwd lwdVar, lwd lwdVar2) {
        synchronized (r1eVar) {
            if (r1eVar.b == lwdVar) {
                r1eVar.b = lwdVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(zwd zwdVar, Object obj, Object obj2) {
        synchronized (zwdVar) {
            if (zwdVar.a == obj) {
                zwdVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(zwd zwdVar, twd twdVar, twd twdVar2) {
        synchronized (zwdVar) {
            if (zwdVar.c == twdVar) {
                zwdVar.c = twdVar2;
                return true;
            }
            return false;
        }
    }
}
