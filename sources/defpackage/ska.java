package defpackage;
public final class ska extends d6 {
    public final t7 a;
    public final long b;
    public final tka c;

    public ska(tka tkaVar, t7 t7Var, long j) {
        this.c = tkaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        c8 c8Var;
        c8 c8Var2;
        tka tkaVar = this.c;
        pgb pgbVar = tkaVar.S1;
        if (i == 1) {
            g76 g76Var = tkaVar.X1;
            if (g76Var != null) {
                g76Var.v();
            }
            g76 I = g76.I(tkaVar.c, tkaVar.K0, this.a);
            tkaVar.X1 = I;
            long e = hwc.h(tkaVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = hh2.w(5, pq7.v1(tkaVar.a).N0(Long.valueOf(-j)));
            }
            c8 c8Var3 = new c8(0, I.d, I.e, false, false);
            I.c(c8Var3);
            I.k();
            c8 g = I.g();
            g.setText(xo6.M0(2131750074, null));
            c8 g2 = I.g();
            g2.setText(xo6.M0(2131750078, null));
            c8 g3 = I.g();
            g3.setText(xo6.M0(2131750073, null));
            c8 g4 = I.g();
            g4.setText(xo6.M0(2131750075, null));
            if (w) {
                I.k();
                c8 g5 = I.g();
                g5.setText(xo6.M0(2131750080, null));
                c8 g6 = I.g();
                g6.setText(xo6.M0(2131750079, null));
                c8Var2 = g6;
                c8Var = g5;
            } else {
                c8Var = null;
                c8Var2 = null;
            }
            rka rkaVar = new rka(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
            rkaVar.run();
            c8Var3.setOnClickListener(new s69(this, rkaVar, (byte) 11));
            sb9.l(g, pgbVar, rkaVar, 1);
            sb9.l(g2, pgbVar, rkaVar, 2);
            sb9.l(g3, pgbVar, rkaVar, 4);
            sb9.l(g4, pgbVar, rkaVar, 8);
            if (w) {
                sb9.l(c8Var, pgbVar, rkaVar, 256);
                sb9.l(c8Var2, pgbVar, rkaVar, 512);
            }
            I.q0 = true;
            I.Q = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            tkaVar.dismiss();
        }
    }
}
