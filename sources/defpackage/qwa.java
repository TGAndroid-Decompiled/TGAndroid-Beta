package defpackage;
public final class qwa implements Runnable {
    public final byte a;
    public final wwa b;

    public qwa(wwa wwaVar, byte b) {
        this.a = b;
        this.b = wwaVar;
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
        wwa wwaVar = this.b;
        switch (b) {
            case 0:
                wwaVar.b();
                return;
            case 1:
                gxa gxaVar = wwaVar.a;
                if (!wwaVar.u) {
                    wwaVar.v = false;
                    if (wwaVar.o) {
                        boolean z15 = true;
                        wwaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - wwaVar.m)) / 1000.0f, 0.25f);
                        float f = wwaVar.n + min;
                        wwaVar.n = f;
                        swa swaVar = wwaVar.j;
                        if (f > gl.S1(0.1f, 1.0f, wwaVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = swaVar.f(z, min);
                        swa swaVar2 = wwaVar.k;
                        if (wwaVar.n > gl.S1(0.1f, 1.0f, wwaVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = swaVar2.f(z2, min);
                        float f4 = wwaVar.i.f(wwaVar.j.b(0.5f), min);
                        swa swaVar3 = wwaVar.h;
                        if (wwaVar.j.b(0.5f) && wwaVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = swaVar3.f(z3, min);
                        wwaVar.m = currentTimeMillis;
                        if (wwaVar.j.c() && wwaVar.i.c() && wwaVar.h.c() && !wwaVar.p) {
                            wwaVar.p = true;
                            gl.d3(new qwa(wwaVar, (byte) 2));
                        }
                        if (wwaVar.j.c() && wwaVar.i.c() && wwaVar.h.b(0.25f) && !wwaVar.q) {
                            wwaVar.q = true;
                            gl.d3(new qwa(wwaVar, (byte) 3));
                        }
                        bxa bxaVar = wwaVar.b;
                        if (bxaVar != null) {
                            swa swaVar4 = wwaVar.h;
                            rwa rwaVar = swaVar4.b;
                            float f6 = swaVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            rwa rwaVar2 = swaVar4.i;
                            if (rwaVar == rwaVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            rwa rwaVar3 = swaVar4.c;
                            if (rwaVar3 == rwaVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            rwa rwaVar4 = swaVar4.d;
                            float f8 = f6 + 1.0f;
                            if (rwaVar4 == rwaVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            bxaVar.a(rwaVar, f7, z12, rwaVar3, f6, z13, rwaVar4, f8, z14);
                        }
                        bxa bxaVar2 = wwaVar.c;
                        if (bxaVar2 != null) {
                            swa swaVar5 = wwaVar.i;
                            rwa rwaVar5 = swaVar5.b;
                            float f9 = swaVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            rwa rwaVar6 = swaVar5.i;
                            if (rwaVar5 == rwaVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            rwa rwaVar7 = swaVar5.c;
                            if (rwaVar7 == rwaVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            rwa rwaVar8 = swaVar5.d;
                            float f11 = f9 + 1.0f;
                            if (rwaVar8 == rwaVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            bxaVar2.a(rwaVar5, f10, z9, rwaVar7, f9, z10, rwaVar8, f11, z11);
                        }
                        bxa bxaVar3 = wwaVar.d;
                        if (bxaVar3 != null) {
                            swa swaVar6 = wwaVar.k;
                            rwa rwaVar9 = swaVar6.b;
                            float f12 = swaVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            rwa rwaVar10 = swaVar6.i;
                            if (rwaVar9 == rwaVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            rwa rwaVar11 = swaVar6.c;
                            if (rwaVar11 == rwaVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            rwa rwaVar12 = swaVar6.d;
                            float f14 = f12 + 1.0f;
                            if (rwaVar12 == rwaVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            bxaVar3.a(rwaVar9, f13, z6, rwaVar11, f12, z7, rwaVar12, f14, z8);
                        }
                        gxaVar.g(0, ((vwa) wwaVar.i.c).c, true);
                        zwa zwaVar = gxaVar.c;
                        swa swaVar7 = wwaVar.h;
                        rwa rwaVar13 = swaVar7.b;
                        uwa uwaVar = (uwa) rwaVar13;
                        float f15 = swaVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        rwa rwaVar14 = swaVar7.i;
                        if (rwaVar13 == rwaVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        rwa rwaVar15 = swaVar7.c;
                        uwa uwaVar2 = (uwa) rwaVar15;
                        if (rwaVar15 == rwaVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        rwa rwaVar16 = swaVar7.d;
                        uwa uwaVar3 = (uwa) rwaVar16;
                        float f17 = f15 + 1.0f;
                        if (rwaVar16 != rwaVar14) {
                            z15 = false;
                        }
                        swa swaVar8 = wwaVar.j;
                        float f18 = swaVar8.e - f2;
                        zwaVar.a = uwaVar;
                        zwaVar.b = uwaVar2;
                        zwaVar.c = uwaVar3;
                        zwaVar.d = f16;
                        zwaVar.e = f15;
                        zwaVar.f = f17;
                        zwaVar.h = z4;
                        zwaVar.n = z5;
                        zwaVar.r = z15;
                        zwaVar.s = (twa) swaVar8.b;
                        zwaVar.w = (twa) swaVar8.c;
                        zwaVar.x = (twa) swaVar8.d;
                        zwaVar.y = f18 - 1.0f;
                        zwaVar.E = f18;
                        zwaVar.F = f18 + 1.0f;
                        zwaVar.invalidate();
                        wwaVar.u = false;
                        wwaVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                wwaVar.o = false;
                wwaVar.a.c.c();
                vta vtaVar = wwaVar.r;
                if (vtaVar != null) {
                    vtaVar.run();
                    return;
                }
                return;
            default:
                vta vtaVar2 = wwaVar.s;
                if (vtaVar2 != null) {
                    vtaVar2.run();
                    return;
                }
                return;
        }
    }
}
