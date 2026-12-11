package defpackage;
public final class i2b implements Runnable {
    public final byte a;
    public final o2b b;

    public i2b(o2b o2bVar, byte b) {
        this.a = b;
        this.b = o2bVar;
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
        o2b o2bVar = this.b;
        switch (b) {
            case 0:
                o2bVar.b();
                return;
            case 1:
                z2b z2bVar = o2bVar.a;
                if (!o2bVar.u) {
                    o2bVar.v = false;
                    if (o2bVar.o) {
                        boolean z15 = true;
                        o2bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - o2bVar.m)) / 1000.0f, 0.25f);
                        float f = o2bVar.n + min;
                        o2bVar.n = f;
                        k2b k2bVar = o2bVar.j;
                        if (f > am.U1(0.1f, 1.0f, o2bVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = k2bVar.f(z, min);
                        k2b k2bVar2 = o2bVar.k;
                        if (o2bVar.n > am.U1(0.1f, 1.0f, o2bVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = k2bVar2.f(z2, min);
                        float f4 = o2bVar.i.f(o2bVar.j.b(0.5f), min);
                        k2b k2bVar3 = o2bVar.h;
                        if (o2bVar.j.b(0.5f) && o2bVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = k2bVar3.f(z3, min);
                        o2bVar.m = currentTimeMillis;
                        if (o2bVar.j.c() && o2bVar.i.c() && o2bVar.h.c() && !o2bVar.p) {
                            o2bVar.p = true;
                            am.f3(new i2b(o2bVar, (byte) 2));
                        }
                        if (o2bVar.j.c() && o2bVar.i.c() && o2bVar.h.b(0.25f) && !o2bVar.q) {
                            o2bVar.q = true;
                            am.f3(new i2b(o2bVar, (byte) 3));
                        }
                        t2b t2bVar = o2bVar.b;
                        if (t2bVar != null) {
                            k2b k2bVar4 = o2bVar.h;
                            j2b j2bVar = k2bVar4.b;
                            float f6 = k2bVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            j2b j2bVar2 = k2bVar4.i;
                            if (j2bVar == j2bVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            j2b j2bVar3 = k2bVar4.c;
                            if (j2bVar3 == j2bVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            j2b j2bVar4 = k2bVar4.d;
                            float f8 = f6 + 1.0f;
                            if (j2bVar4 == j2bVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            t2bVar.a(j2bVar, f7, z12, j2bVar3, f6, z13, j2bVar4, f8, z14);
                        }
                        t2b t2bVar2 = o2bVar.c;
                        if (t2bVar2 != null) {
                            k2b k2bVar5 = o2bVar.i;
                            j2b j2bVar5 = k2bVar5.b;
                            float f9 = k2bVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            j2b j2bVar6 = k2bVar5.i;
                            if (j2bVar5 == j2bVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            j2b j2bVar7 = k2bVar5.c;
                            if (j2bVar7 == j2bVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            j2b j2bVar8 = k2bVar5.d;
                            float f11 = f9 + 1.0f;
                            if (j2bVar8 == j2bVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            t2bVar2.a(j2bVar5, f10, z9, j2bVar7, f9, z10, j2bVar8, f11, z11);
                        }
                        t2b t2bVar3 = o2bVar.d;
                        if (t2bVar3 != null) {
                            k2b k2bVar6 = o2bVar.k;
                            j2b j2bVar9 = k2bVar6.b;
                            float f12 = k2bVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            j2b j2bVar10 = k2bVar6.i;
                            if (j2bVar9 == j2bVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            j2b j2bVar11 = k2bVar6.c;
                            if (j2bVar11 == j2bVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            j2b j2bVar12 = k2bVar6.d;
                            float f14 = f12 + 1.0f;
                            if (j2bVar12 == j2bVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            t2bVar3.a(j2bVar9, f13, z6, j2bVar11, f12, z7, j2bVar12, f14, z8);
                        }
                        z2bVar.g(0, ((n2b) o2bVar.i.c).c, true);
                        r2b r2bVar = z2bVar.c;
                        k2b k2bVar7 = o2bVar.h;
                        j2b j2bVar13 = k2bVar7.b;
                        m2b m2bVar = (m2b) j2bVar13;
                        float f15 = k2bVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        j2b j2bVar14 = k2bVar7.i;
                        if (j2bVar13 == j2bVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        j2b j2bVar15 = k2bVar7.c;
                        m2b m2bVar2 = (m2b) j2bVar15;
                        if (j2bVar15 == j2bVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        j2b j2bVar16 = k2bVar7.d;
                        m2b m2bVar3 = (m2b) j2bVar16;
                        float f17 = f15 + 1.0f;
                        if (j2bVar16 != j2bVar14) {
                            z15 = false;
                        }
                        k2b k2bVar8 = o2bVar.j;
                        float f18 = k2bVar8.e - f2;
                        r2bVar.a = m2bVar;
                        r2bVar.b = m2bVar2;
                        r2bVar.c = m2bVar3;
                        r2bVar.d = f16;
                        r2bVar.e = f15;
                        r2bVar.f = f17;
                        r2bVar.h = z4;
                        r2bVar.n = z5;
                        r2bVar.r = z15;
                        r2bVar.s = (l2b) k2bVar8.b;
                        r2bVar.w = (l2b) k2bVar8.c;
                        r2bVar.x = (l2b) k2bVar8.d;
                        r2bVar.y = f18 - 1.0f;
                        r2bVar.E = f18;
                        r2bVar.F = f18 + 1.0f;
                        r2bVar.invalidate();
                        o2bVar.u = false;
                        o2bVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                o2bVar.o = false;
                o2bVar.a.c.c();
                nza nzaVar = o2bVar.r;
                if (nzaVar != null) {
                    nzaVar.run();
                    return;
                }
                return;
            default:
                nza nzaVar2 = o2bVar.s;
                if (nzaVar2 != null) {
                    nzaVar2.run();
                    return;
                }
                return;
        }
    }
}
