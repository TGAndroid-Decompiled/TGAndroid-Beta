package defpackage;
public final class b7a extends d6 {
    public final r7 a;
    public final long b;
    public final c7a c;

    public b7a(c7a c7aVar, r7 r7Var, long j) {
        this.c = c7aVar;
        this.a = r7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        a8 a8Var;
        a8 a8Var2;
        c7a c7aVar = this.c;
        z1b z1bVar = c7aVar.P1;
        if (i == 1) {
            ix5 ix5Var = c7aVar.U1;
            if (ix5Var != null) {
                ix5Var.v();
            }
            ix5 I = ix5.I(c7aVar.c, c7aVar.H0, this.a);
            c7aVar.U1 = I;
            long e = bgc.h(c7aVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = ae2.w(5, fg7.s1(c7aVar.a).M0(Long.valueOf(-j)));
            }
            a8 a8Var3 = new a8(0, I.d, I.e, false, false);
            I.c(a8Var3);
            I.k();
            a8 g = I.g();
            g.setText(ve6.M0(2131750146, null));
            a8 g2 = I.g();
            g2.setText(ve6.M0(2131750150, null));
            a8 g3 = I.g();
            g3.setText(ve6.M0(2131750145, null));
            a8 g4 = I.g();
            g4.setText(ve6.M0(2131750147, null));
            if (w) {
                I.k();
                a8 g5 = I.g();
                g5.setText(ve6.M0(2131750152, null));
                a8 g6 = I.g();
                g6.setText(ve6.M0(2131750151, null));
                a8Var2 = g6;
                a8Var = g5;
            } else {
                a8Var = null;
                a8Var2 = null;
            }
            a7a a7aVar = new a7a(this, a8Var3, g, g2, g3, g4, w, a8Var, a8Var2);
            a7aVar.run();
            a8Var3.setOnClickListener(new e29(this, a7aVar, (byte) 9));
            wy8.j(g, z1bVar, a7aVar, 1);
            wy8.j(g2, z1bVar, a7aVar, 2);
            wy8.j(g3, z1bVar, a7aVar, 4);
            wy8.j(g4, z1bVar, a7aVar, 8);
            if (w) {
                wy8.j(a8Var, z1bVar, a7aVar, 256);
                wy8.j(a8Var2, z1bVar, a7aVar, 512);
            }
            I.j0 = true;
            I.O = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            c7aVar.dismiss();
        }
    }
}
