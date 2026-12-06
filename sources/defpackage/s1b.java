package defpackage;
public final class s1b implements Runnable {
    public final byte a;
    public final y1b b;

    public s1b(y1b y1bVar, byte b) {
        this.a = b;
        this.b = y1bVar;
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
        y1b y1bVar = this.b;
        switch (b) {
            case 0:
                y1bVar.b();
                return;
            case 1:
                i2b i2bVar = y1bVar.a;
                if (!y1bVar.u) {
                    y1bVar.v = false;
                    if (y1bVar.o) {
                        boolean z15 = true;
                        y1bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - y1bVar.m)) / 1000.0f, 0.25f);
                        float f = y1bVar.n + min;
                        y1bVar.n = f;
                        u1b u1bVar = y1bVar.j;
                        if (f > ul.T1(0.1f, 1.0f, y1bVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = u1bVar.f(z, min);
                        u1b u1bVar2 = y1bVar.k;
                        if (y1bVar.n > ul.T1(0.1f, 1.0f, y1bVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = u1bVar2.f(z2, min);
                        float f4 = y1bVar.i.f(y1bVar.j.b(0.5f), min);
                        u1b u1bVar3 = y1bVar.h;
                        if (y1bVar.j.b(0.5f) && y1bVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = u1bVar3.f(z3, min);
                        y1bVar.m = currentTimeMillis;
                        if (y1bVar.j.c() && y1bVar.i.c() && y1bVar.h.c() && !y1bVar.p) {
                            y1bVar.p = true;
                            ul.e3(new s1b(y1bVar, (byte) 2));
                        }
                        if (y1bVar.j.c() && y1bVar.i.c() && y1bVar.h.b(0.25f) && !y1bVar.q) {
                            y1bVar.q = true;
                            ul.e3(new s1b(y1bVar, (byte) 3));
                        }
                        d2b d2bVar = y1bVar.b;
                        if (d2bVar != null) {
                            u1b u1bVar4 = y1bVar.h;
                            t1b t1bVar = u1bVar4.b;
                            float f6 = u1bVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            t1b t1bVar2 = u1bVar4.i;
                            if (t1bVar == t1bVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            t1b t1bVar3 = u1bVar4.c;
                            if (t1bVar3 == t1bVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            t1b t1bVar4 = u1bVar4.d;
                            float f8 = f6 + 1.0f;
                            if (t1bVar4 == t1bVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            d2bVar.a(t1bVar, f7, z12, t1bVar3, f6, z13, t1bVar4, f8, z14);
                        }
                        d2b d2bVar2 = y1bVar.c;
                        if (d2bVar2 != null) {
                            u1b u1bVar5 = y1bVar.i;
                            t1b t1bVar5 = u1bVar5.b;
                            float f9 = u1bVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            t1b t1bVar6 = u1bVar5.i;
                            if (t1bVar5 == t1bVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            t1b t1bVar7 = u1bVar5.c;
                            if (t1bVar7 == t1bVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            t1b t1bVar8 = u1bVar5.d;
                            float f11 = f9 + 1.0f;
                            if (t1bVar8 == t1bVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            d2bVar2.a(t1bVar5, f10, z9, t1bVar7, f9, z10, t1bVar8, f11, z11);
                        }
                        d2b d2bVar3 = y1bVar.d;
                        if (d2bVar3 != null) {
                            u1b u1bVar6 = y1bVar.k;
                            t1b t1bVar9 = u1bVar6.b;
                            float f12 = u1bVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            t1b t1bVar10 = u1bVar6.i;
                            if (t1bVar9 == t1bVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            t1b t1bVar11 = u1bVar6.c;
                            if (t1bVar11 == t1bVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            t1b t1bVar12 = u1bVar6.d;
                            float f14 = f12 + 1.0f;
                            if (t1bVar12 == t1bVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            d2bVar3.a(t1bVar9, f13, z6, t1bVar11, f12, z7, t1bVar12, f14, z8);
                        }
                        i2bVar.g(0, ((x1b) y1bVar.i.c).c, true);
                        b2b b2bVar = i2bVar.c;
                        u1b u1bVar7 = y1bVar.h;
                        t1b t1bVar13 = u1bVar7.b;
                        w1b w1bVar = (w1b) t1bVar13;
                        float f15 = u1bVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        t1b t1bVar14 = u1bVar7.i;
                        if (t1bVar13 == t1bVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        t1b t1bVar15 = u1bVar7.c;
                        w1b w1bVar2 = (w1b) t1bVar15;
                        if (t1bVar15 == t1bVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        t1b t1bVar16 = u1bVar7.d;
                        w1b w1bVar3 = (w1b) t1bVar16;
                        float f17 = f15 + 1.0f;
                        if (t1bVar16 != t1bVar14) {
                            z15 = false;
                        }
                        u1b u1bVar8 = y1bVar.j;
                        float f18 = u1bVar8.e - f2;
                        b2bVar.a = w1bVar;
                        b2bVar.b = w1bVar2;
                        b2bVar.c = w1bVar3;
                        b2bVar.d = f16;
                        b2bVar.e = f15;
                        b2bVar.f = f17;
                        b2bVar.h = z4;
                        b2bVar.n = z5;
                        b2bVar.r = z15;
                        b2bVar.s = (v1b) u1bVar8.b;
                        b2bVar.w = (v1b) u1bVar8.c;
                        b2bVar.x = (v1b) u1bVar8.d;
                        b2bVar.y = f18 - 1.0f;
                        b2bVar.E = f18;
                        b2bVar.F = f18 + 1.0f;
                        b2bVar.invalidate();
                        y1bVar.u = false;
                        y1bVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                y1bVar.o = false;
                y1bVar.a.c.c();
                yya yyaVar = y1bVar.r;
                if (yyaVar != null) {
                    yyaVar.run();
                    return;
                }
                return;
            default:
                yya yyaVar2 = y1bVar.s;
                if (yyaVar2 != null) {
                    yyaVar2.run();
                    return;
                }
                return;
        }
    }
}
