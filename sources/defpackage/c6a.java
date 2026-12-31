package defpackage;
public final class c6a extends e6 {
    public final t7 a;
    public final long b;
    public final d6a c;

    public c6a(d6a d6aVar, t7 t7Var, long j) {
        this.c = d6aVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        c8 c8Var;
        c8 c8Var2;
        d6a d6aVar = this.c;
        c0b c0bVar = d6aVar.S1;
        if (i == 1) {
            wx5 wx5Var = d6aVar.X1;
            if (wx5Var != null) {
                wx5Var.v();
            }
            wx5 I = wx5.I(d6aVar.c, d6aVar.K0, this.a);
            d6aVar.X1 = I;
            long e = zhf.h(d6aVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = gd2.w(5, gg7.w1(d6aVar.a).O0(Long.valueOf(-j)));
            }
            c8 c8Var3 = new c8(0, I.d, I.e, false, false);
            I.c(c8Var3);
            I.k();
            c8 g = I.g();
            g.setText(rf6.M0(2131750073, null));
            c8 g2 = I.g();
            g2.setText(rf6.M0(2131750077, null));
            c8 g3 = I.g();
            g3.setText(rf6.M0(2131750072, null));
            c8 g4 = I.g();
            g4.setText(rf6.M0(2131750074, null));
            if (w) {
                I.k();
                c8 g5 = I.g();
                g5.setText(rf6.M0(2131750079, null));
                c8 g6 = I.g();
                g6.setText(rf6.M0(2131750078, null));
                c8Var2 = g6;
                c8Var = g5;
            } else {
                c8Var = null;
                c8Var2 = null;
            }
            b6a b6aVar = new b6a(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
            b6aVar.run();
            c8Var3.setOnClickListener(new su8(this, b6aVar, (byte) 10));
            fz8.l(g, c0bVar, b6aVar, 1);
            fz8.l(g2, c0bVar, b6aVar, 2);
            fz8.l(g3, c0bVar, b6aVar, 4);
            fz8.l(g4, c0bVar, b6aVar, 8);
            if (w) {
                fz8.l(c8Var, c0bVar, b6aVar, 256);
                fz8.l(c8Var2, c0bVar, b6aVar, 512);
            }
            I.q0 = true;
            I.Q = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            d6aVar.dismiss();
        }
    }
}
