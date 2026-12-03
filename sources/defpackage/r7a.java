package defpackage;
public final class r7a extends d6 {
    public final r7 a;
    public final long b;
    public final s7a c;

    public r7a(s7a s7aVar, r7 r7Var, long j) {
        this.c = s7aVar;
        this.a = r7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        a8 a8Var;
        a8 a8Var2;
        s7a s7aVar = this.c;
        t2b t2bVar = s7aVar.P1;
        if (i == 1) {
            dy5 dy5Var = s7aVar.U1;
            if (dy5Var != null) {
                dy5Var.v();
            }
            dy5 I = dy5.I(s7aVar.c, s7aVar.H0, this.a);
            s7aVar.U1 = I;
            long e = ygc.h(s7aVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = oe2.w(5, ah7.s1(s7aVar.a).M0(Long.valueOf(-j)));
            }
            a8 a8Var3 = new a8(0, I.d, I.e, false, false);
            I.c(a8Var3);
            I.k();
            a8 g = I.g();
            g.setText(qf6.M0(2131750146, null));
            a8 g2 = I.g();
            g2.setText(qf6.M0(2131750150, null));
            a8 g3 = I.g();
            g3.setText(qf6.M0(2131750145, null));
            a8 g4 = I.g();
            g4.setText(qf6.M0(2131750147, null));
            if (w) {
                I.k();
                a8 g5 = I.g();
                g5.setText(qf6.M0(2131750152, null));
                a8 g6 = I.g();
                g6.setText(qf6.M0(2131750151, null));
                a8Var2 = g6;
                a8Var = g5;
            } else {
                a8Var = null;
                a8Var2 = null;
            }
            q7a q7aVar = new q7a(this, a8Var3, g, g2, g3, g4, w, a8Var, a8Var2);
            q7aVar.run();
            a8Var3.setOnClickListener(new w29(this, q7aVar, (byte) 9));
            pz8.k(g, t2bVar, q7aVar, 1);
            pz8.k(g2, t2bVar, q7aVar, 2);
            pz8.k(g3, t2bVar, q7aVar, 4);
            pz8.k(g4, t2bVar, q7aVar, 8);
            if (w) {
                pz8.k(a8Var, t2bVar, q7aVar, 256);
                pz8.k(a8Var2, t2bVar, q7aVar, 512);
            }
            I.j0 = true;
            I.O = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            s7aVar.dismiss();
        }
    }
}
