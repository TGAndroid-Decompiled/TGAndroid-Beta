package defpackage;
public abstract class q4i {
    public void a(z1i z1iVar, z1i z1iVar2) {
        z1iVar.b = z1iVar2;
    }

    public void b(z1i z1iVar, Thread thread) {
        z1iVar.a = thread;
    }

    public boolean c(a7i a7iVar, heh hehVar, heh hehVar2) {
        synchronized (a7iVar) {
            if (a7iVar.b == hehVar) {
                a7iVar.b = hehVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(a7i a7iVar, Object obj, Object obj2) {
        synchronized (a7iVar) {
            if (a7iVar.a == obj) {
                a7iVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(a7i a7iVar, z1i z1iVar, z1i z1iVar2) {
        synchronized (a7iVar) {
            if (a7iVar.c == z1iVar) {
                a7iVar.c = z1iVar2;
                return true;
            }
            return false;
        }
    }
}
