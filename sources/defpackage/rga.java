package defpackage;

import java.util.Map;
public final class rga implements iy4 {
    public static final rga a;
    private static final tfa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        on8 on8Var = new on8("com.google.firebase.sessions.SessionData", obj, 3);
        on8Var.j("sessionDetails", false);
        on8Var.j("backgroundTime", true);
        on8Var.j("processDataMap", true);
        descriptor = on8Var;
    }

    @Override
    public final s16[] a() {
        return new s16[]{vga.a, f3e.a(gzb.a), f3e.a((s16) tga.d[2].getValue())};
    }

    @Override
    public final void b(f40 f40Var, Object obj) {
        tga tgaVar = (tga) obj;
        tgaVar.getClass();
        tfa tfaVar = descriptor;
        f40 a2 = f40Var.a(tfaVar);
        t66[] t66VarArr = tga.d;
        vga vgaVar = vga.a;
        xga xgaVar = tgaVar.a;
        Map map = tgaVar.c;
        izb izbVar = tgaVar.b;
        a2.i(tfaVar, 0, vgaVar, xgaVar);
        if (a2.p(tfaVar) || izbVar != null) {
            a2.h(tfaVar, 1, gzb.a, izbVar);
        }
        if (a2.p(tfaVar) || map != null) {
            a2.h(tfaVar, 2, (s16) t66VarArr[2].getValue(), map);
        }
        a2.l(tfaVar);
    }

    @Override
    public final Object c(ktf ktfVar) {
        tfa tfaVar = descriptor;
        ktf b = ktfVar.b(tfaVar);
        t66[] t66VarArr = tga.d;
        xga xgaVar = null;
        boolean z = true;
        int i = 0;
        izb izbVar = null;
        Map map = null;
        while (z) {
            int c = b.c(tfaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2) {
                            map = (Map) b.j(tfaVar, 2, (s16) t66VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new j16(c);
                        }
                    } else {
                        izbVar = (izb) b.j(tfaVar, 1, gzb.a, izbVar);
                        i |= 2;
                    }
                } else {
                    xgaVar = (xga) b.k(tfaVar, 0, vga.a, xgaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(tfaVar);
        return new tga(i, xgaVar, izbVar, map);
    }

    @Override
    public final tfa d() {
        return descriptor;
    }
}
