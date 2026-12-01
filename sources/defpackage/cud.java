package defpackage;
public final class cud extends kbf {
    @Override
    public final wtd a(bzd bzdVar) {
        wtd wtdVar;
        wtd wtdVar2 = wtd.d;
        synchronized (bzdVar) {
            wtdVar = bzdVar.b;
            if (wtdVar != wtdVar2) {
                bzdVar.b = wtdVar2;
            }
        }
        return wtdVar;
    }

    @Override
    public final eud b(bzd bzdVar) {
        eud eudVar;
        eud eudVar2 = eud.c;
        synchronized (bzdVar) {
            eudVar = bzdVar.c;
            if (eudVar != eudVar2) {
                bzdVar.c = eudVar2;
            }
        }
        return eudVar;
    }

    @Override
    public final void c(eud eudVar, eud eudVar2) {
        eudVar.b = eudVar2;
    }

    @Override
    public final void d(eud eudVar, Thread thread) {
        eudVar.a = thread;
    }

    @Override
    public final boolean e(bzd bzdVar, wtd wtdVar, wtd wtdVar2) {
        synchronized (bzdVar) {
            if (bzdVar.b == wtdVar) {
                bzdVar.b = wtdVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(kud kudVar, Object obj, Object obj2) {
        synchronized (kudVar) {
            if (kudVar.a == obj) {
                kudVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(kud kudVar, eud eudVar, eud eudVar2) {
        synchronized (kudVar) {
            if (kudVar.c == eudVar) {
                kudVar.c = eudVar2;
                return true;
            }
            return false;
        }
    }
}
