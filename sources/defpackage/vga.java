package defpackage;
public final class vga implements iy4 {
    public static final vga a;
    private static final tfa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        on8 on8Var = new on8("com.google.firebase.sessions.SessionDetails", obj, 4);
        on8Var.j("sessionId", false);
        on8Var.j("firstSessionId", false);
        on8Var.j("sessionIndex", false);
        on8Var.j("sessionStartTimestampUs", false);
        descriptor = on8Var;
    }

    @Override
    public final s16[] a() {
        skb skbVar = skb.a;
        return new s16[]{skbVar, skbVar, sv5.a, pm6.a};
    }

    @Override
    public final void b(f40 f40Var, Object obj) {
        xga xgaVar = (xga) obj;
        xgaVar.getClass();
        tfa tfaVar = descriptor;
        f40 a2 = f40Var.a(tfaVar);
        String str = xgaVar.a;
        str.getClass();
        a2.c(tfaVar, 0);
        a2.k(str);
        String str2 = xgaVar.b;
        str2.getClass();
        a2.c(tfaVar, 1);
        a2.k(str2);
        int i = xgaVar.c;
        a2.c(tfaVar, 2);
        a2.d(i);
        a2.f(tfaVar, 3, xgaVar.d);
        a2.l(tfaVar);
    }

    @Override
    public final Object c(ktf ktfVar) {
        tfa tfaVar = descriptor;
        ktf b = ktfVar.b(tfaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int c = b.c(tfaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c == 3) {
                                j = b.g(tfaVar, 3);
                                i |= 8;
                            } else {
                                throw new j16(c);
                            }
                        } else {
                            i2 = b.e(tfaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = b.n(tfaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = b.n(tfaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(tfaVar);
        return new xga(i, str, str2, i2, j);
    }

    @Override
    public final tfa d() {
        return descriptor;
    }
}
