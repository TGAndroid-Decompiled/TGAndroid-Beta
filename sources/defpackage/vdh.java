package defpackage;
public abstract class vdh {
    public void a(rbh rbhVar, rbh rbhVar2) {
        rbhVar.b = rbhVar2;
    }

    public void b(rbh rbhVar, Thread thread) {
        rbhVar.a = thread;
    }

    public boolean c(sgh sghVar, aog aogVar, aog aogVar2) {
        synchronized (sghVar) {
            if (sghVar.b == aogVar) {
                sghVar.b = aogVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(sgh sghVar, Object obj, Object obj2) {
        synchronized (sghVar) {
            if (sghVar.a == obj) {
                sghVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(sgh sghVar, rbh rbhVar, rbh rbhVar2) {
        synchronized (sghVar) {
            if (sghVar.c == rbhVar) {
                sghVar.c = rbhVar2;
                return true;
            }
            return false;
        }
    }
}
