package defpackage;
public final class fba extends d6 {
    public final t7 a;
    public final long b;
    public final gba c;

    public fba(gba gbaVar, t7 t7Var, long j) {
        this.c = gbaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        c8 c8Var;
        c8 c8Var2;
        gba gbaVar = this.c;
        v6b v6bVar = gbaVar.P1;
        if (i == 1) {
            t06 t06Var = gbaVar.U1;
            if (t06Var != null) {
                t06Var.v();
            }
            t06 I = t06.I(gbaVar.c, gbaVar.H0, this.a);
            gbaVar.U1 = I;
            long e = glc.h(gbaVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = bf2.w(5, mj7.s1(gbaVar.a).M0(Long.valueOf(-j)));
            }
            c8 c8Var3 = new c8(0, I.d, I.e, false, false);
            I.c(c8Var3);
            I.k();
            c8 g = I.g();
            g.setText(ii6.M0(2131750144, null));
            c8 g2 = I.g();
            g2.setText(ii6.M0(2131750148, null));
            c8 g3 = I.g();
            g3.setText(ii6.M0(2131750143, null));
            c8 g4 = I.g();
            g4.setText(ii6.M0(2131750145, null));
            if (w) {
                I.k();
                c8 g5 = I.g();
                g5.setText(ii6.M0(2131750150, null));
                c8 g6 = I.g();
                g6.setText(ii6.M0(2131750149, null));
                c8Var2 = g6;
                c8Var = g5;
            } else {
                c8Var = null;
                c8Var2 = null;
            }
            eba ebaVar = new eba(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
            ebaVar.run();
            c8Var3.setOnClickListener(new ly8(this, ebaVar, (byte) 11));
            k39.l(g, v6bVar, ebaVar, 1);
            k39.l(g2, v6bVar, ebaVar, 2);
            k39.l(g3, v6bVar, ebaVar, 4);
            k39.l(g4, v6bVar, ebaVar, 8);
            if (w) {
                k39.l(c8Var, v6bVar, ebaVar, 256);
                k39.l(c8Var2, v6bVar, ebaVar, 512);
            }
            I.q0 = true;
            I.Q = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            gbaVar.dismiss();
        }
    }
}
