package defpackage;

import android.text.TextUtils;
public final class gaf implements hha {
    public Object a;

    @Override
    public final void a(aga agaVar, int i) {
        boolean z;
        se1 se1Var = (se1) agaVar;
        jl8 jl8Var = new jl8(9);
        jl8Var.b = Integer.valueOf(i);
        vn2 vn2Var = (vn2) this.a;
        if (((ujd) vn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        jl8Var.c = Boolean.valueOf(z);
        vn2.L(vn2Var, new avf(jl8Var));
        vn2Var.N();
    }

    @Override
    public final void b(aga agaVar) {
        boolean z;
        se1 se1Var = (se1) agaVar;
        jl8 jl8Var = new jl8(2);
        vn2 vn2Var = (vn2) this.a;
        if (((ujd) vn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        jl8Var.c = Boolean.valueOf(z);
        vn2.L(vn2Var, new avf(jl8Var));
        puf pufVar = (puf) vn2Var.e;
        r4f.h(pufVar);
        pufVar.a(se1Var);
        se1Var.l = (hje) vn2Var.f;
    }

    @Override
    public final void d(aga agaVar, int i) {
        jl8 jl8Var = new jl8(6);
        jl8Var.b = Integer.valueOf(i);
        avf avfVar = new avf(jl8Var);
        vn2 vn2Var = (vn2) this.a;
        vn2.L(vn2Var, avfVar);
        puf pufVar = (puf) vn2Var.e;
        r4f.h(pufVar);
        pufVar.a((se1) agaVar);
    }

    @Override
    public final void e(aga agaVar) {
        se1 se1Var = (se1) agaVar;
    }

    @Override
    public final void f(aga agaVar, boolean z) {
        avf avfVar = new avf(new jl8(4));
        vn2 vn2Var = (vn2) this.a;
        vn2.L(vn2Var, avfVar);
        puf pufVar = (puf) vn2Var.e;
        r4f.h(pufVar);
        pufVar.a((se1) agaVar);
    }

    @Override
    public final void g(aga agaVar, int i) {
        se1 se1Var = (se1) agaVar;
        jl8 jl8Var = new jl8(8);
        jl8Var.b = Integer.valueOf(i);
        avf avfVar = new avf(jl8Var);
        vn2 vn2Var = (vn2) this.a;
        vn2.L(vn2Var, avfVar);
        vn2Var.N();
    }

    @Override
    public final void k(aga agaVar, int i) {
        se1 se1Var = (se1) agaVar;
        jl8 jl8Var = new jl8(5);
        jl8Var.b = Integer.valueOf(i);
        avf avfVar = new avf(jl8Var);
        vn2 vn2Var = (vn2) this.a;
        vn2.L(vn2Var, avfVar);
        vn2Var.N();
    }

    @Override
    public final void l(aga agaVar, String str) {
        avf avfVar = new avf(new jl8(7));
        vn2 vn2Var = (vn2) this.a;
        vn2.L(vn2Var, avfVar);
        puf pufVar = (puf) vn2Var.e;
        r4f.h(pufVar);
        pufVar.a((se1) agaVar);
        puf pufVar2 = (puf) vn2Var.e;
        r4f.h(pufVar2);
        String str2 = pufVar2.k;
        if (str2 == null) {
            pufVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            pufVar2.b(4);
        }
    }

    @Override
    public final void m(aga agaVar, String str) {
        avf avfVar = new avf(new jl8(4));
        vn2 vn2Var = (vn2) this.a;
        vn2.L(vn2Var, avfVar);
        puf pufVar = (puf) vn2Var.e;
        r4f.h(pufVar);
        pufVar.a((se1) agaVar);
        puf pufVar2 = (puf) vn2Var.e;
        r4f.h(pufVar2);
        String str2 = pufVar2.k;
        if (str2 == null) {
            pufVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            pufVar2.b(4);
        }
    }
}
