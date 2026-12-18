package defpackage;
public abstract class kwf {
    public p1g a(v1g v1gVar) {
        p1g p1gVar;
        p1g p1gVar2 = p1g.d;
        synchronized (v1gVar) {
            p1gVar = v1gVar.b;
            if (p1gVar != p1gVar2) {
                v1gVar.b = p1gVar2;
            }
        }
        return p1gVar;
    }

    public t1g b(v1g v1gVar) {
        t1g t1gVar;
        t1g t1gVar2 = t1g.c;
        synchronized (v1gVar) {
            t1gVar = v1gVar.c;
            if (t1gVar != t1gVar2) {
                v1gVar.c = t1gVar2;
            }
        }
        return t1gVar;
    }

    public void c(t1g t1gVar, t1g t1gVar2) {
        t1gVar.b = t1gVar2;
    }

    public void d(t1g t1gVar, Thread thread) {
        t1gVar.a = thread;
    }

    public boolean e(v1g v1gVar, p1g p1gVar, p1g p1gVar2) {
        synchronized (v1gVar) {
            if (v1gVar.b == p1gVar) {
                v1gVar.b = p1gVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(v1g v1gVar, Object obj, Object obj2) {
        synchronized (v1gVar) {
            if (v1gVar.a == obj) {
                v1gVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(v1g v1gVar, t1g t1gVar, t1g t1gVar2) {
        synchronized (v1gVar) {
            if (v1gVar.c == t1gVar) {
                v1gVar.c = t1gVar2;
                return true;
            }
            return false;
        }
    }
}
