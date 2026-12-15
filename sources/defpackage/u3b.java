package defpackage;
public final class u3b implements Runnable {
    public final byte a;
    public final a4b b;

    public u3b(a4b a4bVar, byte b) {
        this.a = b;
        this.b = a4bVar;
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
        a4b a4bVar = this.b;
        switch (b) {
            case 0:
                a4bVar.b();
                return;
            case 1:
                l4b l4bVar = a4bVar.a;
                if (!a4bVar.u) {
                    a4bVar.v = false;
                    if (a4bVar.o) {
                        boolean z15 = true;
                        a4bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - a4bVar.m)) / 1000.0f, 0.25f);
                        float f = a4bVar.n + min;
                        a4bVar.n = f;
                        w3b w3bVar = a4bVar.j;
                        if (f > bm.U1(0.1f, 1.0f, a4bVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = w3bVar.f(z, min);
                        w3b w3bVar2 = a4bVar.k;
                        if (a4bVar.n > bm.U1(0.1f, 1.0f, a4bVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = w3bVar2.f(z2, min);
                        float f4 = a4bVar.i.f(a4bVar.j.b(0.5f), min);
                        w3b w3bVar3 = a4bVar.h;
                        if (a4bVar.j.b(0.5f) && a4bVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = w3bVar3.f(z3, min);
                        a4bVar.m = currentTimeMillis;
                        if (a4bVar.j.c() && a4bVar.i.c() && a4bVar.h.c() && !a4bVar.p) {
                            a4bVar.p = true;
                            bm.f3(new u3b(a4bVar, (byte) 2));
                        }
                        if (a4bVar.j.c() && a4bVar.i.c() && a4bVar.h.b(0.25f) && !a4bVar.q) {
                            a4bVar.q = true;
                            bm.f3(new u3b(a4bVar, (byte) 3));
                        }
                        f4b f4bVar = a4bVar.b;
                        if (f4bVar != null) {
                            w3b w3bVar4 = a4bVar.h;
                            v3b v3bVar = w3bVar4.b;
                            float f6 = w3bVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            v3b v3bVar2 = w3bVar4.i;
                            if (v3bVar == v3bVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            v3b v3bVar3 = w3bVar4.c;
                            if (v3bVar3 == v3bVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            v3b v3bVar4 = w3bVar4.d;
                            float f8 = f6 + 1.0f;
                            if (v3bVar4 == v3bVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            f4bVar.a(v3bVar, f7, z12, v3bVar3, f6, z13, v3bVar4, f8, z14);
                        }
                        f4b f4bVar2 = a4bVar.c;
                        if (f4bVar2 != null) {
                            w3b w3bVar5 = a4bVar.i;
                            v3b v3bVar5 = w3bVar5.b;
                            float f9 = w3bVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            v3b v3bVar6 = w3bVar5.i;
                            if (v3bVar5 == v3bVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            v3b v3bVar7 = w3bVar5.c;
                            if (v3bVar7 == v3bVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            v3b v3bVar8 = w3bVar5.d;
                            float f11 = f9 + 1.0f;
                            if (v3bVar8 == v3bVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            f4bVar2.a(v3bVar5, f10, z9, v3bVar7, f9, z10, v3bVar8, f11, z11);
                        }
                        f4b f4bVar3 = a4bVar.d;
                        if (f4bVar3 != null) {
                            w3b w3bVar6 = a4bVar.k;
                            v3b v3bVar9 = w3bVar6.b;
                            float f12 = w3bVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            v3b v3bVar10 = w3bVar6.i;
                            if (v3bVar9 == v3bVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            v3b v3bVar11 = w3bVar6.c;
                            if (v3bVar11 == v3bVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            v3b v3bVar12 = w3bVar6.d;
                            float f14 = f12 + 1.0f;
                            if (v3bVar12 == v3bVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            f4bVar3.a(v3bVar9, f13, z6, v3bVar11, f12, z7, v3bVar12, f14, z8);
                        }
                        l4bVar.g(0, ((z3b) a4bVar.i.c).c, true);
                        d4b d4bVar = l4bVar.c;
                        w3b w3bVar7 = a4bVar.h;
                        v3b v3bVar13 = w3bVar7.b;
                        y3b y3bVar = (y3b) v3bVar13;
                        float f15 = w3bVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        v3b v3bVar14 = w3bVar7.i;
                        if (v3bVar13 == v3bVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        v3b v3bVar15 = w3bVar7.c;
                        y3b y3bVar2 = (y3b) v3bVar15;
                        if (v3bVar15 == v3bVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        v3b v3bVar16 = w3bVar7.d;
                        y3b y3bVar3 = (y3b) v3bVar16;
                        float f17 = f15 + 1.0f;
                        if (v3bVar16 != v3bVar14) {
                            z15 = false;
                        }
                        w3b w3bVar8 = a4bVar.j;
                        float f18 = w3bVar8.e - f2;
                        d4bVar.a = y3bVar;
                        d4bVar.b = y3bVar2;
                        d4bVar.c = y3bVar3;
                        d4bVar.d = f16;
                        d4bVar.e = f15;
                        d4bVar.f = f17;
                        d4bVar.h = z4;
                        d4bVar.n = z5;
                        d4bVar.r = z15;
                        d4bVar.s = (x3b) w3bVar8.b;
                        d4bVar.w = (x3b) w3bVar8.c;
                        d4bVar.x = (x3b) w3bVar8.d;
                        d4bVar.y = f18 - 1.0f;
                        d4bVar.E = f18;
                        d4bVar.F = f18 + 1.0f;
                        d4bVar.invalidate();
                        a4bVar.u = false;
                        a4bVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                a4bVar.o = false;
                a4bVar.a.c.c();
                x0b x0bVar = a4bVar.r;
                if (x0bVar != null) {
                    x0bVar.run();
                    return;
                }
                return;
            default:
                x0b x0bVar2 = a4bVar.s;
                if (x0bVar2 != null) {
                    x0bVar2.run();
                    return;
                }
                return;
        }
    }
}
