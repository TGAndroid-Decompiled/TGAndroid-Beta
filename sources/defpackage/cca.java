package defpackage;
public final class cca extends c6 {
    public final r7 a;
    public final long b;
    public final dca c;

    public cca(dca dcaVar, r7 r7Var, long j) {
        this.c = dcaVar;
        this.a = r7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        a8 a8Var;
        a8 a8Var2;
        dca dcaVar = this.c;
        y6b y6bVar = dcaVar.S1;
        if (i == 1) {
            h16 h16Var = dcaVar.X1;
            if (h16Var != null) {
                h16Var.v();
            }
            h16 I = h16.I(dcaVar.c, dcaVar.K0, this.a);
            dcaVar.X1 = I;
            long e = t9f.h(dcaVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = qe2.w(5, mk7.w1(dcaVar.a).O0(Long.valueOf(-j)));
            }
            a8 a8Var3 = new a8(0, I.d, I.e, false, false);
            I.c(a8Var3);
            I.k();
            a8 g = I.g();
            g.setText(fj6.M0(2131750073, null));
            a8 g2 = I.g();
            g2.setText(fj6.M0(2131750077, null));
            a8 g3 = I.g();
            g3.setText(fj6.M0(2131750072, null));
            a8 g4 = I.g();
            g4.setText(fj6.M0(2131750074, null));
            if (w) {
                I.k();
                a8 g5 = I.g();
                g5.setText(fj6.M0(2131750079, null));
                a8 g6 = I.g();
                g6.setText(fj6.M0(2131750078, null));
                a8Var2 = g6;
                a8Var = g5;
            } else {
                a8Var = null;
                a8Var2 = null;
            }
            bca bcaVar = new bca(this, a8Var3, g, g2, g3, g4, w, a8Var, a8Var2);
            bcaVar.run();
            a8Var3.setOnClickListener(new rz8(this, bcaVar, (byte) 11));
            l49.l(g, y6bVar, bcaVar, 1);
            l49.l(g2, y6bVar, bcaVar, 2);
            l49.l(g3, y6bVar, bcaVar, 4);
            l49.l(g4, y6bVar, bcaVar, 8);
            if (w) {
                l49.l(a8Var, y6bVar, bcaVar, 256);
                l49.l(a8Var2, y6bVar, bcaVar, 512);
            }
            I.q0 = true;
            I.Q = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            dcaVar.dismiss();
        }
    }
}
