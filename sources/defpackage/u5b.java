package defpackage;
public final class u5b implements Runnable {
    public final byte a;
    public final a6b b;

    public u5b(a6b a6bVar, byte b) {
        this.a = b;
        this.b = a6bVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        byte b = this.a;
        a6b a6bVar = this.b;
        switch (b) {
            case 0:
                a6bVar.b();
                return;
            case 1:
                k6b k6bVar = a6bVar.a;
                if (!a6bVar.u) {
                    a6bVar.v = false;
                    if (a6bVar.o) {
                        boolean z15 = true;
                        a6bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - a6bVar.m)) / 1000.0f, 0.25f);
                        float f = a6bVar.n + min;
                        a6bVar.n = f;
                        w5b w5bVar = a6bVar.j;
                        if (f > bm.V1(0.1f, 1.0f, a6bVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = w5bVar.f(z, min);
                        w5b w5bVar2 = a6bVar.k;
                        if (a6bVar.n > bm.V1(0.1f, 1.0f, a6bVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = w5bVar2.f(z2, min);
                        float f4 = a6bVar.i.f(a6bVar.j.b(0.5f), min);
                        w5b w5bVar3 = a6bVar.h;
                        if (a6bVar.j.b(0.5f) && a6bVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = w5bVar3.f(z3, min);
                        a6bVar.m = currentTimeMillis;
                        if (a6bVar.j.c() && a6bVar.i.c() && a6bVar.h.c() && !a6bVar.p) {
                            a6bVar.p = true;
                            bm.g3(new u5b(a6bVar, (byte) 2));
                        }
                        if (a6bVar.j.c() && a6bVar.i.c() && a6bVar.h.b(0.25f) && !a6bVar.q) {
                            a6bVar.q = true;
                            bm.g3(new u5b(a6bVar, (byte) 3));
                        }
                        f6b f6bVar = a6bVar.b;
                        if (f6bVar != null) {
                            w5b w5bVar4 = a6bVar.h;
                            v5b v5bVar = w5bVar4.b;
                            float f6 = w5bVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            v5b v5bVar2 = w5bVar4.i;
                            if (v5bVar == v5bVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            v5b v5bVar3 = w5bVar4.c;
                            if (v5bVar3 == v5bVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            v5b v5bVar4 = w5bVar4.d;
                            float f8 = f6 + 1.0f;
                            if (v5bVar4 == v5bVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            f6bVar.a(v5bVar, f7, z12, v5bVar3, f6, z13, v5bVar4, f8, z14);
                        }
                        f6b f6bVar2 = a6bVar.c;
                        if (f6bVar2 != null) {
                            w5b w5bVar5 = a6bVar.i;
                            v5b v5bVar5 = w5bVar5.b;
                            float f9 = w5bVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            v5b v5bVar6 = w5bVar5.i;
                            if (v5bVar5 == v5bVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            v5b v5bVar7 = w5bVar5.c;
                            if (v5bVar7 == v5bVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            v5b v5bVar8 = w5bVar5.d;
                            float f11 = f9 + 1.0f;
                            if (v5bVar8 == v5bVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            f6bVar2.a(v5bVar5, f10, z9, v5bVar7, f9, z10, v5bVar8, f11, z11);
                        }
                        f6b f6bVar3 = a6bVar.d;
                        if (f6bVar3 != null) {
                            w5b w5bVar6 = a6bVar.k;
                            v5b v5bVar9 = w5bVar6.b;
                            float f12 = w5bVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            v5b v5bVar10 = w5bVar6.i;
                            if (v5bVar9 == v5bVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            v5b v5bVar11 = w5bVar6.c;
                            if (v5bVar11 == v5bVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            v5b v5bVar12 = w5bVar6.d;
                            float f14 = f12 + 1.0f;
                            if (v5bVar12 == v5bVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            f6bVar3.a(v5bVar9, f13, z6, v5bVar11, f12, z7, v5bVar12, f14, z8);
                        }
                        k6bVar.g(0, ((z5b) a6bVar.i.c).c, true);
                        d6b d6bVar = k6bVar.c;
                        w5b w5bVar7 = a6bVar.h;
                        v5b v5bVar13 = w5bVar7.b;
                        y5b y5bVar = (y5b) v5bVar13;
                        float f15 = w5bVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        v5b v5bVar14 = w5bVar7.i;
                        if (v5bVar13 == v5bVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        v5b v5bVar15 = w5bVar7.c;
                        y5b y5bVar2 = (y5b) v5bVar15;
                        if (v5bVar15 == v5bVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        v5b v5bVar16 = w5bVar7.d;
                        y5b y5bVar3 = (y5b) v5bVar16;
                        float f17 = f15 + 1.0f;
                        if (v5bVar16 != v5bVar14) {
                            z15 = false;
                        }
                        w5b w5bVar8 = a6bVar.j;
                        float f18 = w5bVar8.e - f2;
                        d6bVar.a = y5bVar;
                        d6bVar.b = y5bVar2;
                        d6bVar.c = y5bVar3;
                        d6bVar.d = f16;
                        d6bVar.e = f15;
                        d6bVar.f = f17;
                        d6bVar.h = z4;
                        d6bVar.n = z5;
                        d6bVar.r = z15;
                        d6bVar.s = (x5b) w5bVar8.b;
                        d6bVar.w = (x5b) w5bVar8.c;
                        d6bVar.x = (x5b) w5bVar8.d;
                        d6bVar.y = f18 - 1.0f;
                        d6bVar.E = f18;
                        d6bVar.F = f18 + 1.0f;
                        d6bVar.invalidate();
                        a6bVar.u = false;
                        a6bVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                a6bVar.o = false;
                a6bVar.a.c.c();
                y2b y2bVar = a6bVar.r;
                if (y2bVar != null) {
                    y2bVar.run();
                    return;
                }
                return;
            default:
                y2b y2bVar2 = a6bVar.s;
                if (y2bVar2 != null) {
                    y2bVar2.run();
                    return;
                }
                return;
        }
    }
}
