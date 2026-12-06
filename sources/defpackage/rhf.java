package defpackage;
public abstract class rhf {
    public rof a(xof xofVar) {
        rof rofVar;
        rof rofVar2 = rof.d;
        synchronized (xofVar) {
            rofVar = xofVar.b;
            if (rofVar != rofVar2) {
                xofVar.b = rofVar2;
            }
        }
        return rofVar;
    }

    public vof b(xof xofVar) {
        vof vofVar;
        vof vofVar2 = vof.c;
        synchronized (xofVar) {
            vofVar = xofVar.c;
            if (vofVar != vofVar2) {
                xofVar.c = vofVar2;
            }
        }
        return vofVar;
    }

    public void c(vof vofVar, vof vofVar2) {
        vofVar.b = vofVar2;
    }

    public void d(vof vofVar, Thread thread) {
        vofVar.a = thread;
    }

    public boolean e(xof xofVar, rof rofVar, rof rofVar2) {
        synchronized (xofVar) {
            if (xofVar.b == rofVar) {
                xofVar.b = rofVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(xof xofVar, Object obj, Object obj2) {
        synchronized (xofVar) {
            if (xofVar.a == obj) {
                xofVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(xof xofVar, vof vofVar, vof vofVar2) {
        synchronized (xofVar) {
            if (xofVar.c == vofVar) {
                xofVar.c = vofVar2;
                return true;
            }
            return false;
        }
    }
}
