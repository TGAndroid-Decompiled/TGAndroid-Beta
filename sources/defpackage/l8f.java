package defpackage;

import android.text.TextUtils;
public final class l8f implements pfa {
    public Object a;

    @Override
    public final void a(iea ieaVar, int i) {
        boolean z;
        ne1 ne1Var = (ne1) ieaVar;
        vj8 vj8Var = new vj8(9);
        vj8Var.b = Integer.valueOf(i);
        sn2 sn2Var = (sn2) this.a;
        if (((zhd) sn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        vj8Var.c = Boolean.valueOf(z);
        sn2.L(sn2Var, new etf(vj8Var));
        sn2Var.N();
    }

    @Override
    public final void b(iea ieaVar) {
        boolean z;
        ne1 ne1Var = (ne1) ieaVar;
        vj8 vj8Var = new vj8(2);
        sn2 sn2Var = (sn2) this.a;
        if (((zhd) sn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        vj8Var.c = Boolean.valueOf(z);
        sn2.L(sn2Var, new etf(vj8Var));
        tsf tsfVar = (tsf) sn2Var.e;
        u2f.h(tsfVar);
        tsfVar.a(ne1Var);
        ne1Var.l = (mhe) sn2Var.f;
    }

    @Override
    public final void c(iea ieaVar, int i) {
        vj8 vj8Var = new vj8(6);
        vj8Var.b = Integer.valueOf(i);
        etf etfVar = new etf(vj8Var);
        sn2 sn2Var = (sn2) this.a;
        sn2.L(sn2Var, etfVar);
        tsf tsfVar = (tsf) sn2Var.e;
        u2f.h(tsfVar);
        tsfVar.a((ne1) ieaVar);
    }

    @Override
    public final void d(iea ieaVar) {
        ne1 ne1Var = (ne1) ieaVar;
    }

    @Override
    public final void f(iea ieaVar, boolean z) {
        etf etfVar = new etf(new vj8(4));
        sn2 sn2Var = (sn2) this.a;
        sn2.L(sn2Var, etfVar);
        tsf tsfVar = (tsf) sn2Var.e;
        u2f.h(tsfVar);
        tsfVar.a((ne1) ieaVar);
    }

    @Override
    public final void j(iea ieaVar, int i) {
        ne1 ne1Var = (ne1) ieaVar;
        vj8 vj8Var = new vj8(8);
        vj8Var.b = Integer.valueOf(i);
        etf etfVar = new etf(vj8Var);
        sn2 sn2Var = (sn2) this.a;
        sn2.L(sn2Var, etfVar);
        sn2Var.N();
    }

    @Override
    public final void k(iea ieaVar, int i) {
        ne1 ne1Var = (ne1) ieaVar;
        vj8 vj8Var = new vj8(5);
        vj8Var.b = Integer.valueOf(i);
        etf etfVar = new etf(vj8Var);
        sn2 sn2Var = (sn2) this.a;
        sn2.L(sn2Var, etfVar);
        sn2Var.N();
    }

    @Override
    public final void m(iea ieaVar, String str) {
        etf etfVar = new etf(new vj8(7));
        sn2 sn2Var = (sn2) this.a;
        sn2.L(sn2Var, etfVar);
        tsf tsfVar = (tsf) sn2Var.e;
        u2f.h(tsfVar);
        tsfVar.a((ne1) ieaVar);
        tsf tsfVar2 = (tsf) sn2Var.e;
        u2f.h(tsfVar2);
        String str2 = tsfVar2.k;
        if (str2 == null) {
            tsfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            tsfVar2.b(4);
        }
    }

    @Override
    public final void o(iea ieaVar, String str) {
        etf etfVar = new etf(new vj8(4));
        sn2 sn2Var = (sn2) this.a;
        sn2.L(sn2Var, etfVar);
        tsf tsfVar = (tsf) sn2Var.e;
        u2f.h(tsfVar);
        tsfVar.a((ne1) ieaVar);
        tsf tsfVar2 = (tsf) sn2Var.e;
        u2f.h(tsfVar2);
        String str2 = tsfVar2.k;
        if (str2 == null) {
            tsfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            tsfVar2.b(4);
        }
    }
}
