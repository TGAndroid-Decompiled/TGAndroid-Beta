package defpackage;
public final class lka extends d6 {
    public final t7 a;
    public final long b;
    public final mka c;

    public lka(mka mkaVar, t7 t7Var, long j) {
        this.c = mkaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        c8 c8Var;
        c8 c8Var2;
        mka mkaVar = this.c;
        jgb jgbVar = mkaVar.S1;
        if (i == 1) {
            y66 y66Var = mkaVar.X1;
            if (y66Var != null) {
                y66Var.v();
            }
            y66 I = y66.I(mkaVar.c, mkaVar.K0, this.a);
            mkaVar.X1 = I;
            long e = mfe.h(mkaVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = yg2.w(5, kq7.w1(mkaVar.a).O0(Long.valueOf(-j)));
            }
            c8 c8Var3 = new c8(0, I.d, I.e, false, false);
            I.c(c8Var3);
            I.k();
            c8 g = I.g();
            g.setText(qo6.M0(2131750073, null));
            c8 g2 = I.g();
            g2.setText(qo6.M0(2131750077, null));
            c8 g3 = I.g();
            g3.setText(qo6.M0(2131750072, null));
            c8 g4 = I.g();
            g4.setText(qo6.M0(2131750074, null));
            if (w) {
                I.k();
                c8 g5 = I.g();
                g5.setText(qo6.M0(2131750079, null));
                c8 g6 = I.g();
                g6.setText(qo6.M0(2131750078, null));
                c8Var2 = g6;
                c8Var = g5;
            } else {
                c8Var = null;
                c8Var2 = null;
            }
            kka kkaVar = new kka(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
            kkaVar.run();
            c8Var3.setOnClickListener(new n69(this, kkaVar, (byte) 11));
            ob9.l(g, jgbVar, kkaVar, 1);
            ob9.l(g2, jgbVar, kkaVar, 2);
            ob9.l(g3, jgbVar, kkaVar, 4);
            ob9.l(g4, jgbVar, kkaVar, 8);
            if (w) {
                ob9.l(c8Var, jgbVar, kkaVar, 256);
                ob9.l(c8Var2, jgbVar, kkaVar, 512);
            }
            I.q0 = true;
            I.Q = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            mkaVar.dismiss();
        }
    }
}
