package defpackage;
public abstract class cmi {
    public uoi a(api apiVar) {
        uoi uoiVar;
        uoi uoiVar2 = uoi.d;
        synchronized (apiVar) {
            uoiVar = apiVar.b;
            if (uoiVar != uoiVar2) {
                apiVar.b = uoiVar2;
            }
        }
        return uoiVar;
    }

    public yoi b(api apiVar) {
        yoi yoiVar;
        yoi yoiVar2 = yoi.c;
        synchronized (apiVar) {
            yoiVar = apiVar.c;
            if (yoiVar != yoiVar2) {
                apiVar.c = yoiVar2;
            }
        }
        return yoiVar;
    }

    public void c(yoi yoiVar, yoi yoiVar2) {
        yoiVar.b = yoiVar2;
    }

    public void d(yoi yoiVar, Thread thread) {
        yoiVar.a = thread;
    }

    public boolean e(api apiVar, uoi uoiVar, uoi uoiVar2) {
        synchronized (apiVar) {
            if (apiVar.b == uoiVar) {
                apiVar.b = uoiVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(api apiVar, Object obj, Object obj2) {
        synchronized (apiVar) {
            if (apiVar.a == obj) {
                apiVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(api apiVar, yoi yoiVar, yoi yoiVar2) {
        synchronized (apiVar) {
            if (apiVar.c == yoiVar) {
                apiVar.c = yoiVar2;
                return true;
            }
            return false;
        }
    }
}
