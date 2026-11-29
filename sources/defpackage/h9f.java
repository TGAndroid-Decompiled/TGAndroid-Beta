package defpackage;
public abstract class h9f {
    public void a(y7f y7fVar, y7f y7fVar2) {
        y7fVar.b = y7fVar2;
    }

    public void b(y7f y7fVar, Thread thread) {
        y7fVar.a = thread;
    }

    public boolean c(ycf ycfVar, gke gkeVar, gke gkeVar2) {
        synchronized (ycfVar) {
            if (ycfVar.b == gkeVar) {
                ycfVar.b = gkeVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(ycf ycfVar, Object obj, Object obj2) {
        synchronized (ycfVar) {
            if (ycfVar.a == obj) {
                ycfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(ycf ycfVar, y7f y7fVar, y7f y7fVar2) {
        synchronized (ycfVar) {
            if (ycfVar.c == y7fVar) {
                ycfVar.c = y7fVar2;
                return true;
            }
            return false;
        }
    }
}
