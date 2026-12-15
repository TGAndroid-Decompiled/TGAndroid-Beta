package defpackage;
public final class eba extends d6 {
    public final t7 a;
    public final long b;
    public final fba c;

    public eba(fba fbaVar, t7 t7Var, long j) {
        this.c = fbaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        c8 c8Var;
        c8 c8Var2;
        fba fbaVar = this.c;
        u6b u6bVar = fbaVar.P1;
        if (i == 1) {
            s06 s06Var = fbaVar.U1;
            if (s06Var != null) {
                s06Var.v();
            }
            s06 I = s06.I(fbaVar.c, fbaVar.H0, this.a);
            fbaVar.U1 = I;
            long e = dlc.h(fbaVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = bf2.w(5, lj7.s1(fbaVar.a).M0(Long.valueOf(-j)));
            }
            c8 c8Var3 = new c8(0, I.d, I.e, false, false);
            I.c(c8Var3);
            I.k();
            c8 g = I.g();
            g.setText(hi6.M0(2131750144, null));
            c8 g2 = I.g();
            g2.setText(hi6.M0(2131750148, null));
            c8 g3 = I.g();
            g3.setText(hi6.M0(2131750143, null));
            c8 g4 = I.g();
            g4.setText(hi6.M0(2131750145, null));
            if (w) {
                I.k();
                c8 g5 = I.g();
                g5.setText(hi6.M0(2131750150, null));
                c8 g6 = I.g();
                g6.setText(hi6.M0(2131750149, null));
                c8Var2 = g6;
                c8Var = g5;
            } else {
                c8Var = null;
                c8Var2 = null;
            }
            dba dbaVar = new dba(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
            dbaVar.run();
            c8Var3.setOnClickListener(new ky8(this, dbaVar, (byte) 11));
            j39.l(g, u6bVar, dbaVar, 1);
            j39.l(g2, u6bVar, dbaVar, 2);
            j39.l(g3, u6bVar, dbaVar, 4);
            j39.l(g4, u6bVar, dbaVar, 8);
            if (w) {
                j39.l(c8Var, u6bVar, dbaVar, 256);
                j39.l(c8Var2, u6bVar, dbaVar, 512);
            }
            I.q0 = true;
            I.Q = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            fbaVar.dismiss();
        }
    }
}
