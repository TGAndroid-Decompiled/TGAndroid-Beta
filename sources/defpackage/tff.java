package defpackage;
public abstract class tff {
    public xmf a(dnf dnfVar) {
        xmf xmfVar;
        xmf xmfVar2 = xmf.d;
        synchronized (dnfVar) {
            xmfVar = dnfVar.b;
            if (xmfVar != xmfVar2) {
                dnfVar.b = xmfVar2;
            }
        }
        return xmfVar;
    }

    public bnf b(dnf dnfVar) {
        bnf bnfVar;
        bnf bnfVar2 = bnf.c;
        synchronized (dnfVar) {
            bnfVar = dnfVar.c;
            if (bnfVar != bnfVar2) {
                dnfVar.c = bnfVar2;
            }
        }
        return bnfVar;
    }

    public void c(bnf bnfVar, bnf bnfVar2) {
        bnfVar.b = bnfVar2;
    }

    public void d(bnf bnfVar, Thread thread) {
        bnfVar.a = thread;
    }

    public boolean e(dnf dnfVar, xmf xmfVar, xmf xmfVar2) {
        synchronized (dnfVar) {
            if (dnfVar.b == xmfVar) {
                dnfVar.b = xmfVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(dnf dnfVar, Object obj, Object obj2) {
        synchronized (dnfVar) {
            if (dnfVar.a == obj) {
                dnfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(dnf dnfVar, bnf bnfVar, bnf bnfVar2) {
        synchronized (dnfVar) {
            if (dnfVar.c == bnfVar) {
                dnfVar.c = bnfVar2;
                return true;
            }
            return false;
        }
    }
}
