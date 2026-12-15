package defpackage;
public final class bba extends d6 {
    public final t7 a;
    public final long b;
    public final cba c;

    public bba(cba cbaVar, t7 t7Var, long j) {
        this.c = cbaVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        c8 c8Var;
        c8 c8Var2;
        cba cbaVar = this.c;
        r6b r6bVar = cbaVar.P1;
        if (i == 1) {
            q06 q06Var = cbaVar.U1;
            if (q06Var != null) {
                q06Var.v();
            }
            q06 I = q06.I(cbaVar.c, cbaVar.H0, this.a);
            cbaVar.U1 = I;
            long e = wkc.h(cbaVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = bf2.w(5, ij7.s1(cbaVar.a).M0(Long.valueOf(-j)));
            }
            c8 c8Var3 = new c8(0, I.d, I.e, false, false);
            I.c(c8Var3);
            I.k();
            c8 g = I.g();
            g.setText(fi6.M0(2131750144, null));
            c8 g2 = I.g();
            g2.setText(fi6.M0(2131750148, null));
            c8 g3 = I.g();
            g3.setText(fi6.M0(2131750143, null));
            c8 g4 = I.g();
            g4.setText(fi6.M0(2131750145, null));
            if (w) {
                I.k();
                c8 g5 = I.g();
                g5.setText(fi6.M0(2131750150, null));
                c8 g6 = I.g();
                g6.setText(fi6.M0(2131750149, null));
                c8Var2 = g6;
                c8Var = g5;
            } else {
                c8Var = null;
                c8Var2 = null;
            }
            aba abaVar = new aba(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
            abaVar.run();
            c8Var3.setOnClickListener(new gy8(this, abaVar, (byte) 11));
            g39.l(g, r6bVar, abaVar, 1);
            g39.l(g2, r6bVar, abaVar, 2);
            g39.l(g3, r6bVar, abaVar, 4);
            g39.l(g4, r6bVar, abaVar, 8);
            if (w) {
                g39.l(c8Var, r6bVar, abaVar, 256);
                g39.l(c8Var2, r6bVar, abaVar, 512);
            }
            I.q0 = true;
            I.Q = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            cbaVar.dismiss();
        }
    }
}
