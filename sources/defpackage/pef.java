package defpackage;
public abstract class pef {
    public tlf a(zlf zlfVar) {
        tlf tlfVar;
        tlf tlfVar2 = tlf.d;
        synchronized (zlfVar) {
            tlfVar = zlfVar.b;
            if (tlfVar != tlfVar2) {
                zlfVar.b = tlfVar2;
            }
        }
        return tlfVar;
    }

    public xlf b(zlf zlfVar) {
        xlf xlfVar;
        xlf xlfVar2 = xlf.c;
        synchronized (zlfVar) {
            xlfVar = zlfVar.c;
            if (xlfVar != xlfVar2) {
                zlfVar.c = xlfVar2;
            }
        }
        return xlfVar;
    }

    public void c(xlf xlfVar, xlf xlfVar2) {
        xlfVar.b = xlfVar2;
    }

    public void d(xlf xlfVar, Thread thread) {
        xlfVar.a = thread;
    }

    public boolean e(zlf zlfVar, tlf tlfVar, tlf tlfVar2) {
        synchronized (zlfVar) {
            if (zlfVar.b == tlfVar) {
                zlfVar.b = tlfVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(zlf zlfVar, Object obj, Object obj2) {
        synchronized (zlfVar) {
            if (zlfVar.a == obj) {
                zlfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(zlf zlfVar, xlf xlfVar, xlf xlfVar2) {
        synchronized (zlfVar) {
            if (zlfVar.c == xlfVar) {
                zlfVar.c = xlfVar2;
                return true;
            }
            return false;
        }
    }
}
