package defpackage;
public final class haa extends c6 {
    public final r7 a;
    public final long b;
    public final iaa c;

    public haa(iaa iaaVar, r7 r7Var, long j) {
        this.c = iaaVar;
        this.a = r7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        a8 a8Var;
        a8 a8Var2;
        iaa iaaVar = this.c;
        f5b f5bVar = iaaVar.S1;
        if (i == 1) {
            g16 g16Var = iaaVar.X1;
            if (g16Var != null) {
                g16Var.v();
            }
            g16 I = g16.I(iaaVar.c, iaaVar.K0, this.a);
            iaaVar.X1 = I;
            long e = b6f.h(iaaVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = pe2.w(5, gj7.w1(iaaVar.a).O0(Long.valueOf(-j)));
            }
            a8 a8Var3 = new a8(0, I.d, I.e, false, false);
            I.c(a8Var3);
            I.k();
            a8 g = I.g();
            g.setText(ki6.M0(2131750073, null));
            a8 g2 = I.g();
            g2.setText(ki6.M0(2131750077, null));
            a8 g3 = I.g();
            g3.setText(ki6.M0(2131750072, null));
            a8 g4 = I.g();
            g4.setText(ki6.M0(2131750074, null));
            if (w) {
                I.k();
                a8 g5 = I.g();
                g5.setText(ki6.M0(2131750079, null));
                a8 g6 = I.g();
                g6.setText(ki6.M0(2131750078, null));
                a8Var2 = g6;
                a8Var = g5;
            } else {
                a8Var = null;
                a8Var2 = null;
            }
            gaa gaaVar = new gaa(this, a8Var3, g, g2, g3, g4, w, a8Var, a8Var2);
            gaaVar.run();
            a8Var3.setOnClickListener(new zx8(this, gaaVar, (byte) 11));
            t29.l(g, f5bVar, gaaVar, 1);
            t29.l(g2, f5bVar, gaaVar, 2);
            t29.l(g3, f5bVar, gaaVar, 4);
            t29.l(g4, f5bVar, gaaVar, 8);
            if (w) {
                t29.l(a8Var, f5bVar, gaaVar, 256);
                t29.l(a8Var2, f5bVar, gaaVar, 512);
            }
            I.q0 = true;
            I.Q = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            iaaVar.dismiss();
        }
    }
}
