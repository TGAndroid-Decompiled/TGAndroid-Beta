package defpackage;
public final class spg extends a8i {
    @Override
    public final mpg a(rug rugVar) {
        mpg mpgVar;
        mpg mpgVar2 = mpg.d;
        synchronized (rugVar) {
            mpgVar = rugVar.b;
            if (mpgVar != mpgVar2) {
                rugVar.b = mpgVar2;
            }
        }
        return mpgVar;
    }

    @Override
    public final upg b(rug rugVar) {
        upg upgVar;
        upg upgVar2 = upg.c;
        synchronized (rugVar) {
            upgVar = rugVar.c;
            if (upgVar != upgVar2) {
                rugVar.c = upgVar2;
            }
        }
        return upgVar;
    }

    @Override
    public final void c(upg upgVar, upg upgVar2) {
        upgVar.b = upgVar2;
    }

    @Override
    public final void d(upg upgVar, Thread thread) {
        upgVar.a = thread;
    }

    @Override
    public final boolean e(rug rugVar, mpg mpgVar, mpg mpgVar2) {
        synchronized (rugVar) {
            if (rugVar.b == mpgVar) {
                rugVar.b = mpgVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(aqg aqgVar, Object obj, Object obj2) {
        synchronized (aqgVar) {
            if (aqgVar.a == obj) {
                aqgVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(aqg aqgVar, upg upgVar, upg upgVar2) {
        synchronized (aqgVar) {
            if (aqgVar.c == upgVar) {
                aqgVar.c = upgVar2;
                return true;
            }
            return false;
        }
    }
}
