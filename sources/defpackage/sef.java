package defpackage;
public abstract class sef {
    public wlf a(cmf cmfVar) {
        wlf wlfVar;
        wlf wlfVar2 = wlf.d;
        synchronized (cmfVar) {
            wlfVar = cmfVar.b;
            if (wlfVar != wlfVar2) {
                cmfVar.b = wlfVar2;
            }
        }
        return wlfVar;
    }

    public amf b(cmf cmfVar) {
        amf amfVar;
        amf amfVar2 = amf.c;
        synchronized (cmfVar) {
            amfVar = cmfVar.c;
            if (amfVar != amfVar2) {
                cmfVar.c = amfVar2;
            }
        }
        return amfVar;
    }

    public void c(amf amfVar, amf amfVar2) {
        amfVar.b = amfVar2;
    }

    public void d(amf amfVar, Thread thread) {
        amfVar.a = thread;
    }

    public boolean e(cmf cmfVar, wlf wlfVar, wlf wlfVar2) {
        synchronized (cmfVar) {
            if (cmfVar.b == wlfVar) {
                cmfVar.b = wlfVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(cmf cmfVar, Object obj, Object obj2) {
        synchronized (cmfVar) {
            if (cmfVar.a == obj) {
                cmfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(cmf cmfVar, amf amfVar, amf amfVar2) {
        synchronized (cmfVar) {
            if (cmfVar.c == amfVar) {
                cmfVar.c = amfVar2;
                return true;
            }
            return false;
        }
    }
}
