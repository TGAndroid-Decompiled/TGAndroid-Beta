package defpackage;
public final class sm8 implements nhe {
    public final byte a;
    public final an8 b;
    public final dn8 c;

    public sm8(an8 an8Var, dn8 dn8Var, byte b) {
        this.a = b;
        this.b = an8Var;
        this.c = dn8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        dn8 dn8Var = this.c;
        an8 an8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                fn8 fn8Var = an8Var.x;
                s50 s50Var = fn8Var.q2;
                dwb dwbVar = (dwb) s50Var.c;
                if (dwbVar == null) {
                    ((vvb) fn8Var.u1).g(false);
                    fn8Var.setActive(true);
                    fn8Var.x3 = false;
                    fn8Var.M0 = new tx2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        fn8Var.W0(false);
                    }
                    an.i3(runnable, 400L);
                    return;
                }
                dwbVar.firstFrameRendered = false;
                s50Var.a = false;
                dwbVar.setOnReadyListener(new rl8(runnable, currentTimeMillis, (byte) 1));
                ((vvb) fn8Var.u1).g(false);
                tj9 tj9Var = fn8Var.d0;
                if (tj9Var != null) {
                    tj9Var.setAnimation(dn8Var.u);
                }
                if (fn8Var.v2 > 0 && l.longValue() > fn8Var.v2 - 1400) {
                    l = 0L;
                }
                fn8Var.I0(l.longValue(), true);
                fn8Var.x3 = false;
                an.i3(runnable, 400L);
                if (bool.booleanValue()) {
                    fn8Var.W0(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                fn8 fn8Var2 = an8Var.x;
                s50 s50Var2 = fn8Var2.q2;
                dwb dwbVar2 = (dwb) s50Var2.c;
                if (dwbVar2 == null) {
                    ((vvb) fn8Var2.u1).g(false);
                    fn8Var2.setActive(true);
                    fn8Var2.x3 = false;
                    fn8Var2.M0 = new tx2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        fn8Var2.W0(false);
                    }
                    an.i3(runnable2, 400L);
                    return;
                }
                dwbVar2.firstFrameRendered = false;
                s50Var2.a = false;
                dwbVar2.setOnReadyListener(new rl8(runnable2, currentTimeMillis2, (byte) 2));
                ((vvb) fn8Var2.u1).g(false);
                tj9 tj9Var2 = fn8Var2.d0;
                if (tj9Var2 != null) {
                    tj9Var2.setAnimation(dn8Var.u);
                }
                if (fn8Var2.v2 > 0 && l3.longValue() > fn8Var2.v2 - 1400) {
                    l3 = 0L;
                }
                fn8Var2.I0(l3.longValue(), true);
                fn8Var2.x3 = false;
                an.i3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    fn8Var2.W0(false);
                    return;
                }
                return;
        }
    }
}
