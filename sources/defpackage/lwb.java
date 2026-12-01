package defpackage;
public final class lwb implements yw4 {
    public static final lwb a;
    private static final ida descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gl8 gl8Var = new gl8("com.google.firebase.sessions.Time", obj, 3);
        gl8Var.j("ms", false);
        gl8Var.j("us", true);
        gl8Var.j("seconds", true);
        descriptor = gl8Var;
    }

    @Override
    public final i06[] a() {
        el6 el6Var = el6.a;
        return new i06[]{el6Var, el6Var, el6Var};
    }

    @Override
    public final void b(m30 m30Var, Object obj) {
        nwb nwbVar = (nwb) obj;
        nwbVar.getClass();
        ida idaVar = descriptor;
        m30 a2 = m30Var.a(idaVar);
        long j = nwbVar.a;
        long j2 = nwbVar.c;
        long j3 = nwbVar.b;
        a2.f(idaVar, 0, j);
        if (a2.p(idaVar) || j3 != j * 1000) {
            a2.f(idaVar, 1, j3);
        }
        if (a2.p(idaVar) || j2 != j / 1000) {
            a2.f(idaVar, 2, j2);
        }
        a2.l(idaVar);
    }

    @Override
    public final Object c(mqf mqfVar) {
        ida idaVar = descriptor;
        mqf a2 = mqfVar.a(idaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(idaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            j3 = a2.h(idaVar, 2);
                            i |= 4;
                        } else {
                            throw new zz5(b);
                        }
                    } else {
                        j2 = a2.h(idaVar, 1);
                        i |= 2;
                    }
                } else {
                    j = a2.h(idaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(idaVar);
        return new nwb(i, j, j2, j3);
    }

    @Override
    public final ida d() {
        return descriptor;
    }
}
