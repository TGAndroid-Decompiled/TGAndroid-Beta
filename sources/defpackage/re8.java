package defpackage;
public final class re8 implements umc {
    public final byte a;
    public final ze8 b;
    public final cf8 c;

    public re8(ze8 ze8Var, cf8 cf8Var, byte b) {
        this.a = b;
        this.b = ze8Var;
        this.c = cf8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        cf8 cf8Var = this.c;
        ze8 ze8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                ef8 ef8Var = ze8Var.x;
                k40 k40Var = ef8Var.n2;
                mmb mmbVar = (mmb) k40Var.c;
                if (mmbVar == null) {
                    ((emb) ef8Var.r1).g(false);
                    ef8Var.setActive(true);
                    ef8Var.u3 = false;
                    ef8Var.J0 = new uv2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        ef8Var.W0(false);
                    }
                    bm.g3(runnable, 400L);
                    return;
                }
                mmbVar.firstFrameRendered = false;
                k40Var.a = false;
                mmbVar.setOnReadyListener(new qd8(runnable, currentTimeMillis, (byte) 1));
                ((emb) ef8Var.r1).g(false);
                gb9 gb9Var = ef8Var.a0;
                if (gb9Var != null) {
                    gb9Var.setAnimation(cf8Var.u);
                }
                if (ef8Var.s2 > 0 && l.longValue() > ef8Var.s2 - 1400) {
                    l = 0L;
                }
                ef8Var.I0(l.longValue(), true);
                ef8Var.u3 = false;
                bm.g3(runnable, 400L);
                if (bool.booleanValue()) {
                    ef8Var.W0(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                ef8 ef8Var2 = ze8Var.x;
                k40 k40Var2 = ef8Var2.n2;
                mmb mmbVar2 = (mmb) k40Var2.c;
                if (mmbVar2 == null) {
                    ((emb) ef8Var2.r1).g(false);
                    ef8Var2.setActive(true);
                    ef8Var2.u3 = false;
                    ef8Var2.J0 = new uv2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        ef8Var2.W0(false);
                    }
                    bm.g3(runnable2, 400L);
                    return;
                }
                mmbVar2.firstFrameRendered = false;
                k40Var2.a = false;
                mmbVar2.setOnReadyListener(new qd8(runnable2, currentTimeMillis2, (byte) 2));
                ((emb) ef8Var2.r1).g(false);
                gb9 gb9Var2 = ef8Var2.a0;
                if (gb9Var2 != null) {
                    gb9Var2.setAnimation(cf8Var.u);
                }
                if (ef8Var2.s2 > 0 && l3.longValue() > ef8Var2.s2 - 1400) {
                    l3 = 0L;
                }
                ef8Var2.I0(l3.longValue(), true);
                ef8Var2.u3 = false;
                bm.g3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    ef8Var2.W0(false);
                    return;
                }
                return;
        }
    }
}
