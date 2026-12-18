package defpackage;
public final class kl8 implements vvc {
    public final byte a;
    public final sl8 b;
    public final vl8 c;

    public kl8(sl8 sl8Var, vl8 vl8Var, byte b) {
        this.a = b;
        this.b = sl8Var;
        this.c = vl8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        vl8 vl8Var = this.c;
        sl8 sl8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                xl8 xl8Var = sl8Var.x;
                u40 u40Var = xl8Var.q2;
                jub jubVar = (jub) u40Var.c;
                if (jubVar == null) {
                    ((bub) xl8Var.u1).g(false);
                    xl8Var.setActive(true);
                    xl8Var.x3 = false;
                    xl8Var.M0 = new zw2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        xl8Var.W0(false);
                    }
                    cm.g3(runnable, 400L);
                    return;
                }
                jubVar.firstFrameRendered = false;
                u40Var.a = false;
                jubVar.setOnReadyListener(new jk8(runnable, currentTimeMillis, (byte) 1));
                ((bub) xl8Var.u1).g(false);
                ei9 ei9Var = xl8Var.d0;
                if (ei9Var != null) {
                    ei9Var.setAnimation(vl8Var.u);
                }
                if (xl8Var.v2 > 0 && l.longValue() > xl8Var.v2 - 1400) {
                    l = 0L;
                }
                xl8Var.I0(l.longValue(), true);
                xl8Var.x3 = false;
                cm.g3(runnable, 400L);
                if (bool.booleanValue()) {
                    xl8Var.W0(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                xl8 xl8Var2 = sl8Var.x;
                u40 u40Var2 = xl8Var2.q2;
                jub jubVar2 = (jub) u40Var2.c;
                if (jubVar2 == null) {
                    ((bub) xl8Var2.u1).g(false);
                    xl8Var2.setActive(true);
                    xl8Var2.x3 = false;
                    xl8Var2.M0 = new zw2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        xl8Var2.W0(false);
                    }
                    cm.g3(runnable2, 400L);
                    return;
                }
                jubVar2.firstFrameRendered = false;
                u40Var2.a = false;
                jubVar2.setOnReadyListener(new jk8(runnable2, currentTimeMillis2, (byte) 2));
                ((bub) xl8Var2.u1).g(false);
                ei9 ei9Var2 = xl8Var2.d0;
                if (ei9Var2 != null) {
                    ei9Var2.setAnimation(vl8Var.u);
                }
                if (xl8Var2.v2 > 0 && l3.longValue() > xl8Var2.v2 - 1400) {
                    l3 = 0L;
                }
                xl8Var2.I0(l3.longValue(), true);
                xl8Var2.x3 = false;
                cm.g3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    xl8Var2.W0(false);
                    return;
                }
                return;
        }
    }
}
