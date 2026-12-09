package defpackage;
public abstract class nif {
    public kpf a(qpf qpfVar) {
        kpf kpfVar;
        kpf kpfVar2 = kpf.d;
        synchronized (qpfVar) {
            kpfVar = qpfVar.b;
            if (kpfVar != kpfVar2) {
                qpfVar.b = kpfVar2;
            }
        }
        return kpfVar;
    }

    public opf b(qpf qpfVar) {
        opf opfVar;
        opf opfVar2 = opf.c;
        synchronized (qpfVar) {
            opfVar = qpfVar.c;
            if (opfVar != opfVar2) {
                qpfVar.c = opfVar2;
            }
        }
        return opfVar;
    }

    public void c(opf opfVar, opf opfVar2) {
        opfVar.b = opfVar2;
    }

    public void d(opf opfVar, Thread thread) {
        opfVar.a = thread;
    }

    public boolean e(qpf qpfVar, kpf kpfVar, kpf kpfVar2) {
        synchronized (qpfVar) {
            if (qpfVar.b == kpfVar) {
                qpfVar.b = kpfVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(qpf qpfVar, Object obj, Object obj2) {
        synchronized (qpfVar) {
            if (qpfVar.a == obj) {
                qpfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(qpf qpfVar, opf opfVar, opf opfVar2) {
        synchronized (qpfVar) {
            if (qpfVar.c == opfVar) {
                qpfVar.c = opfVar2;
                return true;
            }
            return false;
        }
    }
}
