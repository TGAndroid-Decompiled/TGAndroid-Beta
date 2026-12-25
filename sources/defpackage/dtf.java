package defpackage;
public abstract class dtf {
    public void a(crf crfVar, crf crfVar2) {
        crfVar.b = crfVar2;
    }

    public void b(crf crfVar, Thread thread) {
        crfVar.a = thread;
    }

    public boolean c(dwf dwfVar, l3f l3fVar, l3f l3fVar2) {
        synchronized (dwfVar) {
            if (dwfVar.b == l3fVar) {
                dwfVar.b = l3fVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(dwf dwfVar, Object obj, Object obj2) {
        synchronized (dwfVar) {
            if (dwfVar.a == obj) {
                dwfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(dwf dwfVar, crf crfVar, crf crfVar2) {
        synchronized (dwfVar) {
            if (dwfVar.c == crfVar) {
                dwfVar.c = crfVar2;
                return true;
            }
            return false;
        }
    }
}
