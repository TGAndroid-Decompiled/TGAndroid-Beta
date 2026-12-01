package defpackage;
public final class kea implements yw4 {
    public static final kea a;
    private static final ida descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gl8 gl8Var = new gl8("com.google.firebase.sessions.SessionDetails", obj, 4);
        gl8Var.j("sessionId", false);
        gl8Var.j("firstSessionId", false);
        gl8Var.j("sessionIndex", false);
        gl8Var.j("sessionStartTimestampUs", false);
        descriptor = gl8Var;
    }

    @Override
    public final i06[] a() {
        aib aibVar = aib.a;
        return new i06[]{aibVar, aibVar, ju5.a, el6.a};
    }

    @Override
    public final void b(m30 m30Var, Object obj) {
        mea meaVar = (mea) obj;
        meaVar.getClass();
        ida idaVar = descriptor;
        m30 a2 = m30Var.a(idaVar);
        String str = meaVar.a;
        str.getClass();
        a2.c(idaVar, 0);
        a2.k(str);
        String str2 = meaVar.b;
        str2.getClass();
        a2.c(idaVar, 1);
        a2.k(str2);
        int i = meaVar.c;
        a2.c(idaVar, 2);
        a2.d(i);
        a2.f(idaVar, 3, meaVar.d);
        a2.l(idaVar);
    }

    @Override
    public final Object c(mqf mqfVar) {
        ida idaVar = descriptor;
        mqf a2 = mqfVar.a(idaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(idaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b == 3) {
                                j = a2.h(idaVar, 3);
                                i |= 8;
                            } else {
                                throw new zz5(b);
                            }
                        } else {
                            i2 = a2.f(idaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(idaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(idaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(idaVar);
        return new mea(i, str, str2, i2, j);
    }

    @Override
    public final ida d() {
        return descriptor;
    }
}
