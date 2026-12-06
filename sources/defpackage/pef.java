package defpackage;
public abstract class pef {
    public void a(bdf bdfVar, bdf bdfVar2) {
        bdfVar.b = bdfVar2;
    }

    public void b(bdf bdfVar, Thread thread) {
        bdfVar.a = thread;
    }

    public boolean c(bif bifVar, ipe ipeVar, ipe ipeVar2) {
        synchronized (bifVar) {
            if (bifVar.b == ipeVar) {
                bifVar.b = ipeVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(bif bifVar, Object obj, Object obj2) {
        synchronized (bifVar) {
            if (bifVar.a == obj) {
                bifVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(bif bifVar, bdf bdfVar, bdf bdfVar2) {
        synchronized (bifVar) {
            if (bifVar.c == bdfVar) {
                bifVar.c = bdfVar2;
                return true;
            }
            return false;
        }
    }
}
