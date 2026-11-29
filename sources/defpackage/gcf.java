package defpackage;
public abstract class gcf {
    public ojf a(ujf ujfVar) {
        ojf ojfVar;
        ojf ojfVar2 = ojf.d;
        synchronized (ujfVar) {
            ojfVar = ujfVar.b;
            if (ojfVar != ojfVar2) {
                ujfVar.b = ojfVar2;
            }
        }
        return ojfVar;
    }

    public sjf b(ujf ujfVar) {
        sjf sjfVar;
        sjf sjfVar2 = sjf.c;
        synchronized (ujfVar) {
            sjfVar = ujfVar.c;
            if (sjfVar != sjfVar2) {
                ujfVar.c = sjfVar2;
            }
        }
        return sjfVar;
    }

    public void c(sjf sjfVar, sjf sjfVar2) {
        sjfVar.b = sjfVar2;
    }

    public void d(sjf sjfVar, Thread thread) {
        sjfVar.a = thread;
    }

    public boolean e(ujf ujfVar, ojf ojfVar, ojf ojfVar2) {
        synchronized (ujfVar) {
            if (ujfVar.b == ojfVar) {
                ujfVar.b = ojfVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(ujf ujfVar, Object obj, Object obj2) {
        synchronized (ujfVar) {
            if (ujfVar.a == obj) {
                ujfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(ujf ujfVar, sjf sjfVar, sjf sjfVar2) {
        synchronized (ujfVar) {
            if (ujfVar.c == sjfVar) {
                ujfVar.c = sjfVar2;
                return true;
            }
            return false;
        }
    }
}
