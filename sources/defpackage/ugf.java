package defpackage;
public abstract class ugf {
    public void a(eff effVar, eff effVar2) {
        effVar.b = effVar2;
    }

    public void b(eff effVar, Thread thread) {
        effVar.a = thread;
    }

    public boolean c(ekf ekfVar, mre mreVar, mre mreVar2) {
        synchronized (ekfVar) {
            if (ekfVar.b == mreVar) {
                ekfVar.b = mreVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(ekf ekfVar, Object obj, Object obj2) {
        synchronized (ekfVar) {
            if (ekfVar.a == obj) {
                ekfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(ekf ekfVar, eff effVar, eff effVar2) {
        synchronized (ekfVar) {
            if (ekfVar.c == effVar) {
                ekfVar.c = effVar2;
                return true;
            }
            return false;
        }
    }
}
