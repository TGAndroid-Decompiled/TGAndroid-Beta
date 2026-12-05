package defpackage;
public final class j1b implements Runnable {
    public final byte a;
    public final p1b b;

    public j1b(p1b p1bVar, byte b) {
        this.a = b;
        this.b = p1bVar;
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
        p1b p1bVar = this.b;
        switch (b) {
            case 0:
                p1bVar.b();
                return;
            case 1:
                z1b z1bVar = p1bVar.a;
                if (!p1bVar.u) {
                    p1bVar.v = false;
                    if (p1bVar.o) {
                        boolean z15 = true;
                        p1bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - p1bVar.m)) / 1000.0f, 0.25f);
                        float f = p1bVar.n + min;
                        p1bVar.n = f;
                        l1b l1bVar = p1bVar.j;
                        if (f > pl.T1(0.1f, 1.0f, p1bVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = l1bVar.f(z, min);
                        l1b l1bVar2 = p1bVar.k;
                        if (p1bVar.n > pl.T1(0.1f, 1.0f, p1bVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = l1bVar2.f(z2, min);
                        float f4 = p1bVar.i.f(p1bVar.j.b(0.5f), min);
                        l1b l1bVar3 = p1bVar.h;
                        if (p1bVar.j.b(0.5f) && p1bVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = l1bVar3.f(z3, min);
                        p1bVar.m = currentTimeMillis;
                        if (p1bVar.j.c() && p1bVar.i.c() && p1bVar.h.c() && !p1bVar.p) {
                            p1bVar.p = true;
                            pl.e3(new j1b(p1bVar, (byte) 2));
                        }
                        if (p1bVar.j.c() && p1bVar.i.c() && p1bVar.h.b(0.25f) && !p1bVar.q) {
                            p1bVar.q = true;
                            pl.e3(new j1b(p1bVar, (byte) 3));
                        }
                        u1b u1bVar = p1bVar.b;
                        if (u1bVar != null) {
                            l1b l1bVar4 = p1bVar.h;
                            k1b k1bVar = l1bVar4.b;
                            float f6 = l1bVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            k1b k1bVar2 = l1bVar4.i;
                            if (k1bVar == k1bVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            k1b k1bVar3 = l1bVar4.c;
                            if (k1bVar3 == k1bVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            k1b k1bVar4 = l1bVar4.d;
                            float f8 = f6 + 1.0f;
                            if (k1bVar4 == k1bVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            u1bVar.a(k1bVar, f7, z12, k1bVar3, f6, z13, k1bVar4, f8, z14);
                        }
                        u1b u1bVar2 = p1bVar.c;
                        if (u1bVar2 != null) {
                            l1b l1bVar5 = p1bVar.i;
                            k1b k1bVar5 = l1bVar5.b;
                            float f9 = l1bVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            k1b k1bVar6 = l1bVar5.i;
                            if (k1bVar5 == k1bVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            k1b k1bVar7 = l1bVar5.c;
                            if (k1bVar7 == k1bVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            k1b k1bVar8 = l1bVar5.d;
                            float f11 = f9 + 1.0f;
                            if (k1bVar8 == k1bVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            u1bVar2.a(k1bVar5, f10, z9, k1bVar7, f9, z10, k1bVar8, f11, z11);
                        }
                        u1b u1bVar3 = p1bVar.d;
                        if (u1bVar3 != null) {
                            l1b l1bVar6 = p1bVar.k;
                            k1b k1bVar9 = l1bVar6.b;
                            float f12 = l1bVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            k1b k1bVar10 = l1bVar6.i;
                            if (k1bVar9 == k1bVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            k1b k1bVar11 = l1bVar6.c;
                            if (k1bVar11 == k1bVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            k1b k1bVar12 = l1bVar6.d;
                            float f14 = f12 + 1.0f;
                            if (k1bVar12 == k1bVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            u1bVar3.a(k1bVar9, f13, z6, k1bVar11, f12, z7, k1bVar12, f14, z8);
                        }
                        z1bVar.g(0, ((o1b) p1bVar.i.c).c, true);
                        s1b s1bVar = z1bVar.c;
                        l1b l1bVar7 = p1bVar.h;
                        k1b k1bVar13 = l1bVar7.b;
                        n1b n1bVar = (n1b) k1bVar13;
                        float f15 = l1bVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        k1b k1bVar14 = l1bVar7.i;
                        if (k1bVar13 == k1bVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        k1b k1bVar15 = l1bVar7.c;
                        n1b n1bVar2 = (n1b) k1bVar15;
                        if (k1bVar15 == k1bVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        k1b k1bVar16 = l1bVar7.d;
                        n1b n1bVar3 = (n1b) k1bVar16;
                        float f17 = f15 + 1.0f;
                        if (k1bVar16 != k1bVar14) {
                            z15 = false;
                        }
                        l1b l1bVar8 = p1bVar.j;
                        float f18 = l1bVar8.e - f2;
                        s1bVar.a = n1bVar;
                        s1bVar.b = n1bVar2;
                        s1bVar.c = n1bVar3;
                        s1bVar.d = f16;
                        s1bVar.e = f15;
                        s1bVar.f = f17;
                        s1bVar.h = z4;
                        s1bVar.n = z5;
                        s1bVar.r = z15;
                        s1bVar.s = (m1b) l1bVar8.b;
                        s1bVar.w = (m1b) l1bVar8.c;
                        s1bVar.x = (m1b) l1bVar8.d;
                        s1bVar.y = f18 - 1.0f;
                        s1bVar.E = f18;
                        s1bVar.F = f18 + 1.0f;
                        s1bVar.invalidate();
                        p1bVar.u = false;
                        p1bVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                p1bVar.o = false;
                p1bVar.a.c.c();
                pya pyaVar = p1bVar.r;
                if (pyaVar != null) {
                    pyaVar.run();
                    return;
                }
                return;
            default:
                pya pyaVar2 = p1bVar.s;
                if (pyaVar2 != null) {
                    pyaVar2.run();
                    return;
                }
                return;
        }
    }
}
