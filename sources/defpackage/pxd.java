package defpackage;
public final class pxd extends dff {
    @Override
    public final jxd a(p2e p2eVar) {
        jxd jxdVar;
        jxd jxdVar2 = jxd.d;
        synchronized (p2eVar) {
            jxdVar = p2eVar.b;
            if (jxdVar != jxdVar2) {
                p2eVar.b = jxdVar2;
            }
        }
        return jxdVar;
    }

    @Override
    public final rxd b(p2e p2eVar) {
        rxd rxdVar;
        rxd rxdVar2 = rxd.c;
        synchronized (p2eVar) {
            rxdVar = p2eVar.c;
            if (rxdVar != rxdVar2) {
                p2eVar.c = rxdVar2;
            }
        }
        return rxdVar;
    }

    @Override
    public final void c(rxd rxdVar, rxd rxdVar2) {
        rxdVar.b = rxdVar2;
    }

    @Override
    public final void d(rxd rxdVar, Thread thread) {
        rxdVar.a = thread;
    }

    @Override
    public final boolean e(p2e p2eVar, jxd jxdVar, jxd jxdVar2) {
        synchronized (p2eVar) {
            if (p2eVar.b == jxdVar) {
                p2eVar.b = jxdVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(xxd xxdVar, Object obj, Object obj2) {
        synchronized (xxdVar) {
            if (xxdVar.a == obj) {
                xxdVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(xxd xxdVar, rxd rxdVar, rxd rxdVar2) {
        synchronized (xxdVar) {
            if (xxdVar.c == rxdVar) {
                xxdVar.c = rxdVar2;
                return true;
            }
            return false;
        }
    }
}
