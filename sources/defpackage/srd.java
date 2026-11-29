package defpackage;
public final class srd extends y8f {
    @Override
    public final mrd a(twd twdVar) {
        mrd mrdVar;
        mrd mrdVar2 = mrd.d;
        synchronized (twdVar) {
            mrdVar = twdVar.b;
            if (mrdVar != mrdVar2) {
                twdVar.b = mrdVar2;
            }
        }
        return mrdVar;
    }

    @Override
    public final urd b(twd twdVar) {
        urd urdVar;
        urd urdVar2 = urd.c;
        synchronized (twdVar) {
            urdVar = twdVar.c;
            if (urdVar != urdVar2) {
                twdVar.c = urdVar2;
            }
        }
        return urdVar;
    }

    @Override
    public final void c(urd urdVar, urd urdVar2) {
        urdVar.b = urdVar2;
    }

    @Override
    public final void d(urd urdVar, Thread thread) {
        urdVar.a = thread;
    }

    @Override
    public final boolean e(twd twdVar, mrd mrdVar, mrd mrdVar2) {
        synchronized (twdVar) {
            if (twdVar.b == mrdVar) {
                twdVar.b = mrdVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(asd asdVar, Object obj, Object obj2) {
        synchronized (asdVar) {
            if (asdVar.a == obj) {
                asdVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(asd asdVar, urd urdVar, urd urdVar2) {
        synchronized (asdVar) {
            if (asdVar.c == urdVar) {
                asdVar.c = urdVar2;
                return true;
            }
            return false;
        }
    }
}
