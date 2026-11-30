package defpackage;
public abstract class oaf {
    public void a(e9f e9fVar, e9f e9fVar2) {
        e9fVar.b = e9fVar2;
    }

    public void b(e9f e9fVar, Thread thread) {
        e9fVar.a = thread;
    }

    public boolean c(eef eefVar, mle mleVar, mle mleVar2) {
        synchronized (eefVar) {
            if (eefVar.b == mleVar) {
                eefVar.b = mleVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(eef eefVar, Object obj, Object obj2) {
        synchronized (eefVar) {
            if (eefVar.a == obj) {
                eefVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(eef eefVar, e9f e9fVar, e9f e9fVar2) {
        synchronized (eefVar) {
            if (eefVar.c == e9fVar) {
                eefVar.c = e9fVar2;
                return true;
            }
            return false;
        }
    }
}
