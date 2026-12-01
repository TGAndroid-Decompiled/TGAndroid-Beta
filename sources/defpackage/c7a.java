package defpackage;
public final class c7a extends d6 {
    public final r7 a;
    public final long b;
    public final d7a c;

    public c7a(d7a d7aVar, r7 r7Var, long j) {
        this.c = d7aVar;
        this.a = r7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        a8 a8Var;
        a8 a8Var2;
        d7a d7aVar = this.c;
        a2b a2bVar = d7aVar.P1;
        if (i == 1) {
            hx5 hx5Var = d7aVar.U1;
            if (hx5Var != null) {
                hx5Var.v();
            }
            hx5 I = hx5.I(d7aVar.c, d7aVar.H0, this.a);
            d7aVar.U1 = I;
            long e = dgc.h(d7aVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = ae2.w(5, fg7.s1(d7aVar.a).M0(Long.valueOf(-j)));
            }
            a8 a8Var3 = new a8(0, I.d, I.e, false, false);
            I.c(a8Var3);
            I.k();
            a8 g = I.g();
            g.setText(ue6.M0(2131750146, null));
            a8 g2 = I.g();
            g2.setText(ue6.M0(2131750150, null));
            a8 g3 = I.g();
            g3.setText(ue6.M0(2131750145, null));
            a8 g4 = I.g();
            g4.setText(ue6.M0(2131750147, null));
            if (w) {
                I.k();
                a8 g5 = I.g();
                g5.setText(ue6.M0(2131750152, null));
                a8 g6 = I.g();
                g6.setText(ue6.M0(2131750151, null));
                a8Var2 = g6;
                a8Var = g5;
            } else {
                a8Var = null;
                a8Var2 = null;
            }
            b7a b7aVar = new b7a(this, a8Var3, g, g2, g3, g4, w, a8Var, a8Var2);
            b7aVar.run();
            a8Var3.setOnClickListener(new f29(this, b7aVar, (byte) 9));
            xy8.j(g, a2bVar, b7aVar, 1);
            xy8.j(g2, a2bVar, b7aVar, 2);
            xy8.j(g3, a2bVar, b7aVar, 4);
            xy8.j(g4, a2bVar, b7aVar, 8);
            if (w) {
                xy8.j(a8Var, a2bVar, b7aVar, 256);
                xy8.j(a8Var2, a2bVar, b7aVar, 512);
            }
            I.j0 = true;
            I.O = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            d7aVar.dismiss();
        }
    }
}
