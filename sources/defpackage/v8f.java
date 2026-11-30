package defpackage;
public abstract class v8f {
    public void a(m7f m7fVar, m7f m7fVar2) {
        m7fVar.b = m7fVar2;
    }

    public void b(m7f m7fVar, Thread thread) {
        m7fVar.a = thread;
    }

    public boolean c(mcf mcfVar, tje tjeVar, tje tjeVar2) {
        synchronized (mcfVar) {
            if (mcfVar.b == tjeVar) {
                mcfVar.b = tjeVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(mcf mcfVar, Object obj, Object obj2) {
        synchronized (mcfVar) {
            if (mcfVar.a == obj) {
                mcfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(mcf mcfVar, m7f m7fVar, m7f m7fVar2) {
        synchronized (mcfVar) {
            if (mcfVar.c == m7fVar) {
                mcfVar.c = m7fVar2;
                return true;
            }
            return false;
        }
    }
}
