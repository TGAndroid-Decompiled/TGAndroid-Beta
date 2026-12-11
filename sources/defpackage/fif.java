package defpackage;
public abstract class fif {
    public cpf a(ipf ipfVar) {
        cpf cpfVar;
        cpf cpfVar2 = cpf.d;
        synchronized (ipfVar) {
            cpfVar = ipfVar.b;
            if (cpfVar != cpfVar2) {
                ipfVar.b = cpfVar2;
            }
        }
        return cpfVar;
    }

    public gpf b(ipf ipfVar) {
        gpf gpfVar;
        gpf gpfVar2 = gpf.c;
        synchronized (ipfVar) {
            gpfVar = ipfVar.c;
            if (gpfVar != gpfVar2) {
                ipfVar.c = gpfVar2;
            }
        }
        return gpfVar;
    }

    public void c(gpf gpfVar, gpf gpfVar2) {
        gpfVar.b = gpfVar2;
    }

    public void d(gpf gpfVar, Thread thread) {
        gpfVar.a = thread;
    }

    public boolean e(ipf ipfVar, cpf cpfVar, cpf cpfVar2) {
        synchronized (ipfVar) {
            if (ipfVar.b == cpfVar) {
                ipfVar.b = cpfVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(ipf ipfVar, Object obj, Object obj2) {
        synchronized (ipfVar) {
            if (ipfVar.a == obj) {
                ipfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(ipf ipfVar, gpf gpfVar, gpf gpfVar2) {
        synchronized (ipfVar) {
            if (ipfVar.c == gpfVar) {
                ipfVar.c = gpfVar2;
                return true;
            }
            return false;
        }
    }
}
