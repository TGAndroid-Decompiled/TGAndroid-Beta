package defpackage;
public abstract class odf {
    public ukf a(alf alfVar) {
        ukf ukfVar;
        ukf ukfVar2 = ukf.d;
        synchronized (alfVar) {
            ukfVar = alfVar.b;
            if (ukfVar != ukfVar2) {
                alfVar.b = ukfVar2;
            }
        }
        return ukfVar;
    }

    public ykf b(alf alfVar) {
        ykf ykfVar;
        ykf ykfVar2 = ykf.c;
        synchronized (alfVar) {
            ykfVar = alfVar.c;
            if (ykfVar != ykfVar2) {
                alfVar.c = ykfVar2;
            }
        }
        return ykfVar;
    }

    public void c(ykf ykfVar, ykf ykfVar2) {
        ykfVar.b = ykfVar2;
    }

    public void d(ykf ykfVar, Thread thread) {
        ykfVar.a = thread;
    }

    public boolean e(alf alfVar, ukf ukfVar, ukf ukfVar2) {
        synchronized (alfVar) {
            if (alfVar.b == ukfVar) {
                alfVar.b = ukfVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(alf alfVar, Object obj, Object obj2) {
        synchronized (alfVar) {
            if (alfVar.a == obj) {
                alfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(alf alfVar, ykf ykfVar, ykf ykfVar2) {
        synchronized (alfVar) {
            if (alfVar.c == ykfVar) {
                alfVar.c = ykfVar2;
                return true;
            }
            return false;
        }
    }
}
