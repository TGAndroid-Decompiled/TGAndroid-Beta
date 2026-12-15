package defpackage;
public abstract class nkf {
    public jrf a(prf prfVar) {
        jrf jrfVar;
        jrf jrfVar2 = jrf.d;
        synchronized (prfVar) {
            jrfVar = prfVar.b;
            if (jrfVar != jrfVar2) {
                prfVar.b = jrfVar2;
            }
        }
        return jrfVar;
    }

    public nrf b(prf prfVar) {
        nrf nrfVar;
        nrf nrfVar2 = nrf.c;
        synchronized (prfVar) {
            nrfVar = prfVar.c;
            if (nrfVar != nrfVar2) {
                prfVar.c = nrfVar2;
            }
        }
        return nrfVar;
    }

    public void c(nrf nrfVar, nrf nrfVar2) {
        nrfVar.b = nrfVar2;
    }

    public void d(nrf nrfVar, Thread thread) {
        nrfVar.a = thread;
    }

    public boolean e(prf prfVar, jrf jrfVar, jrf jrfVar2) {
        synchronized (prfVar) {
            if (prfVar.b == jrfVar) {
                prfVar.b = jrfVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(prf prfVar, Object obj, Object obj2) {
        synchronized (prfVar) {
            if (prfVar.a == obj) {
                prfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(prf prfVar, nrf nrfVar, nrf nrfVar2) {
        synchronized (prfVar) {
            if (prfVar.c == nrfVar) {
                prfVar.c = nrfVar2;
                return true;
            }
            return false;
        }
    }
}
