package defpackage;
public abstract class ubf {
    public cjf a(ijf ijfVar) {
        cjf cjfVar;
        cjf cjfVar2 = cjf.d;
        synchronized (ijfVar) {
            cjfVar = ijfVar.b;
            if (cjfVar != cjfVar2) {
                ijfVar.b = cjfVar2;
            }
        }
        return cjfVar;
    }

    public gjf b(ijf ijfVar) {
        gjf gjfVar;
        gjf gjfVar2 = gjf.c;
        synchronized (ijfVar) {
            gjfVar = ijfVar.c;
            if (gjfVar != gjfVar2) {
                ijfVar.c = gjfVar2;
            }
        }
        return gjfVar;
    }

    public void c(gjf gjfVar, gjf gjfVar2) {
        gjfVar.b = gjfVar2;
    }

    public void d(gjf gjfVar, Thread thread) {
        gjfVar.a = thread;
    }

    public boolean e(ijf ijfVar, cjf cjfVar, cjf cjfVar2) {
        synchronized (ijfVar) {
            if (ijfVar.b == cjfVar) {
                ijfVar.b = cjfVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(ijf ijfVar, Object obj, Object obj2) {
        synchronized (ijfVar) {
            if (ijfVar.a == obj) {
                ijfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(ijf ijfVar, gjf gjfVar, gjf gjfVar2) {
        synchronized (ijfVar) {
            if (ijfVar.c == gjfVar) {
                ijfVar.c = gjfVar2;
                return true;
            }
            return false;
        }
    }
}
