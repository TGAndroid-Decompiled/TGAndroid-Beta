package defpackage;
public abstract class sff {
    public wmf a(cnf cnfVar) {
        wmf wmfVar;
        wmf wmfVar2 = wmf.d;
        synchronized (cnfVar) {
            wmfVar = cnfVar.b;
            if (wmfVar != wmfVar2) {
                cnfVar.b = wmfVar2;
            }
        }
        return wmfVar;
    }

    public anf b(cnf cnfVar) {
        anf anfVar;
        anf anfVar2 = anf.c;
        synchronized (cnfVar) {
            anfVar = cnfVar.c;
            if (anfVar != anfVar2) {
                cnfVar.c = anfVar2;
            }
        }
        return anfVar;
    }

    public void c(anf anfVar, anf anfVar2) {
        anfVar.b = anfVar2;
    }

    public void d(anf anfVar, Thread thread) {
        anfVar.a = thread;
    }

    public boolean e(cnf cnfVar, wmf wmfVar, wmf wmfVar2) {
        synchronized (cnfVar) {
            if (cnfVar.b == wmfVar) {
                cnfVar.b = wmfVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(cnf cnfVar, Object obj, Object obj2) {
        synchronized (cnfVar) {
            if (cnfVar.a == obj) {
                cnfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(cnf cnfVar, anf anfVar, anf anfVar2) {
        synchronized (cnfVar) {
            if (cnfVar.c == anfVar) {
                cnfVar.c = anfVar2;
                return true;
            }
            return false;
        }
    }
}
