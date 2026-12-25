package defpackage;
public abstract class pxf {
    public s2g a(y2g y2gVar) {
        s2g s2gVar;
        s2g s2gVar2 = s2g.d;
        synchronized (y2gVar) {
            s2gVar = y2gVar.b;
            if (s2gVar != s2gVar2) {
                y2gVar.b = s2gVar2;
            }
        }
        return s2gVar;
    }

    public w2g b(y2g y2gVar) {
        w2g w2gVar;
        w2g w2gVar2 = w2g.c;
        synchronized (y2gVar) {
            w2gVar = y2gVar.c;
            if (w2gVar != w2gVar2) {
                y2gVar.c = w2gVar2;
            }
        }
        return w2gVar;
    }

    public void c(w2g w2gVar, w2g w2gVar2) {
        w2gVar.b = w2gVar2;
    }

    public void d(w2g w2gVar, Thread thread) {
        w2gVar.a = thread;
    }

    public boolean e(y2g y2gVar, s2g s2gVar, s2g s2gVar2) {
        synchronized (y2gVar) {
            if (y2gVar.b == s2gVar) {
                y2gVar.b = s2gVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(y2g y2gVar, Object obj, Object obj2) {
        synchronized (y2gVar) {
            if (y2gVar.a == obj) {
                y2gVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(y2g y2gVar, w2g w2gVar, w2g w2gVar2) {
        synchronized (y2gVar) {
            if (y2gVar.c == w2gVar) {
                y2gVar.c = w2gVar2;
                return true;
            }
            return false;
        }
    }
}
