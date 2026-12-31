package defpackage;

import java.util.List;
public final class a93 implements a83 {
    public final sf4 a;
    public final fx6 b;
    public final cy2 c;
    public int f;
    public xta g;
    public final r7g i;
    public final vjb j;
    public final vjb k;
    public final r7g l;
    public final fx6 d = new fx6(new m83(this, null, (byte) 0), (byte) 25);
    public final on7 e = new on7();
    public final b93 h = new b93((byte) 0);

    public a93(sf4 sf4Var, List list, fx6 fx6Var, cy2 cy2Var) {
        this.a = sf4Var;
        this.b = fx6Var;
        this.c = cy2Var;
        ?? obj = new Object();
        obj.d = this;
        obj.a = new on7();
        obj.b = eph.a();
        obj.c = zl2.k(list);
        this.i = obj;
        this.j = new vjb(new f83(this, (byte) 1));
        this.k = new vjb(new f83(this, (byte) 0));
        x83 x83Var = new x83(this, (byte) 0);
        gj1 gj1Var = new gj1(this, null, (byte) 5);
        ?? obj2 = new Object();
        obj2.a = cy2Var;
        obj2.b = gj1Var;
        obj2.c = cdh.a(Integer.MAX_VALUE, null, 6);
        obj2.d = new tq9((byte) 7);
        xy5 xy5Var = (xy5) cy2Var.c().get(fk7.c);
        if (xy5Var != null) {
            xy5Var.invokeOnCompletion(new om7(x83Var, obj2, (byte) 1));
        }
        this.l = obj2;
    }

    @Override
    public final Object a(vu4 vu4Var, ix2 ix2Var) {
        nhf nhfVar = (nhf) ix2Var.getContext().get(qci.e);
        if (nhfVar != null) {
            nhfVar.a(this);
        }
        return w4h.c(new nhf(nhfVar, this), new fj1(this, vu4Var, null, (byte) 1), ix2Var);
    }

    public final java.lang.Object b(defpackage.ix2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a93.b(ix2):java.lang.Object");
    }

    public final ev5 c() {
        return (ev5) this.k.getValue();
    }

    public final java.lang.Object d(defpackage.u67 r10, defpackage.ix2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a93.d(u67, ix2):java.lang.Object");
    }

    public final java.lang.Object e(defpackage.ix2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a93.e(ix2):java.lang.Object");
    }

    public final java.lang.Object f(defpackage.ix2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a93.f(ix2):java.lang.Object");
    }

    public final java.lang.Object g(boolean r10, defpackage.hx2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a93.g(boolean, hx2):java.lang.Object");
    }

    @Override
    public final to4 getData() {
        return this.d;
    }

    public final java.lang.Object h(boolean r11, defpackage.ix2 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a93.h(boolean, ix2):java.lang.Object");
    }

    public final java.lang.Object i(java.lang.Object r10, boolean r11, defpackage.ix2 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a93.i(java.lang.Object, boolean, ix2):java.lang.Object");
    }
}
