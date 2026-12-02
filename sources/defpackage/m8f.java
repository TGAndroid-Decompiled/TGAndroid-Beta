package defpackage;

import android.text.TextUtils;
public final class m8f implements pfa {
    public Object a;

    @Override
    public final void a(iea ieaVar, int i) {
        boolean z;
        me1 me1Var = (me1) ieaVar;
        vj8 vj8Var = new vj8(9);
        vj8Var.b = Integer.valueOf(i);
        rn2 rn2Var = (rn2) this.a;
        if (((aid) rn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        vj8Var.c = Boolean.valueOf(z);
        rn2.L(rn2Var, new ftf(vj8Var));
        rn2Var.N();
    }

    @Override
    public final void b(iea ieaVar) {
        boolean z;
        me1 me1Var = (me1) ieaVar;
        vj8 vj8Var = new vj8(2);
        rn2 rn2Var = (rn2) this.a;
        if (((aid) rn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        vj8Var.c = Boolean.valueOf(z);
        rn2.L(rn2Var, new ftf(vj8Var));
        usf usfVar = (usf) rn2Var.e;
        v2f.h(usfVar);
        usfVar.a(me1Var);
        me1Var.l = (nhe) rn2Var.f;
    }

    @Override
    public final void c(iea ieaVar, int i) {
        vj8 vj8Var = new vj8(6);
        vj8Var.b = Integer.valueOf(i);
        ftf ftfVar = new ftf(vj8Var);
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, ftfVar);
        usf usfVar = (usf) rn2Var.e;
        v2f.h(usfVar);
        usfVar.a((me1) ieaVar);
    }

    @Override
    public final void d(iea ieaVar) {
        me1 me1Var = (me1) ieaVar;
    }

    @Override
    public final void f(iea ieaVar, boolean z) {
        ftf ftfVar = new ftf(new vj8(4));
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, ftfVar);
        usf usfVar = (usf) rn2Var.e;
        v2f.h(usfVar);
        usfVar.a((me1) ieaVar);
    }

    @Override
    public final void j(iea ieaVar, int i) {
        me1 me1Var = (me1) ieaVar;
        vj8 vj8Var = new vj8(8);
        vj8Var.b = Integer.valueOf(i);
        ftf ftfVar = new ftf(vj8Var);
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, ftfVar);
        rn2Var.N();
    }

    @Override
    public final void k(iea ieaVar, int i) {
        me1 me1Var = (me1) ieaVar;
        vj8 vj8Var = new vj8(5);
        vj8Var.b = Integer.valueOf(i);
        ftf ftfVar = new ftf(vj8Var);
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, ftfVar);
        rn2Var.N();
    }

    @Override
    public final void m(iea ieaVar, String str) {
        ftf ftfVar = new ftf(new vj8(7));
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, ftfVar);
        usf usfVar = (usf) rn2Var.e;
        v2f.h(usfVar);
        usfVar.a((me1) ieaVar);
        usf usfVar2 = (usf) rn2Var.e;
        v2f.h(usfVar2);
        String str2 = usfVar2.k;
        if (str2 == null) {
            usfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            usfVar2.b(4);
        }
    }

    @Override
    public final void o(iea ieaVar, String str) {
        ftf ftfVar = new ftf(new vj8(4));
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, ftfVar);
        usf usfVar = (usf) rn2Var.e;
        v2f.h(usfVar);
        usfVar.a((me1) ieaVar);
        usf usfVar2 = (usf) rn2Var.e;
        v2f.h(usfVar2);
        String str2 = usfVar2.k;
        if (str2 == null) {
            usfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            usfVar2.b(4);
        }
    }
}
