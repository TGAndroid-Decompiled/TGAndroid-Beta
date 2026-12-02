package defpackage;
public abstract class scf {
    public void a(hbf hbfVar, hbf hbfVar2) {
        hbfVar.b = hbfVar2;
    }

    public void b(hbf hbfVar, Thread thread) {
        hbfVar.a = thread;
    }

    public boolean c(hgf hgfVar, one oneVar, one oneVar2) {
        synchronized (hgfVar) {
            if (hgfVar.b == oneVar) {
                hgfVar.b = oneVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(hgf hgfVar, Object obj, Object obj2) {
        synchronized (hgfVar) {
            if (hgfVar.a == obj) {
                hgfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(hgf hgfVar, hbf hbfVar, hbf hbfVar2) {
        synchronized (hgfVar) {
            if (hgfVar.c == hbfVar) {
                hgfVar.c = hbfVar2;
                return true;
            }
            return false;
        }
    }
}
