package defpackage;
public final class bbe extends ysf {
    @Override
    public final vae a(age ageVar) {
        vae vaeVar;
        vae vaeVar2 = vae.d;
        synchronized (ageVar) {
            vaeVar = ageVar.b;
            if (vaeVar != vaeVar2) {
                ageVar.b = vaeVar2;
            }
        }
        return vaeVar;
    }

    @Override
    public final dbe b(age ageVar) {
        dbe dbeVar;
        dbe dbeVar2 = dbe.c;
        synchronized (ageVar) {
            dbeVar = ageVar.c;
            if (dbeVar != dbeVar2) {
                ageVar.c = dbeVar2;
            }
        }
        return dbeVar;
    }

    @Override
    public final void c(dbe dbeVar, dbe dbeVar2) {
        dbeVar.b = dbeVar2;
    }

    @Override
    public final void d(dbe dbeVar, Thread thread) {
        dbeVar.a = thread;
    }

    @Override
    public final boolean e(age ageVar, vae vaeVar, vae vaeVar2) {
        synchronized (ageVar) {
            if (ageVar.b == vaeVar) {
                ageVar.b = vaeVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(jbe jbeVar, Object obj, Object obj2) {
        synchronized (jbeVar) {
            if (jbeVar.a == obj) {
                jbeVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(jbe jbeVar, dbe dbeVar, dbe dbeVar2) {
        synchronized (jbeVar) {
            if (jbeVar.c == dbeVar) {
                jbeVar.c = dbeVar2;
                return true;
            }
            return false;
        }
    }
}
