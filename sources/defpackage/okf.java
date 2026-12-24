package defpackage;
public abstract class okf {
    public void a(ajf ajfVar, ajf ajfVar2) {
        ajfVar.b = ajfVar2;
    }

    public void b(ajf ajfVar, Thread thread) {
        ajfVar.a = thread;
    }

    public boolean c(aof aofVar, ive iveVar, ive iveVar2) {
        synchronized (aofVar) {
            if (aofVar.b == iveVar) {
                aofVar.b = iveVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(aof aofVar, Object obj, Object obj2) {
        synchronized (aofVar) {
            if (aofVar.a == obj) {
                aofVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(aof aofVar, ajf ajfVar, ajf ajfVar2) {
        synchronized (aofVar) {
            if (aofVar.c == ajfVar) {
                aofVar.c = ajfVar2;
                return true;
            }
            return false;
        }
    }
}
