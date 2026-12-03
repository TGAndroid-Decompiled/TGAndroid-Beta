package defpackage;
public abstract class rcf {
    public void a(gbf gbfVar, gbf gbfVar2) {
        gbfVar.b = gbfVar2;
    }

    public void b(gbf gbfVar, Thread thread) {
        gbfVar.a = thread;
    }

    public boolean c(ggf ggfVar, nne nneVar, nne nneVar2) {
        synchronized (ggfVar) {
            if (ggfVar.b == nneVar) {
                ggfVar.b = nneVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(ggf ggfVar, Object obj, Object obj2) {
        synchronized (ggfVar) {
            if (ggfVar.a == obj) {
                ggfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(ggf ggfVar, gbf gbfVar, gbf gbfVar2) {
        synchronized (ggfVar) {
            if (ggfVar.c == gbfVar) {
                ggfVar.c = gbfVar2;
                return true;
            }
            return false;
        }
    }
}
