package defpackage;
public final class n2b implements Runnable {
    public final byte a;
    public final t2b b;

    public n2b(t2b t2bVar, byte b) {
        this.a = b;
        this.b = t2bVar;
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
        t2b t2bVar = this.b;
        switch (b) {
            case 0:
                t2bVar.b();
                return;
            case 1:
                d3b d3bVar = t2bVar.a;
                if (!t2bVar.u) {
                    t2bVar.v = false;
                    if (t2bVar.o) {
                        boolean z15 = true;
                        t2bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - t2bVar.m)) / 1000.0f, 0.25f);
                        float f = t2bVar.n + min;
                        t2bVar.n = f;
                        p2b p2bVar = t2bVar.j;
                        if (f > bm.U1(0.1f, 1.0f, t2bVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = p2bVar.f(z, min);
                        p2b p2bVar2 = t2bVar.k;
                        if (t2bVar.n > bm.U1(0.1f, 1.0f, t2bVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = p2bVar2.f(z2, min);
                        float f4 = t2bVar.i.f(t2bVar.j.b(0.5f), min);
                        p2b p2bVar3 = t2bVar.h;
                        if (t2bVar.j.b(0.5f) && t2bVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = p2bVar3.f(z3, min);
                        t2bVar.m = currentTimeMillis;
                        if (t2bVar.j.c() && t2bVar.i.c() && t2bVar.h.c() && !t2bVar.p) {
                            t2bVar.p = true;
                            bm.f3(new n2b(t2bVar, (byte) 2));
                        }
                        if (t2bVar.j.c() && t2bVar.i.c() && t2bVar.h.b(0.25f) && !t2bVar.q) {
                            t2bVar.q = true;
                            bm.f3(new n2b(t2bVar, (byte) 3));
                        }
                        y2b y2bVar = t2bVar.b;
                        if (y2bVar != null) {
                            p2b p2bVar4 = t2bVar.h;
                            o2b o2bVar = p2bVar4.b;
                            float f6 = p2bVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            o2b o2bVar2 = p2bVar4.i;
                            if (o2bVar == o2bVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            o2b o2bVar3 = p2bVar4.c;
                            if (o2bVar3 == o2bVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            o2b o2bVar4 = p2bVar4.d;
                            float f8 = f6 + 1.0f;
                            if (o2bVar4 == o2bVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            y2bVar.a(o2bVar, f7, z12, o2bVar3, f6, z13, o2bVar4, f8, z14);
                        }
                        y2b y2bVar2 = t2bVar.c;
                        if (y2bVar2 != null) {
                            p2b p2bVar5 = t2bVar.i;
                            o2b o2bVar5 = p2bVar5.b;
                            float f9 = p2bVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            o2b o2bVar6 = p2bVar5.i;
                            if (o2bVar5 == o2bVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            o2b o2bVar7 = p2bVar5.c;
                            if (o2bVar7 == o2bVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            o2b o2bVar8 = p2bVar5.d;
                            float f11 = f9 + 1.0f;
                            if (o2bVar8 == o2bVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            y2bVar2.a(o2bVar5, f10, z9, o2bVar7, f9, z10, o2bVar8, f11, z11);
                        }
                        y2b y2bVar3 = t2bVar.d;
                        if (y2bVar3 != null) {
                            p2b p2bVar6 = t2bVar.k;
                            o2b o2bVar9 = p2bVar6.b;
                            float f12 = p2bVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            o2b o2bVar10 = p2bVar6.i;
                            if (o2bVar9 == o2bVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            o2b o2bVar11 = p2bVar6.c;
                            if (o2bVar11 == o2bVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            o2b o2bVar12 = p2bVar6.d;
                            float f14 = f12 + 1.0f;
                            if (o2bVar12 == o2bVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            y2bVar3.a(o2bVar9, f13, z6, o2bVar11, f12, z7, o2bVar12, f14, z8);
                        }
                        d3bVar.g(0, ((s2b) t2bVar.i.c).c, true);
                        w2b w2bVar = d3bVar.c;
                        p2b p2bVar7 = t2bVar.h;
                        o2b o2bVar13 = p2bVar7.b;
                        r2b r2bVar = (r2b) o2bVar13;
                        float f15 = p2bVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        o2b o2bVar14 = p2bVar7.i;
                        if (o2bVar13 == o2bVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        o2b o2bVar15 = p2bVar7.c;
                        r2b r2bVar2 = (r2b) o2bVar15;
                        if (o2bVar15 == o2bVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        o2b o2bVar16 = p2bVar7.d;
                        r2b r2bVar3 = (r2b) o2bVar16;
                        float f17 = f15 + 1.0f;
                        if (o2bVar16 != o2bVar14) {
                            z15 = false;
                        }
                        p2b p2bVar8 = t2bVar.j;
                        float f18 = p2bVar8.e - f2;
                        w2bVar.a = r2bVar;
                        w2bVar.b = r2bVar2;
                        w2bVar.c = r2bVar3;
                        w2bVar.d = f16;
                        w2bVar.e = f15;
                        w2bVar.f = f17;
                        w2bVar.h = z4;
                        w2bVar.n = z5;
                        w2bVar.r = z15;
                        w2bVar.s = (q2b) p2bVar8.b;
                        w2bVar.w = (q2b) p2bVar8.c;
                        w2bVar.x = (q2b) p2bVar8.d;
                        w2bVar.y = f18 - 1.0f;
                        w2bVar.E = f18;
                        w2bVar.F = f18 + 1.0f;
                        w2bVar.invalidate();
                        t2bVar.u = false;
                        t2bVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                t2bVar.o = false;
                t2bVar.a.c.c();
                tza tzaVar = t2bVar.r;
                if (tzaVar != null) {
                    tzaVar.run();
                    return;
                }
                return;
            default:
                tza tzaVar2 = t2bVar.s;
                if (tzaVar2 != null) {
                    tzaVar2.run();
                    return;
                }
                return;
        }
    }
}
