package defpackage;
public final class rja extends d6 {
    public final t7 a;
    public final long b;
    public final sja c;

    public rja(sja sjaVar, t7 t7Var, long j) {
        this.c = sjaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        c8 c8Var;
        c8 c8Var2;
        sja sjaVar = this.c;
        qfb qfbVar = sjaVar.S1;
        if (i == 1) {
            d76 d76Var = sjaVar.X1;
            if (d76Var != null) {
                d76Var.v();
            }
            d76 I = d76.I(sjaVar.c, sjaVar.K0, this.a);
            sjaVar.X1 = I;
            long e = yuc.h(sjaVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = fh2.w(5, cq7.w1(sjaVar.a).O0(Long.valueOf(-j)));
            }
            c8 c8Var3 = new c8(0, I.d, I.e, false, false);
            I.c(c8Var3);
            I.k();
            c8 g = I.g();
            g.setText(uo6.M0(2131750073, null));
            c8 g2 = I.g();
            g2.setText(uo6.M0(2131750077, null));
            c8 g3 = I.g();
            g3.setText(uo6.M0(2131750072, null));
            c8 g4 = I.g();
            g4.setText(uo6.M0(2131750074, null));
            if (w) {
                I.k();
                c8 g5 = I.g();
                g5.setText(uo6.M0(2131750079, null));
                c8 g6 = I.g();
                g6.setText(uo6.M0(2131750078, null));
                c8Var2 = g6;
                c8Var = g5;
            } else {
                c8Var = null;
                c8Var2 = null;
            }
            qja qjaVar = new qja(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
            qjaVar.run();
            c8Var3.setOnClickListener(new t59(this, qjaVar, (byte) 11));
            ta9.l(g, qfbVar, qjaVar, 1);
            ta9.l(g2, qfbVar, qjaVar, 2);
            ta9.l(g3, qfbVar, qjaVar, 4);
            ta9.l(g4, qfbVar, qjaVar, 8);
            if (w) {
                ta9.l(c8Var, qfbVar, qjaVar, 256);
                ta9.l(c8Var2, qfbVar, qjaVar, 512);
            }
            I.q0 = true;
            I.Q = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            sjaVar.dismiss();
        }
    }
}
