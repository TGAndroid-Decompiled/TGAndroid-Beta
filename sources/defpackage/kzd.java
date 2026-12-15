package defpackage;
public final class kzd extends ygf {
    @Override
    public final ezd a(k4e k4eVar) {
        ezd ezdVar;
        ezd ezdVar2 = ezd.d;
        synchronized (k4eVar) {
            ezdVar = k4eVar.b;
            if (ezdVar != ezdVar2) {
                k4eVar.b = ezdVar2;
            }
        }
        return ezdVar;
    }

    @Override
    public final mzd b(k4e k4eVar) {
        mzd mzdVar;
        mzd mzdVar2 = mzd.c;
        synchronized (k4eVar) {
            mzdVar = k4eVar.c;
            if (mzdVar != mzdVar2) {
                k4eVar.c = mzdVar2;
            }
        }
        return mzdVar;
    }

    @Override
    public final void c(mzd mzdVar, mzd mzdVar2) {
        mzdVar.b = mzdVar2;
    }

    @Override
    public final void d(mzd mzdVar, Thread thread) {
        mzdVar.a = thread;
    }

    @Override
    public final boolean e(k4e k4eVar, ezd ezdVar, ezd ezdVar2) {
        synchronized (k4eVar) {
            if (k4eVar.b == ezdVar) {
                k4eVar.b = ezdVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(szd szdVar, Object obj, Object obj2) {
        synchronized (szdVar) {
            if (szdVar.a == obj) {
                szdVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(szd szdVar, mzd mzdVar, mzd mzdVar2) {
        synchronized (szdVar) {
            if (szdVar.c == mzdVar) {
                szdVar.c = mzdVar2;
                return true;
            }
            return false;
        }
    }
}
