package defpackage;
public final class cda extends d6 {
    public final t7 a;
    public final long b;
    public final dda c;

    public cda(dda ddaVar, t7 t7Var, long j) {
        this.c = ddaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        c8 c8Var;
        c8 c8Var2;
        dda ddaVar = this.c;
        r8b r8bVar = ddaVar.P1;
        if (i == 1) {
            g16 g16Var = ddaVar.U1;
            if (g16Var != null) {
                g16Var.v();
            }
            g16 I = g16.I(ddaVar.c, ddaVar.H0, this.a);
            ddaVar.U1 = I;
            long e = znc.h(ddaVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = bf2.w(5, pk7.u1(ddaVar.a).M0(Long.valueOf(-j)));
            }
            c8 c8Var3 = new c8(0, I.d, I.e, false, false);
            I.c(c8Var3);
            I.k();
            c8 g = I.g();
            g.setText(wi6.M0(2131750107, null));
            c8 g2 = I.g();
            g2.setText(wi6.M0(2131750111, null));
            c8 g3 = I.g();
            g3.setText(wi6.M0(2131750106, null));
            c8 g4 = I.g();
            g4.setText(wi6.M0(2131750108, null));
            if (w) {
                I.k();
                c8 g5 = I.g();
                g5.setText(wi6.M0(2131750113, null));
                c8 g6 = I.g();
                g6.setText(wi6.M0(2131750112, null));
                c8Var2 = g6;
                c8Var = g5;
            } else {
                c8Var = null;
                c8Var2 = null;
            }
            bda bdaVar = new bda(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
            bdaVar.run();
            c8Var3.setOnClickListener(new b09(this, bdaVar, (byte) 11));
            b59.l(g, r8bVar, bdaVar, 1);
            b59.l(g2, r8bVar, bdaVar, 2);
            b59.l(g3, r8bVar, bdaVar, 4);
            b59.l(g4, r8bVar, bdaVar, 8);
            if (w) {
                b59.l(c8Var, r8bVar, bdaVar, 256);
                b59.l(c8Var2, r8bVar, bdaVar, 512);
            }
            I.q0 = true;
            I.Q = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            ddaVar.dismiss();
        }
    }
}
