package defpackage;

import android.text.TextUtils;
public final class raf implements uha {
    public Object a;

    @Override
    public final void a(nga ngaVar, int i) {
        boolean z;
        we1 we1Var = (we1) ngaVar;
        gm8 gm8Var = new gm8(9);
        gm8Var.b = Integer.valueOf(i);
        ao2 ao2Var = (ao2) this.a;
        if (((fkd) ao2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        gm8Var.c = Boolean.valueOf(z);
        ao2.L(ao2Var, new lvf(gm8Var));
        ao2Var.N();
    }

    @Override
    public final void b(nga ngaVar) {
        boolean z;
        we1 we1Var = (we1) ngaVar;
        gm8 gm8Var = new gm8(2);
        ao2 ao2Var = (ao2) this.a;
        if (((fkd) ao2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        gm8Var.c = Boolean.valueOf(z);
        ao2.L(ao2Var, new lvf(gm8Var));
        avf avfVar = (avf) ao2Var.e;
        f5f.h(avfVar);
        avfVar.a(we1Var);
        we1Var.l = (ykd) ao2Var.f;
    }

    @Override
    public final void d(nga ngaVar, int i) {
        gm8 gm8Var = new gm8(6);
        gm8Var.b = Integer.valueOf(i);
        lvf lvfVar = new lvf(gm8Var);
        ao2 ao2Var = (ao2) this.a;
        ao2.L(ao2Var, lvfVar);
        avf avfVar = (avf) ao2Var.e;
        f5f.h(avfVar);
        avfVar.a((we1) ngaVar);
    }

    @Override
    public final void e(nga ngaVar) {
        we1 we1Var = (we1) ngaVar;
    }

    @Override
    public final void i(nga ngaVar, boolean z) {
        lvf lvfVar = new lvf(new gm8(4));
        ao2 ao2Var = (ao2) this.a;
        ao2.L(ao2Var, lvfVar);
        avf avfVar = (avf) ao2Var.e;
        f5f.h(avfVar);
        avfVar.a((we1) ngaVar);
    }

    @Override
    public final void j(nga ngaVar, int i) {
        we1 we1Var = (we1) ngaVar;
        gm8 gm8Var = new gm8(8);
        gm8Var.b = Integer.valueOf(i);
        lvf lvfVar = new lvf(gm8Var);
        ao2 ao2Var = (ao2) this.a;
        ao2.L(ao2Var, lvfVar);
        ao2Var.N();
    }

    @Override
    public final void k(nga ngaVar, int i) {
        we1 we1Var = (we1) ngaVar;
        gm8 gm8Var = new gm8(5);
        gm8Var.b = Integer.valueOf(i);
        lvf lvfVar = new lvf(gm8Var);
        ao2 ao2Var = (ao2) this.a;
        ao2.L(ao2Var, lvfVar);
        ao2Var.N();
    }

    @Override
    public final void m(nga ngaVar, String str) {
        lvf lvfVar = new lvf(new gm8(7));
        ao2 ao2Var = (ao2) this.a;
        ao2.L(ao2Var, lvfVar);
        avf avfVar = (avf) ao2Var.e;
        f5f.h(avfVar);
        avfVar.a((we1) ngaVar);
        avf avfVar2 = (avf) ao2Var.e;
        f5f.h(avfVar2);
        String str2 = avfVar2.k;
        if (str2 == null) {
            avfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            avfVar2.b(4);
        }
    }

    @Override
    public final void o(nga ngaVar, String str) {
        lvf lvfVar = new lvf(new gm8(4));
        ao2 ao2Var = (ao2) this.a;
        ao2.L(ao2Var, lvfVar);
        avf avfVar = (avf) ao2Var.e;
        f5f.h(avfVar);
        avfVar.a((we1) ngaVar);
        avf avfVar2 = (avf) ao2Var.e;
        f5f.h(avfVar2);
        String str2 = avfVar2.k;
        if (str2 == null) {
            avfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            avfVar2.b(4);
        }
    }
}
