package defpackage;
public abstract class jih {
    public hnh a(nnh nnhVar) {
        hnh hnhVar;
        hnh hnhVar2 = hnh.d;
        synchronized (nnhVar) {
            hnhVar = nnhVar.b;
            if (hnhVar != hnhVar2) {
                nnhVar.b = hnhVar2;
            }
        }
        return hnhVar;
    }

    public lnh b(nnh nnhVar) {
        lnh lnhVar;
        lnh lnhVar2 = lnh.c;
        synchronized (nnhVar) {
            lnhVar = nnhVar.c;
            if (lnhVar != lnhVar2) {
                nnhVar.c = lnhVar2;
            }
        }
        return lnhVar;
    }

    public void c(lnh lnhVar, lnh lnhVar2) {
        lnhVar.b = lnhVar2;
    }

    public void d(lnh lnhVar, Thread thread) {
        lnhVar.a = thread;
    }

    public boolean e(nnh nnhVar, hnh hnhVar, hnh hnhVar2) {
        synchronized (nnhVar) {
            if (nnhVar.b == hnhVar) {
                nnhVar.b = hnhVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(nnh nnhVar, Object obj, Object obj2) {
        synchronized (nnhVar) {
            if (nnhVar.a == obj) {
                nnhVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(nnh nnhVar, lnh lnhVar, lnh lnhVar2) {
        synchronized (nnhVar) {
            if (nnhVar.c == lnhVar) {
                nnhVar.c = lnhVar2;
                return true;
            }
            return false;
        }
    }
}
