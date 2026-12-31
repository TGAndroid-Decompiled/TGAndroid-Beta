package defpackage;
public final class hyf implements Runnable {
    public final byte a;
    public final wzf b;

    public hyf(wzf wzfVar, byte b) {
        this.a = b;
        this.b = wzfVar;
    }

    @Override
    public final void run() {
        boolean z;
        q75 q75Var;
        q75 q75Var2;
        byte b = this.a;
        wzf wzfVar = this.b;
        switch (b) {
            case 0:
                wzfVar.presentFragment(new j2g());
                return;
            case 1:
                wzfVar.presentFragment(new zoe());
                return;
            case 2:
                wzfVar.I0();
                return;
            case 3:
                wzfVar.J0();
                return;
            case 4:
                wzfVar.U0(false);
                return;
            case 5:
                wzfVar.w1();
                return;
            case 6:
                y1g y1gVar = wzfVar.s0;
                if (y1gVar != null && (q75Var = wzfVar.P0) != null) {
                    y1gVar.a0(q75Var);
                }
                q75 q75Var3 = wzfVar.P0;
                if (q75Var3 != null && !q75Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (wzfVar.o0 != z) {
                    wzfVar.b1(z);
                }
                if (z && wzfVar.Q0) {
                    o2g o2gVar = wzfVar.r0;
                    if (o2gVar != null) {
                        o2gVar.b(false);
                    }
                    if (!wzfVar.o0) {
                        wzfVar.Q0 = true;
                    } else {
                        wzfVar.Q0 = false;
                        wzfVar.n0 = 1;
                        tr1 tr1Var = wzfVar.A0;
                        if (tr1Var != null) {
                            tr1Var.setPosition(1);
                        }
                    }
                }
                za zaVar = wzfVar.a;
                if (zaVar != null && zaVar.j3 != null) {
                    wzfVar.q1(true);
                    return;
                }
                return;
            case 7:
                wzfVar.p0(false);
                return;
            case 8:
                wzfVar.S0();
                return;
            case 9:
                pgf pgfVar = wzfVar.C0[1];
                if (wzfVar.n0 == 1 && pgfVar != null && pgfVar.K && (q75Var2 = wzfVar.P0) != null && !q75Var2.i && !q75Var2.g && q75Var2.m == null && pgfVar.i3.M0() >= pgfVar.j3.H.size() - 3) {
                    wzfVar.P0.f();
                    return;
                }
                return;
            case 10:
                wzfVar.U0(true);
                return;
            case 11:
                wzfVar.U0(false);
                return;
            case 12:
                wzfVar.U0(false);
                return;
            case 13:
                if (wzfVar.V.isAttachedToWindow()) {
                    if (!wzfVar.a.canScrollVertically(-1)) {
                        wzfVar.a.i3.g1(0, 0);
                    }
                    wzfVar.V.requestLayout();
                    return;
                }
                return;
            case 14:
                wzfVar.Y0 = null;
                return;
            case 15:
                wzfVar.q0();
                return;
            case 16:
                wzfVar.m1();
                return;
            case 17:
                wzfVar.V.post(new hyf(wzfVar, (byte) 13));
                return;
            case 18:
                j41.b0(wzfVar).N(rf6.M0(2131745390, null), rf6.M0(2131751028, null)).j();
                return;
            default:
                wzfVar.H0();
                return;
        }
    }
}
