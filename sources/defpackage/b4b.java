package defpackage;
public final class b4b implements Runnable {
    public final byte a;
    public final h4b b;

    public b4b(h4b h4bVar, byte b) {
        this.a = b;
        this.b = h4bVar;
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
        h4b h4bVar = this.b;
        switch (b) {
            case 0:
                h4bVar.b();
                return;
            case 1:
                r4b r4bVar = h4bVar.a;
                if (!h4bVar.u) {
                    h4bVar.v = false;
                    if (h4bVar.o) {
                        boolean z15 = true;
                        h4bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - h4bVar.m)) / 1000.0f, 0.25f);
                        float f = h4bVar.n + min;
                        h4bVar.n = f;
                        d4b d4bVar = h4bVar.j;
                        if (f > nm.V1(0.1f, 1.0f, h4bVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = d4bVar.f(z, min);
                        d4b d4bVar2 = h4bVar.k;
                        if (h4bVar.n > nm.V1(0.1f, 1.0f, h4bVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = d4bVar2.f(z2, min);
                        float f4 = h4bVar.i.f(h4bVar.j.b(0.5f), min);
                        d4b d4bVar3 = h4bVar.h;
                        if (h4bVar.j.b(0.5f) && h4bVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = d4bVar3.f(z3, min);
                        h4bVar.m = currentTimeMillis;
                        if (h4bVar.j.c() && h4bVar.i.c() && h4bVar.h.c() && !h4bVar.p) {
                            h4bVar.p = true;
                            nm.h3(new b4b(h4bVar, (byte) 2));
                        }
                        if (h4bVar.j.c() && h4bVar.i.c() && h4bVar.h.b(0.25f) && !h4bVar.q) {
                            h4bVar.q = true;
                            nm.h3(new b4b(h4bVar, (byte) 3));
                        }
                        m4b m4bVar = h4bVar.b;
                        if (m4bVar != null) {
                            d4b d4bVar4 = h4bVar.h;
                            c4b c4bVar = d4bVar4.b;
                            float f6 = d4bVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            c4b c4bVar2 = d4bVar4.i;
                            if (c4bVar == c4bVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            c4b c4bVar3 = d4bVar4.c;
                            if (c4bVar3 == c4bVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            c4b c4bVar4 = d4bVar4.d;
                            float f8 = f6 + 1.0f;
                            if (c4bVar4 == c4bVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            m4bVar.a(c4bVar, f7, z12, c4bVar3, f6, z13, c4bVar4, f8, z14);
                        }
                        m4b m4bVar2 = h4bVar.c;
                        if (m4bVar2 != null) {
                            d4b d4bVar5 = h4bVar.i;
                            c4b c4bVar5 = d4bVar5.b;
                            float f9 = d4bVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            c4b c4bVar6 = d4bVar5.i;
                            if (c4bVar5 == c4bVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            c4b c4bVar7 = d4bVar5.c;
                            if (c4bVar7 == c4bVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            c4b c4bVar8 = d4bVar5.d;
                            float f11 = f9 + 1.0f;
                            if (c4bVar8 == c4bVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            m4bVar2.a(c4bVar5, f10, z9, c4bVar7, f9, z10, c4bVar8, f11, z11);
                        }
                        m4b m4bVar3 = h4bVar.d;
                        if (m4bVar3 != null) {
                            d4b d4bVar6 = h4bVar.k;
                            c4b c4bVar9 = d4bVar6.b;
                            float f12 = d4bVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            c4b c4bVar10 = d4bVar6.i;
                            if (c4bVar9 == c4bVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            c4b c4bVar11 = d4bVar6.c;
                            if (c4bVar11 == c4bVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            c4b c4bVar12 = d4bVar6.d;
                            float f14 = f12 + 1.0f;
                            if (c4bVar12 == c4bVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            m4bVar3.a(c4bVar9, f13, z6, c4bVar11, f12, z7, c4bVar12, f14, z8);
                        }
                        r4bVar.g(0, ((g4b) h4bVar.i.c).c, true);
                        k4b k4bVar = r4bVar.c;
                        d4b d4bVar7 = h4bVar.h;
                        c4b c4bVar13 = d4bVar7.b;
                        f4b f4bVar = (f4b) c4bVar13;
                        float f15 = d4bVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        c4b c4bVar14 = d4bVar7.i;
                        if (c4bVar13 == c4bVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        c4b c4bVar15 = d4bVar7.c;
                        f4b f4bVar2 = (f4b) c4bVar15;
                        if (c4bVar15 == c4bVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        c4b c4bVar16 = d4bVar7.d;
                        f4b f4bVar3 = (f4b) c4bVar16;
                        float f17 = f15 + 1.0f;
                        if (c4bVar16 != c4bVar14) {
                            z15 = false;
                        }
                        d4b d4bVar8 = h4bVar.j;
                        float f18 = d4bVar8.e - f2;
                        k4bVar.a = f4bVar;
                        k4bVar.b = f4bVar2;
                        k4bVar.c = f4bVar3;
                        k4bVar.d = f16;
                        k4bVar.e = f15;
                        k4bVar.f = f17;
                        k4bVar.h = z4;
                        k4bVar.n = z5;
                        k4bVar.r = z15;
                        k4bVar.s = (e4b) d4bVar8.b;
                        k4bVar.w = (e4b) d4bVar8.c;
                        k4bVar.x = (e4b) d4bVar8.d;
                        k4bVar.y = f18 - 1.0f;
                        k4bVar.H = f18;
                        k4bVar.I = f18 + 1.0f;
                        k4bVar.invalidate();
                        h4bVar.u = false;
                        h4bVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                h4bVar.o = false;
                h4bVar.a.c.c();
                f1b f1bVar = h4bVar.r;
                if (f1bVar != null) {
                    f1bVar.run();
                    return;
                }
                return;
            default:
                f1b f1bVar2 = h4bVar.s;
                if (f1bVar2 != null) {
                    f1bVar2.run();
                    return;
                }
                return;
        }
    }
}
