package defpackage;
public abstract class sbf {
    public void a(haf hafVar, haf hafVar2) {
        hafVar.b = hafVar2;
    }

    public void b(haf hafVar, Thread thread) {
        hafVar.a = thread;
    }

    public boolean c(hff hffVar, pme pmeVar, pme pmeVar2) {
        synchronized (hffVar) {
            if (hffVar.b == pmeVar) {
                hffVar.b = pmeVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(hff hffVar, Object obj, Object obj2) {
        synchronized (hffVar) {
            if (hffVar.a == obj) {
                hffVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(hff hffVar, haf hafVar, haf hafVar2) {
        synchronized (hffVar) {
            if (hffVar.c == hafVar) {
                hffVar.c = hafVar2;
                return true;
            }
            return false;
        }
    }
}
