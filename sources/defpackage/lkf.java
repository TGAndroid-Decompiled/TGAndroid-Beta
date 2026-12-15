package defpackage;
public abstract class lkf {
    public hrf a(nrf nrfVar) {
        hrf hrfVar;
        hrf hrfVar2 = hrf.d;
        synchronized (nrfVar) {
            hrfVar = nrfVar.b;
            if (hrfVar != hrfVar2) {
                nrfVar.b = hrfVar2;
            }
        }
        return hrfVar;
    }

    public lrf b(nrf nrfVar) {
        lrf lrfVar;
        lrf lrfVar2 = lrf.c;
        synchronized (nrfVar) {
            lrfVar = nrfVar.c;
            if (lrfVar != lrfVar2) {
                nrfVar.c = lrfVar2;
            }
        }
        return lrfVar;
    }

    public void c(lrf lrfVar, lrf lrfVar2) {
        lrfVar.b = lrfVar2;
    }

    public void d(lrf lrfVar, Thread thread) {
        lrfVar.a = thread;
    }

    public boolean e(nrf nrfVar, hrf hrfVar, hrf hrfVar2) {
        synchronized (nrfVar) {
            if (nrfVar.b == hrfVar) {
                nrfVar.b = hrfVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(nrf nrfVar, Object obj, Object obj2) {
        synchronized (nrfVar) {
            if (nrfVar.a == obj) {
                nrfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(nrf nrfVar, lrf lrfVar, lrf lrfVar2) {
        synchronized (nrfVar) {
            if (nrfVar.c == lrfVar) {
                nrfVar.c = lrfVar2;
                return true;
            }
            return false;
        }
    }
}
