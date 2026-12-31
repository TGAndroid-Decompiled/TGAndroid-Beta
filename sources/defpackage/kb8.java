package defpackage;
public final class kb8 implements vjf {
    public final byte a;
    public final sb8 b;
    public final vb8 c;

    public kb8(sb8 sb8Var, vb8 vb8Var, byte b) {
        this.a = b;
        this.b = sb8Var;
        this.c = vb8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        vb8 vb8Var = this.c;
        sb8 sb8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                xb8 xb8Var = sb8Var.x;
                y40 y40Var = xb8Var.q2;
                dfb dfbVar = (dfb) y40Var.c;
                if (dfbVar == null) {
                    ((web) xb8Var.u1).g(false);
                    xb8Var.setActive(true);
                    xb8Var.x3 = false;
                    xb8Var.M0 = new mt2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        xb8Var.W0(false);
                    }
                    pm.i3(runnable, 400L);
                    return;
                }
                dfbVar.firstFrameRendered = false;
                y40Var.a = false;
                dfbVar.setOnReadyListener(new pa8(runnable, currentTimeMillis, (byte) 1));
                ((web) xb8Var.u1).g(false);
                d79 d79Var = xb8Var.d0;
                if (d79Var != null) {
                    d79Var.setAnimation(vb8Var.u);
                }
                if (xb8Var.v2 > 0 && l.longValue() > xb8Var.v2 - 1400) {
                    l = 0L;
                }
                xb8Var.I0(l.longValue(), true);
                xb8Var.x3 = false;
                pm.i3(runnable, 400L);
                if (bool.booleanValue()) {
                    xb8Var.W0(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                xb8 xb8Var2 = sb8Var.x;
                y40 y40Var2 = xb8Var2.q2;
                dfb dfbVar2 = (dfb) y40Var2.c;
                if (dfbVar2 == null) {
                    ((web) xb8Var2.u1).g(false);
                    xb8Var2.setActive(true);
                    xb8Var2.x3 = false;
                    xb8Var2.M0 = new mt2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        xb8Var2.W0(false);
                    }
                    pm.i3(runnable2, 400L);
                    return;
                }
                dfbVar2.firstFrameRendered = false;
                y40Var2.a = false;
                dfbVar2.setOnReadyListener(new pa8(runnable2, currentTimeMillis2, (byte) 2));
                ((web) xb8Var2.u1).g(false);
                d79 d79Var2 = xb8Var2.d0;
                if (d79Var2 != null) {
                    d79Var2.setAnimation(vb8Var.u);
                }
                if (xb8Var2.v2 > 0 && l3.longValue() > xb8Var2.v2 - 1400) {
                    l3 = 0L;
                }
                xb8Var2.I0(l3.longValue(), true);
                xb8Var2.x3 = false;
                pm.i3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    xb8Var2.W0(false);
                    return;
                }
                return;
        }
    }
}
