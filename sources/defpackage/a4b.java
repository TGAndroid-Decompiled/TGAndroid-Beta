package defpackage;
public final class a4b implements Runnable {
    public final byte a;
    public final g4b b;

    public a4b(g4b g4bVar, byte b) {
        this.a = b;
        this.b = g4bVar;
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
        g4b g4bVar = this.b;
        switch (b) {
            case 0:
                g4bVar.b();
                return;
            case 1:
                r4b r4bVar = g4bVar.a;
                if (!g4bVar.u) {
                    g4bVar.v = false;
                    if (g4bVar.o) {
                        boolean z15 = true;
                        g4bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - g4bVar.m)) / 1000.0f, 0.25f);
                        float f = g4bVar.n + min;
                        g4bVar.n = f;
                        c4b c4bVar = g4bVar.j;
                        if (f > bm.U1(0.1f, 1.0f, g4bVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = c4bVar.f(z, min);
                        c4b c4bVar2 = g4bVar.k;
                        if (g4bVar.n > bm.U1(0.1f, 1.0f, g4bVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = c4bVar2.f(z2, min);
                        float f4 = g4bVar.i.f(g4bVar.j.b(0.5f), min);
                        c4b c4bVar3 = g4bVar.h;
                        if (g4bVar.j.b(0.5f) && g4bVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = c4bVar3.f(z3, min);
                        g4bVar.m = currentTimeMillis;
                        if (g4bVar.j.c() && g4bVar.i.c() && g4bVar.h.c() && !g4bVar.p) {
                            g4bVar.p = true;
                            bm.f3(new a4b(g4bVar, (byte) 2));
                        }
                        if (g4bVar.j.c() && g4bVar.i.c() && g4bVar.h.b(0.25f) && !g4bVar.q) {
                            g4bVar.q = true;
                            bm.f3(new a4b(g4bVar, (byte) 3));
                        }
                        l4b l4bVar = g4bVar.b;
                        if (l4bVar != null) {
                            c4b c4bVar4 = g4bVar.h;
                            b4b b4bVar = c4bVar4.b;
                            float f6 = c4bVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            b4b b4bVar2 = c4bVar4.i;
                            if (b4bVar == b4bVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            b4b b4bVar3 = c4bVar4.c;
                            if (b4bVar3 == b4bVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            b4b b4bVar4 = c4bVar4.d;
                            float f8 = f6 + 1.0f;
                            if (b4bVar4 == b4bVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            l4bVar.a(b4bVar, f7, z12, b4bVar3, f6, z13, b4bVar4, f8, z14);
                        }
                        l4b l4bVar2 = g4bVar.c;
                        if (l4bVar2 != null) {
                            c4b c4bVar5 = g4bVar.i;
                            b4b b4bVar5 = c4bVar5.b;
                            float f9 = c4bVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            b4b b4bVar6 = c4bVar5.i;
                            if (b4bVar5 == b4bVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            b4b b4bVar7 = c4bVar5.c;
                            if (b4bVar7 == b4bVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            b4b b4bVar8 = c4bVar5.d;
                            float f11 = f9 + 1.0f;
                            if (b4bVar8 == b4bVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            l4bVar2.a(b4bVar5, f10, z9, b4bVar7, f9, z10, b4bVar8, f11, z11);
                        }
                        l4b l4bVar3 = g4bVar.d;
                        if (l4bVar3 != null) {
                            c4b c4bVar6 = g4bVar.k;
                            b4b b4bVar9 = c4bVar6.b;
                            float f12 = c4bVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            b4b b4bVar10 = c4bVar6.i;
                            if (b4bVar9 == b4bVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            b4b b4bVar11 = c4bVar6.c;
                            if (b4bVar11 == b4bVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            b4b b4bVar12 = c4bVar6.d;
                            float f14 = f12 + 1.0f;
                            if (b4bVar12 == b4bVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            l4bVar3.a(b4bVar9, f13, z6, b4bVar11, f12, z7, b4bVar12, f14, z8);
                        }
                        r4bVar.g(0, ((f4b) g4bVar.i.c).c, true);
                        j4b j4bVar = r4bVar.c;
                        c4b c4bVar7 = g4bVar.h;
                        b4b b4bVar13 = c4bVar7.b;
                        e4b e4bVar = (e4b) b4bVar13;
                        float f15 = c4bVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        b4b b4bVar14 = c4bVar7.i;
                        if (b4bVar13 == b4bVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        b4b b4bVar15 = c4bVar7.c;
                        e4b e4bVar2 = (e4b) b4bVar15;
                        if (b4bVar15 == b4bVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        b4b b4bVar16 = c4bVar7.d;
                        e4b e4bVar3 = (e4b) b4bVar16;
                        float f17 = f15 + 1.0f;
                        if (b4bVar16 != b4bVar14) {
                            z15 = false;
                        }
                        c4b c4bVar8 = g4bVar.j;
                        float f18 = c4bVar8.e - f2;
                        j4bVar.a = e4bVar;
                        j4bVar.b = e4bVar2;
                        j4bVar.c = e4bVar3;
                        j4bVar.d = f16;
                        j4bVar.e = f15;
                        j4bVar.f = f17;
                        j4bVar.h = z4;
                        j4bVar.n = z5;
                        j4bVar.r = z15;
                        j4bVar.s = (d4b) c4bVar8.b;
                        j4bVar.w = (d4b) c4bVar8.c;
                        j4bVar.x = (d4b) c4bVar8.d;
                        j4bVar.y = f18 - 1.0f;
                        j4bVar.E = f18;
                        j4bVar.F = f18 + 1.0f;
                        j4bVar.invalidate();
                        g4bVar.u = false;
                        g4bVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                g4bVar.o = false;
                g4bVar.a.c.c();
                d1b d1bVar = g4bVar.r;
                if (d1bVar != null) {
                    d1bVar.run();
                    return;
                }
                return;
            default:
                d1b d1bVar2 = g4bVar.s;
                if (d1bVar2 != null) {
                    d1bVar2.run();
                    return;
                }
                return;
        }
    }
}
