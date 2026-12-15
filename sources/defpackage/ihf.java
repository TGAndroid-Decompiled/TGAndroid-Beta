package defpackage;
public abstract class ihf {
    public void a(sff sffVar, sff sffVar2) {
        sffVar.b = sffVar2;
    }

    public void b(sff sffVar, Thread thread) {
        sffVar.a = thread;
    }

    public boolean c(skf skfVar, ase aseVar, ase aseVar2) {
        synchronized (skfVar) {
            if (skfVar.b == aseVar) {
                skfVar.b = aseVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(skf skfVar, Object obj, Object obj2) {
        synchronized (skfVar) {
            if (skfVar.a == obj) {
                skfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(skf skfVar, sff sffVar, sff sffVar2) {
        synchronized (skfVar) {
            if (skfVar.c == sffVar) {
                skfVar.c = sffVar2;
                return true;
            }
            return false;
        }
    }
}
