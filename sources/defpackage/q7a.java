package defpackage;
public final class q7a extends d6 {
    public final r7 a;
    public final long b;
    public final r7a c;

    public q7a(r7a r7aVar, r7 r7Var, long j) {
        this.c = r7aVar;
        this.a = r7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        a8 a8Var;
        a8 a8Var2;
        r7a r7aVar = this.c;
        s2b s2bVar = r7aVar.P1;
        if (i == 1) {
            by5 by5Var = r7aVar.U1;
            if (by5Var != null) {
                by5Var.v();
            }
            by5 I = by5.I(r7aVar.c, r7aVar.H0, this.a);
            r7aVar.U1 = I;
            long e = xgc.h(r7aVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = ne2.w(5, yg7.s1(r7aVar.a).M0(Long.valueOf(-j)));
            }
            a8 a8Var3 = new a8(0, I.d, I.e, false, false);
            I.c(a8Var3);
            I.k();
            a8 g = I.g();
            g.setText(of6.M0(2131750146, null));
            a8 g2 = I.g();
            g2.setText(of6.M0(2131750150, null));
            a8 g3 = I.g();
            g3.setText(of6.M0(2131750145, null));
            a8 g4 = I.g();
            g4.setText(of6.M0(2131750147, null));
            if (w) {
                I.k();
                a8 g5 = I.g();
                g5.setText(of6.M0(2131750152, null));
                a8 g6 = I.g();
                g6.setText(of6.M0(2131750151, null));
                a8Var2 = g6;
                a8Var = g5;
            } else {
                a8Var = null;
                a8Var2 = null;
            }
            p7a p7aVar = new p7a(this, a8Var3, g, g2, g3, g4, w, a8Var, a8Var2);
            p7aVar.run();
            a8Var3.setOnClickListener(new v29(this, p7aVar, (byte) 9));
            nz8.j(g, s2bVar, p7aVar, 1);
            nz8.j(g2, s2bVar, p7aVar, 2);
            nz8.j(g3, s2bVar, p7aVar, 4);
            nz8.j(g4, s2bVar, p7aVar, 8);
            if (w) {
                nz8.j(a8Var, s2bVar, p7aVar, 256);
                nz8.j(a8Var2, s2bVar, p7aVar, 512);
            }
            I.j0 = true;
            I.O = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            r7aVar.dismiss();
        }
    }
}
