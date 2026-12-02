package defpackage;
public final class cvd extends lcf {
    @Override
    public final wud a(c0e c0eVar) {
        wud wudVar;
        wud wudVar2 = wud.d;
        synchronized (c0eVar) {
            wudVar = c0eVar.b;
            if (wudVar != wudVar2) {
                c0eVar.b = wudVar2;
            }
        }
        return wudVar;
    }

    @Override
    public final evd b(c0e c0eVar) {
        evd evdVar;
        evd evdVar2 = evd.c;
        synchronized (c0eVar) {
            evdVar = c0eVar.c;
            if (evdVar != evdVar2) {
                c0eVar.c = evdVar2;
            }
        }
        return evdVar;
    }

    @Override
    public final void c(evd evdVar, evd evdVar2) {
        evdVar.b = evdVar2;
    }

    @Override
    public final void d(evd evdVar, Thread thread) {
        evdVar.a = thread;
    }

    @Override
    public final boolean e(c0e c0eVar, wud wudVar, wud wudVar2) {
        synchronized (c0eVar) {
            if (c0eVar.b == wudVar) {
                c0eVar.b = wudVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(kvd kvdVar, Object obj, Object obj2) {
        synchronized (kvdVar) {
            if (kvdVar.a == obj) {
                kvdVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(kvd kvdVar, evd evdVar, evd evdVar2) {
        synchronized (kvdVar) {
            if (kvdVar.c == evdVar) {
                kvdVar.c = evdVar2;
                return true;
            }
            return false;
        }
    }
}
