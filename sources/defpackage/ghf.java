package defpackage;
public abstract class ghf {
    public void a(qff qffVar, qff qffVar2) {
        qffVar.b = qffVar2;
    }

    public void b(qff qffVar, Thread thread) {
        qffVar.a = thread;
    }

    public boolean c(qkf qkfVar, yre yreVar, yre yreVar2) {
        synchronized (qkfVar) {
            if (qkfVar.b == yreVar) {
                qkfVar.b = yreVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(qkf qkfVar, Object obj, Object obj2) {
        synchronized (qkfVar) {
            if (qkfVar.a == obj) {
                qkfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(qkf qkfVar, qff qffVar, qff qffVar2) {
        synchronized (qkfVar) {
            if (qkfVar.c == qffVar) {
                qkfVar.c = qffVar2;
                return true;
            }
            return false;
        }
    }
}
