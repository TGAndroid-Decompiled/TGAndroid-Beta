package defpackage;
public abstract class obf {
    public void a(daf dafVar, daf dafVar2) {
        dafVar.b = dafVar2;
    }

    public void b(daf dafVar, Thread thread) {
        dafVar.a = thread;
    }

    public boolean c(dff dffVar, lme lmeVar, lme lmeVar2) {
        synchronized (dffVar) {
            if (dffVar.b == lmeVar) {
                dffVar.b = lmeVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(dff dffVar, Object obj, Object obj2) {
        synchronized (dffVar) {
            if (dffVar.a == obj) {
                dffVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(dff dffVar, daf dafVar, daf dafVar2) {
        synchronized (dffVar) {
            if (dffVar.c == dafVar) {
                dffVar.c = dafVar2;
                return true;
            }
            return false;
        }
    }
}
