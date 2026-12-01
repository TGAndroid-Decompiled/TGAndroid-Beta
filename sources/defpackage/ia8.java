package defpackage;
public final class ia8 implements phc {
    public final byte a;
    public final ra8 b;
    public final va8 c;

    public ia8(ra8 ra8Var, va8 va8Var, byte b) {
        this.a = b;
        this.b = ra8Var;
        this.c = va8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        va8 va8Var = this.c;
        ra8 ra8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                xa8 xa8Var = ra8Var.x;
                m30 m30Var = xa8Var.C2;
                mhb mhbVar = (mhb) m30Var.c;
                if (mhbVar == null) {
                    ((ehb) xa8Var.G1).g(false);
                    xa8Var.setActive(true);
                    xa8Var.J3 = false;
                    xa8Var.Y0 = new gu2(runnable, (byte) 6);
                    if (bool.booleanValue()) {
                        xa8Var.c1(false);
                    }
                    gl.e3(runnable, 400L);
                    return;
                }
                mhbVar.firstFrameRendered = false;
                m30Var.a = false;
                mhbVar.setOnReadyListener(new i98(runnable, currentTimeMillis, (byte) 1));
                ((ehb) xa8Var.G1).g(false);
                u69 u69Var = xa8Var.p0;
                if (u69Var != null) {
                    u69Var.setAnimation(va8Var.u);
                }
                if (xa8Var.H2 > 0 && l.longValue() > xa8Var.H2 - 1400) {
                    l = 0L;
                }
                xa8Var.O0(l.longValue(), true);
                xa8Var.J3 = false;
                gl.e3(runnable, 400L);
                if (bool.booleanValue()) {
                    xa8Var.c1(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                xa8 xa8Var2 = ra8Var.x;
                m30 m30Var2 = xa8Var2.C2;
                mhb mhbVar2 = (mhb) m30Var2.c;
                if (mhbVar2 == null) {
                    ((ehb) xa8Var2.G1).g(false);
                    xa8Var2.setActive(true);
                    xa8Var2.J3 = false;
                    xa8Var2.Y0 = new gu2(runnable2, (byte) 7);
                    if (bool2.booleanValue()) {
                        xa8Var2.c1(false);
                    }
                    gl.e3(runnable2, 400L);
                    return;
                }
                mhbVar2.firstFrameRendered = false;
                m30Var2.a = false;
                mhbVar2.setOnReadyListener(new i98(runnable2, currentTimeMillis2, (byte) 2));
                ((ehb) xa8Var2.G1).g(false);
                u69 u69Var2 = xa8Var2.p0;
                if (u69Var2 != null) {
                    u69Var2.setAnimation(va8Var.u);
                }
                if (xa8Var2.H2 > 0 && l3.longValue() > xa8Var2.H2 - 1400) {
                    l3 = 0L;
                }
                xa8Var2.O0(l3.longValue(), true);
                xa8Var2.J3 = false;
                gl.e3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    xa8Var2.c1(false);
                    return;
                }
                return;
        }
    }
}
