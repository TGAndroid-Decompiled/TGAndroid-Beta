package defpackage;
public abstract class luf {
    public void a(lsf lsfVar, lsf lsfVar2) {
        lsfVar.b = lsfVar2;
    }

    public void b(lsf lsfVar, Thread thread) {
        lsfVar.a = thread;
    }

    public boolean c(mxf mxfVar, u4f u4fVar, u4f u4fVar2) {
        synchronized (mxfVar) {
            if (mxfVar.b == u4fVar) {
                mxfVar.b = u4fVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(mxf mxfVar, Object obj, Object obj2) {
        synchronized (mxfVar) {
            if (mxfVar.a == obj) {
                mxfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(mxf mxfVar, lsf lsfVar, lsf lsfVar2) {
        synchronized (mxfVar) {
            if (mxfVar.c == lsfVar) {
                mxfVar.c = lsfVar2;
                return true;
            }
            return false;
        }
    }
}
