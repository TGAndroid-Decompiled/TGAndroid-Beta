package defpackage;
public abstract class e9i {
    public pdi a(vdi vdiVar) {
        pdi pdiVar;
        pdi pdiVar2 = pdi.d;
        synchronized (vdiVar) {
            pdiVar = vdiVar.b;
            if (pdiVar != pdiVar2) {
                vdiVar.b = pdiVar2;
            }
        }
        return pdiVar;
    }

    public tdi b(vdi vdiVar) {
        tdi tdiVar;
        tdi tdiVar2 = tdi.c;
        synchronized (vdiVar) {
            tdiVar = vdiVar.c;
            if (tdiVar != tdiVar2) {
                vdiVar.c = tdiVar2;
            }
        }
        return tdiVar;
    }

    public void c(tdi tdiVar, tdi tdiVar2) {
        tdiVar.b = tdiVar2;
    }

    public void d(tdi tdiVar, Thread thread) {
        tdiVar.a = thread;
    }

    public boolean e(vdi vdiVar, pdi pdiVar, pdi pdiVar2) {
        synchronized (vdiVar) {
            if (vdiVar.b == pdiVar) {
                vdiVar.b = pdiVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(vdi vdiVar, Object obj, Object obj2) {
        synchronized (vdiVar) {
            if (vdiVar.a == obj) {
                vdiVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(vdi vdiVar, tdi tdiVar, tdi tdiVar2) {
        synchronized (vdiVar) {
            if (vdiVar.c == tdiVar) {
                vdiVar.c = tdiVar2;
                return true;
            }
            return false;
        }
    }
}
