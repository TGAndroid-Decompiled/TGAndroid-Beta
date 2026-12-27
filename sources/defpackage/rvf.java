package defpackage;
public final class rvf extends qdh {
    @Override
    public final lvf a(p0g p0gVar) {
        lvf lvfVar;
        lvf lvfVar2 = lvf.d;
        synchronized (p0gVar) {
            lvfVar = p0gVar.b;
            if (lvfVar != lvfVar2) {
                p0gVar.b = lvfVar2;
            }
        }
        return lvfVar;
    }

    @Override
    public final tvf b(p0g p0gVar) {
        tvf tvfVar;
        tvf tvfVar2 = tvf.c;
        synchronized (p0gVar) {
            tvfVar = p0gVar.c;
            if (tvfVar != tvfVar2) {
                p0gVar.c = tvfVar2;
            }
        }
        return tvfVar;
    }

    @Override
    public final void c(tvf tvfVar, tvf tvfVar2) {
        tvfVar.b = tvfVar2;
    }

    @Override
    public final void d(tvf tvfVar, Thread thread) {
        tvfVar.a = thread;
    }

    @Override
    public final boolean e(p0g p0gVar, lvf lvfVar, lvf lvfVar2) {
        synchronized (p0gVar) {
            if (p0gVar.b == lvfVar) {
                p0gVar.b = lvfVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(zvf zvfVar, Object obj, Object obj2) {
        synchronized (zvfVar) {
            if (zvfVar.a == obj) {
                zvfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(zvf zvfVar, tvf tvfVar, tvf tvfVar2) {
        synchronized (zvfVar) {
            if (zvfVar.c == tvfVar) {
                zvfVar.c = tvfVar2;
                return true;
            }
            return false;
        }
    }
}
