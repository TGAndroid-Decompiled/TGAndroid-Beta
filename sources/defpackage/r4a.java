package defpackage;
public final class r4a extends d6 {
    public final r7 a;
    public final long b;
    public final s4a c;

    public r4a(s4a s4aVar, r7 r7Var, long j) {
        this.c = s4aVar;
        this.a = r7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        a8 a8Var;
        a8 a8Var2;
        s4a s4aVar = this.c;
        nza nzaVar = s4aVar.T1;
        if (i == 1) {
            gv5 gv5Var = s4aVar.Y1;
            if (gv5Var != null) {
                gv5Var.v();
            }
            gv5 I = gv5.I(s4aVar.c, s4aVar.J0, this.a);
            s4aVar.Y1 = I;
            long e = pdc.h(s4aVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = fd2.w(5, ce7.s1(s4aVar.a).M0(Long.valueOf(-j)));
            }
            a8 a8Var3 = new a8(0, I.d, I.e, false, false);
            I.c(a8Var3);
            I.k();
            a8 g = I.g();
            g.setText(sc6.M0(2131750146, null));
            a8 g2 = I.g();
            g2.setText(sc6.M0(2131750150, null));
            a8 g3 = I.g();
            g3.setText(sc6.M0(2131750145, null));
            a8 g4 = I.g();
            g4.setText(sc6.M0(2131750147, null));
            if (w) {
                I.k();
                a8 g5 = I.g();
                g5.setText(sc6.M0(2131750152, null));
                a8 g6 = I.g();
                g6.setText(sc6.M0(2131750151, null));
                a8Var2 = g6;
                a8Var = g5;
            } else {
                a8Var = null;
                a8Var2 = null;
            }
            q4a q4aVar = new q4a(this, a8Var3, g, g2, g3, g4, w, a8Var, a8Var2);
            q4aVar.run();
            a8Var3.setOnClickListener(new sz8(this, q4aVar, (byte) 9));
            kw8.j(g, nzaVar, q4aVar, 1);
            kw8.j(g2, nzaVar, q4aVar, 2);
            kw8.j(g3, nzaVar, q4aVar, 4);
            kw8.j(g4, nzaVar, q4aVar, 8);
            if (w) {
                kw8.j(a8Var, nzaVar, q4aVar, 256);
                kw8.j(a8Var2, nzaVar, q4aVar, 512);
            }
            I.j0 = true;
            I.O = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            s4aVar.dismiss();
        }
    }
}
