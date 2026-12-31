package defpackage;
public abstract class cji {
    public void a(gdi gdiVar, gdi gdiVar2) {
        gdiVar.b = gdiVar2;
    }

    public void b(gdi gdiVar, Thread thread) {
        gdiVar.a = thread;
    }

    public boolean c(gii giiVar, pph pphVar, pph pphVar2) {
        synchronized (giiVar) {
            if (giiVar.b == pphVar) {
                giiVar.b = pphVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(gii giiVar, Object obj, Object obj2) {
        synchronized (giiVar) {
            if (giiVar.a == obj) {
                giiVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(gii giiVar, gdi gdiVar, gdi gdiVar2) {
        synchronized (giiVar) {
            if (giiVar.c == gdiVar) {
                giiVar.c = gdiVar2;
                return true;
            }
            return false;
        }
    }
}
