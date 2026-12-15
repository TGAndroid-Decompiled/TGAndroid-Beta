package defpackage;
public abstract class ehf {
    public void a(off offVar, off offVar2) {
        offVar.b = offVar2;
    }

    public void b(off offVar, Thread thread) {
        offVar.a = thread;
    }

    public boolean c(okf okfVar, wre wreVar, wre wreVar2) {
        synchronized (okfVar) {
            if (okfVar.b == wreVar) {
                okfVar.b = wreVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(okf okfVar, Object obj, Object obj2) {
        synchronized (okfVar) {
            if (okfVar.a == obj) {
                okfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(okf okfVar, off offVar, off offVar2) {
        synchronized (okfVar) {
            if (okfVar.c == offVar) {
                okfVar.c = offVar2;
                return true;
            }
            return false;
        }
    }
}
