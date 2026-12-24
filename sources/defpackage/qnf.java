package defpackage;
public abstract class qnf {
    public ruf a(xuf xufVar) {
        ruf rufVar;
        ruf rufVar2 = ruf.d;
        synchronized (xufVar) {
            rufVar = xufVar.b;
            if (rufVar != rufVar2) {
                xufVar.b = rufVar2;
            }
        }
        return rufVar;
    }

    public vuf b(xuf xufVar) {
        vuf vufVar;
        vuf vufVar2 = vuf.c;
        synchronized (xufVar) {
            vufVar = xufVar.c;
            if (vufVar != vufVar2) {
                xufVar.c = vufVar2;
            }
        }
        return vufVar;
    }

    public void c(vuf vufVar, vuf vufVar2) {
        vufVar.b = vufVar2;
    }

    public void d(vuf vufVar, Thread thread) {
        vufVar.a = thread;
    }

    public boolean e(xuf xufVar, ruf rufVar, ruf rufVar2) {
        synchronized (xufVar) {
            if (xufVar.b == rufVar) {
                xufVar.b = rufVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(xuf xufVar, Object obj, Object obj2) {
        synchronized (xufVar) {
            if (xufVar.a == obj) {
                xufVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(xuf xufVar, vuf vufVar, vuf vufVar2) {
        synchronized (xufVar) {
            if (xufVar.c == vufVar) {
                xufVar.c = vufVar2;
                return true;
            }
            return false;
        }
    }
}
