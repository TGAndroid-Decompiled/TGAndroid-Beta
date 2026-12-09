package defpackage;
public final class eaa extends d6 {
    public final t7 a;
    public final long b;
    public final faa c;

    public eaa(faa faaVar, t7 t7Var, long j) {
        this.c = faaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        c8 c8Var;
        c8 c8Var2;
        faa faaVar = this.c;
        j5b j5bVar = faaVar.P1;
        if (i == 1) {
            wz5 wz5Var = faaVar.U1;
            if (wz5Var != null) {
                wz5Var.v();
            }
            wz5 I = wz5.I(faaVar.c, faaVar.H0, this.a);
            faaVar.U1 = I;
            long e = njc.h(faaVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = we2.w(5, xi7.s1(faaVar.a).M0(Long.valueOf(-j)));
            }
            c8 c8Var3 = new c8(0, I.d, I.e, false, false);
            I.c(c8Var3);
            I.k();
            c8 g = I.g();
            g.setText(kh6.M0(2131750147, null));
            c8 g2 = I.g();
            g2.setText(kh6.M0(2131750151, null));
            c8 g3 = I.g();
            g3.setText(kh6.M0(2131750146, null));
            c8 g4 = I.g();
            g4.setText(kh6.M0(2131750148, null));
            if (w) {
                I.k();
                c8 g5 = I.g();
                g5.setText(kh6.M0(2131750153, null));
                c8 g6 = I.g();
                g6.setText(kh6.M0(2131750152, null));
                c8Var2 = g6;
                c8Var = g5;
            } else {
                c8Var = null;
                c8Var2 = null;
            }
            daa daaVar = new daa(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
            daaVar.run();
            c8Var3.setOnClickListener(new px8(this, daaVar, (byte) 12));
            o29.l(g, j5bVar, daaVar, 1);
            o29.l(g2, j5bVar, daaVar, 2);
            o29.l(g3, j5bVar, daaVar, 4);
            o29.l(g4, j5bVar, daaVar, 8);
            if (w) {
                o29.l(c8Var, j5bVar, daaVar, 256);
                o29.l(c8Var2, j5bVar, daaVar, 512);
            }
            I.q0 = true;
            I.Q = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            faaVar.dismiss();
        }
    }
}
