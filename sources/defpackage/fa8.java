package defpackage;
public final class fa8 implements mhc {
    public final byte a;
    public final oa8 b;
    public final sa8 c;

    public fa8(oa8 oa8Var, sa8 sa8Var, byte b) {
        this.a = b;
        this.b = oa8Var;
        this.c = sa8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        sa8 sa8Var = this.c;
        oa8 oa8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                ua8 ua8Var = oa8Var.x;
                m30 m30Var = ua8Var.C2;
                jhb jhbVar = (jhb) m30Var.c;
                if (jhbVar == null) {
                    ((bhb) ua8Var.G1).g(false);
                    ua8Var.setActive(true);
                    ua8Var.J3 = false;
                    ua8Var.Y0 = new gu2(runnable, (byte) 6);
                    if (bool.booleanValue()) {
                        ua8Var.c1(false);
                    }
                    gl.e3(runnable, 400L);
                    return;
                }
                jhbVar.firstFrameRendered = false;
                m30Var.a = false;
                jhbVar.setOnReadyListener(new f98(runnable, currentTimeMillis, (byte) 1));
                ((bhb) ua8Var.G1).g(false);
                r69 r69Var = ua8Var.p0;
                if (r69Var != null) {
                    r69Var.setAnimation(sa8Var.u);
                }
                if (ua8Var.H2 > 0 && l.longValue() > ua8Var.H2 - 1400) {
                    l = 0L;
                }
                ua8Var.O0(l.longValue(), true);
                ua8Var.J3 = false;
                gl.e3(runnable, 400L);
                if (bool.booleanValue()) {
                    ua8Var.c1(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                ua8 ua8Var2 = oa8Var.x;
                m30 m30Var2 = ua8Var2.C2;
                jhb jhbVar2 = (jhb) m30Var2.c;
                if (jhbVar2 == null) {
                    ((bhb) ua8Var2.G1).g(false);
                    ua8Var2.setActive(true);
                    ua8Var2.J3 = false;
                    ua8Var2.Y0 = new gu2(runnable2, (byte) 7);
                    if (bool2.booleanValue()) {
                        ua8Var2.c1(false);
                    }
                    gl.e3(runnable2, 400L);
                    return;
                }
                jhbVar2.firstFrameRendered = false;
                m30Var2.a = false;
                jhbVar2.setOnReadyListener(new f98(runnable2, currentTimeMillis2, (byte) 2));
                ((bhb) ua8Var2.G1).g(false);
                r69 r69Var2 = ua8Var2.p0;
                if (r69Var2 != null) {
                    r69Var2.setAnimation(sa8Var.u);
                }
                if (ua8Var2.H2 > 0 && l3.longValue() > ua8Var2.H2 - 1400) {
                    l3 = 0L;
                }
                ua8Var2.O0(l3.longValue(), true);
                ua8Var2.J3 = false;
                gl.e3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    ua8Var2.c1(false);
                    return;
                }
                return;
        }
    }
}
