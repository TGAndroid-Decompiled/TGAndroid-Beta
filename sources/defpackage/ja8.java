package defpackage;
public final class ja8 implements shc {
    public final byte a;
    public final sa8 b;
    public final wa8 c;

    public ja8(sa8 sa8Var, wa8 wa8Var, byte b) {
        this.a = b;
        this.b = sa8Var;
        this.c = wa8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        wa8 wa8Var = this.c;
        sa8 sa8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                ya8 ya8Var = sa8Var.x;
                m30 m30Var = ya8Var.C2;
                nhb nhbVar = (nhb) m30Var.c;
                if (nhbVar == null) {
                    ((fhb) ya8Var.G1).g(false);
                    ya8Var.setActive(true);
                    ya8Var.J3 = false;
                    ya8Var.Y0 = new gu2(runnable, (byte) 6);
                    if (bool.booleanValue()) {
                        ya8Var.c1(false);
                    }
                    gl.e3(runnable, 400L);
                    return;
                }
                nhbVar.firstFrameRendered = false;
                m30Var.a = false;
                nhbVar.setOnReadyListener(new j98(runnable, currentTimeMillis, (byte) 1));
                ((fhb) ya8Var.G1).g(false);
                w69 w69Var = ya8Var.p0;
                if (w69Var != null) {
                    w69Var.setAnimation(wa8Var.u);
                }
                if (ya8Var.H2 > 0 && l.longValue() > ya8Var.H2 - 1400) {
                    l = 0L;
                }
                ya8Var.O0(l.longValue(), true);
                ya8Var.J3 = false;
                gl.e3(runnable, 400L);
                if (bool.booleanValue()) {
                    ya8Var.c1(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                ya8 ya8Var2 = sa8Var.x;
                m30 m30Var2 = ya8Var2.C2;
                nhb nhbVar2 = (nhb) m30Var2.c;
                if (nhbVar2 == null) {
                    ((fhb) ya8Var2.G1).g(false);
                    ya8Var2.setActive(true);
                    ya8Var2.J3 = false;
                    ya8Var2.Y0 = new gu2(runnable2, (byte) 7);
                    if (bool2.booleanValue()) {
                        ya8Var2.c1(false);
                    }
                    gl.e3(runnable2, 400L);
                    return;
                }
                nhbVar2.firstFrameRendered = false;
                m30Var2.a = false;
                nhbVar2.setOnReadyListener(new j98(runnable2, currentTimeMillis2, (byte) 2));
                ((fhb) ya8Var2.G1).g(false);
                w69 w69Var2 = ya8Var2.p0;
                if (w69Var2 != null) {
                    w69Var2.setAnimation(wa8Var.u);
                }
                if (ya8Var2.H2 > 0 && l3.longValue() > ya8Var2.H2 - 1400) {
                    l3 = 0L;
                }
                ya8Var2.O0(l3.longValue(), true);
                ya8Var2.J3 = false;
                gl.e3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    ya8Var2.c1(false);
                    return;
                }
                return;
        }
    }
}
