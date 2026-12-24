package defpackage;
public abstract class pkf {
    public void a(bjf bjfVar, bjf bjfVar2) {
        bjfVar.b = bjfVar2;
    }

    public void b(bjf bjfVar, Thread thread) {
        bjfVar.a = thread;
    }

    public boolean c(bof bofVar, ive iveVar, ive iveVar2) {
        synchronized (bofVar) {
            if (bofVar.b == iveVar) {
                bofVar.b = iveVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(bof bofVar, Object obj, Object obj2) {
        synchronized (bofVar) {
            if (bofVar.a == obj) {
                bofVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(bof bofVar, bjf bjfVar, bjf bjfVar2) {
        synchronized (bofVar) {
            if (bofVar.c == bjfVar) {
                bofVar.c = bjfVar2;
                return true;
            }
            return false;
        }
    }
}
