package defpackage;
public final class u9e extends srf {
    @Override
    public final o9e a(tee teeVar) {
        o9e o9eVar;
        o9e o9eVar2 = o9e.d;
        synchronized (teeVar) {
            o9eVar = teeVar.b;
            if (o9eVar != o9eVar2) {
                teeVar.b = o9eVar2;
            }
        }
        return o9eVar;
    }

    @Override
    public final w9e b(tee teeVar) {
        w9e w9eVar;
        w9e w9eVar2 = w9e.c;
        synchronized (teeVar) {
            w9eVar = teeVar.c;
            if (w9eVar != w9eVar2) {
                teeVar.c = w9eVar2;
            }
        }
        return w9eVar;
    }

    @Override
    public final void c(w9e w9eVar, w9e w9eVar2) {
        w9eVar.b = w9eVar2;
    }

    @Override
    public final void d(w9e w9eVar, Thread thread) {
        w9eVar.a = thread;
    }

    @Override
    public final boolean e(tee teeVar, o9e o9eVar, o9e o9eVar2) {
        synchronized (teeVar) {
            if (teeVar.b == o9eVar) {
                teeVar.b = o9eVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(cae caeVar, Object obj, Object obj2) {
        synchronized (caeVar) {
            if (caeVar.a == obj) {
                caeVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(cae caeVar, w9e w9eVar, w9e w9eVar2) {
        synchronized (caeVar) {
            if (caeVar.c == w9eVar) {
                caeVar.c = w9eVar2;
                return true;
            }
            return false;
        }
    }
}
