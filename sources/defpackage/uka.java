package defpackage;
public final class uka implements hz4 {
    public static final uka a;
    private static final nja descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        hr8 hr8Var = new hr8("com.google.firebase.sessions.SessionDetails", obj, 4);
        hr8Var.j("sessionId", false);
        hr8Var.j("firstSessionId", false);
        hr8Var.j("sessionIndex", false);
        hr8Var.j("sessionStartTimestampUs", false);
        descriptor = hr8Var;
    }

    @Override
    public final h46[] a() {
        gpb gpbVar = gpb.a;
        return new h46[]{gpbVar, gpbVar, gy5.a, jp6.a};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        wka wkaVar = (wka) obj;
        wkaVar.getClass();
        nja njaVar = descriptor;
        k40 a2 = k40Var.a(njaVar);
        String str = wkaVar.a;
        str.getClass();
        a2.c(njaVar, 0);
        a2.k(str);
        String str2 = wkaVar.b;
        str2.getClass();
        a2.c(njaVar, 1);
        a2.k(str2);
        int i = wkaVar.c;
        a2.c(njaVar, 2);
        a2.d(i);
        a2.f(njaVar, 3, wkaVar.d);
        a2.l(njaVar);
    }

    @Override
    public final Object c(kzf kzfVar) {
        nja njaVar = descriptor;
        kzf b = kzfVar.b(njaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int c = b.c(njaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c == 3) {
                                j = b.h(njaVar, 3);
                                i |= 8;
                            } else {
                                throw new y36(c);
                            }
                        } else {
                            i2 = b.f(njaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = b.n(njaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = b.n(njaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(njaVar);
        return new wka(i, str, str2, i2, j);
    }

    @Override
    public final nja d() {
        return descriptor;
    }
}
