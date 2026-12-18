package defpackage;

import java.util.List;
public final class pc3 implements pb3 {
    public final rk4 a;
    public final kf8 b;
    public final q13 c;
    public int f;
    public h8b g;
    public final zpa i;
    public final zjd l;
    public final d99 d = new d99(new bc3(this, null, (byte) 0), (byte) 8);
    public final lw7 e = new lw7();
    public final uu6 h = new uu6((byte) 22);
    public final bzb j = new bzb(new ub3(this, (byte) 1));
    public final bzb k = new bzb(new ub3(this, (byte) 0));

    public pc3(rk4 rk4Var, List list, kf8 kf8Var, q13 q13Var) {
        this.a = rk4Var;
        this.b = kf8Var;
        this.c = q13Var;
        this.i = new zpa(this, list);
        this.l = new zjd(q13Var, new mc3(this, (byte) 0), new ok1(this, null, (byte) 5));
    }

    @Override
    public final Object a(l05 l05Var, w03 w03Var) {
        otc otcVar = (otc) w03Var.getContext().get(ipf.e);
        if (otcVar != null) {
            otcVar.a(this);
        }
        return lge.c(new otc(otcVar, this), new nk1(this, l05Var, null, (byte) 1), w03Var);
    }

    public final java.lang.Object b(defpackage.w03 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc3.b(w03):java.lang.Object");
    }

    public final c36 c() {
        return (c36) this.k.getValue();
    }

    public final java.lang.Object d(defpackage.if7 r10, defpackage.w03 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc3.d(if7, w03):java.lang.Object");
    }

    public final java.lang.Object e(defpackage.w03 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc3.e(w03):java.lang.Object");
    }

    public final java.lang.Object f(defpackage.w03 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc3.f(w03):java.lang.Object");
    }

    public final java.lang.Object g(boolean r10, defpackage.v03 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc3.g(boolean, v03):java.lang.Object");
    }

    @Override
    public final du4 getData() {
        return this.d;
    }

    public final java.lang.Object h(boolean r11, defpackage.w03 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc3.h(boolean, w03):java.lang.Object");
    }

    public final java.lang.Object i(java.lang.Object r10, boolean r11, defpackage.w03 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc3.i(java.lang.Object, boolean, w03):java.lang.Object");
    }
}
