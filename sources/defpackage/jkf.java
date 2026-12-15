package defpackage;
public abstract class jkf {
    public frf a(lrf lrfVar) {
        frf frfVar;
        frf frfVar2 = frf.d;
        synchronized (lrfVar) {
            frfVar = lrfVar.b;
            if (frfVar != frfVar2) {
                lrfVar.b = frfVar2;
            }
        }
        return frfVar;
    }

    public jrf b(lrf lrfVar) {
        jrf jrfVar;
        jrf jrfVar2 = jrf.c;
        synchronized (lrfVar) {
            jrfVar = lrfVar.c;
            if (jrfVar != jrfVar2) {
                lrfVar.c = jrfVar2;
            }
        }
        return jrfVar;
    }

    public void c(jrf jrfVar, jrf jrfVar2) {
        jrfVar.b = jrfVar2;
    }

    public void d(jrf jrfVar, Thread thread) {
        jrfVar.a = thread;
    }

    public boolean e(lrf lrfVar, frf frfVar, frf frfVar2) {
        synchronized (lrfVar) {
            if (lrfVar.b == frfVar) {
                lrfVar.b = frfVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(lrf lrfVar, Object obj, Object obj2) {
        synchronized (lrfVar) {
            if (lrfVar.a == obj) {
                lrfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(lrf lrfVar, jrf jrfVar, jrf jrfVar2) {
        synchronized (lrfVar) {
            if (lrfVar.c == jrfVar) {
                lrfVar.c = jrfVar2;
                return true;
            }
            return false;
        }
    }
}
