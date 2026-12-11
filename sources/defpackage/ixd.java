package defpackage;
public final class ixd extends vef {
    @Override
    public final cxd a(i2e i2eVar) {
        cxd cxdVar;
        cxd cxdVar2 = cxd.d;
        synchronized (i2eVar) {
            cxdVar = i2eVar.b;
            if (cxdVar != cxdVar2) {
                i2eVar.b = cxdVar2;
            }
        }
        return cxdVar;
    }

    @Override
    public final kxd b(i2e i2eVar) {
        kxd kxdVar;
        kxd kxdVar2 = kxd.c;
        synchronized (i2eVar) {
            kxdVar = i2eVar.c;
            if (kxdVar != kxdVar2) {
                i2eVar.c = kxdVar2;
            }
        }
        return kxdVar;
    }

    @Override
    public final void c(kxd kxdVar, kxd kxdVar2) {
        kxdVar.b = kxdVar2;
    }

    @Override
    public final void d(kxd kxdVar, Thread thread) {
        kxdVar.a = thread;
    }

    @Override
    public final boolean e(i2e i2eVar, cxd cxdVar, cxd cxdVar2) {
        synchronized (i2eVar) {
            if (i2eVar.b == cxdVar) {
                i2eVar.b = cxdVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(qxd qxdVar, Object obj, Object obj2) {
        synchronized (qxdVar) {
            if (qxdVar.a == obj) {
                qxdVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(qxd qxdVar, kxd kxdVar, kxd kxdVar2) {
        synchronized (qxdVar) {
            if (qxdVar.c == kxdVar) {
                qxdVar.c = kxdVar2;
                return true;
            }
            return false;
        }
    }
}
