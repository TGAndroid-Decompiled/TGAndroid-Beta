package defpackage;
public final class cza implements Runnable {
    public final byte a;
    public final iza b;

    public cza(iza izaVar, byte b) {
        this.a = b;
        this.b = izaVar;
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
        iza izaVar = this.b;
        switch (b) {
            case 0:
                izaVar.b();
                return;
            case 1:
                sza szaVar = izaVar.a;
                if (!izaVar.u) {
                    izaVar.v = false;
                    if (izaVar.o) {
                        boolean z15 = true;
                        izaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - izaVar.m)) / 1000.0f, 0.25f);
                        float f = izaVar.n + min;
                        izaVar.n = f;
                        eza ezaVar = izaVar.j;
                        if (f > gl.S1(0.1f, 1.0f, izaVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = ezaVar.f(z, min);
                        eza ezaVar2 = izaVar.k;
                        if (izaVar.n > gl.S1(0.1f, 1.0f, izaVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = ezaVar2.f(z2, min);
                        float f4 = izaVar.i.f(izaVar.j.b(0.5f), min);
                        eza ezaVar3 = izaVar.h;
                        if (izaVar.j.b(0.5f) && izaVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = ezaVar3.f(z3, min);
                        izaVar.m = currentTimeMillis;
                        if (izaVar.j.c() && izaVar.i.c() && izaVar.h.c() && !izaVar.p) {
                            izaVar.p = true;
                            gl.d3(new cza(izaVar, (byte) 2));
                        }
                        if (izaVar.j.c() && izaVar.i.c() && izaVar.h.b(0.25f) && !izaVar.q) {
                            izaVar.q = true;
                            gl.d3(new cza(izaVar, (byte) 3));
                        }
                        nza nzaVar = izaVar.b;
                        if (nzaVar != null) {
                            eza ezaVar4 = izaVar.h;
                            dza dzaVar = ezaVar4.b;
                            float f6 = ezaVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            dza dzaVar2 = ezaVar4.i;
                            if (dzaVar == dzaVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            dza dzaVar3 = ezaVar4.c;
                            if (dzaVar3 == dzaVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            dza dzaVar4 = ezaVar4.d;
                            float f8 = f6 + 1.0f;
                            if (dzaVar4 == dzaVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            nzaVar.a(dzaVar, f7, z12, dzaVar3, f6, z13, dzaVar4, f8, z14);
                        }
                        nza nzaVar2 = izaVar.c;
                        if (nzaVar2 != null) {
                            eza ezaVar5 = izaVar.i;
                            dza dzaVar5 = ezaVar5.b;
                            float f9 = ezaVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            dza dzaVar6 = ezaVar5.i;
                            if (dzaVar5 == dzaVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            dza dzaVar7 = ezaVar5.c;
                            if (dzaVar7 == dzaVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            dza dzaVar8 = ezaVar5.d;
                            float f11 = f9 + 1.0f;
                            if (dzaVar8 == dzaVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            nzaVar2.a(dzaVar5, f10, z9, dzaVar7, f9, z10, dzaVar8, f11, z11);
                        }
                        nza nzaVar3 = izaVar.d;
                        if (nzaVar3 != null) {
                            eza ezaVar6 = izaVar.k;
                            dza dzaVar9 = ezaVar6.b;
                            float f12 = ezaVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            dza dzaVar10 = ezaVar6.i;
                            if (dzaVar9 == dzaVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            dza dzaVar11 = ezaVar6.c;
                            if (dzaVar11 == dzaVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            dza dzaVar12 = ezaVar6.d;
                            float f14 = f12 + 1.0f;
                            if (dzaVar12 == dzaVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            nzaVar3.a(dzaVar9, f13, z6, dzaVar11, f12, z7, dzaVar12, f14, z8);
                        }
                        szaVar.g(0, ((hza) izaVar.i.c).c, true);
                        lza lzaVar = szaVar.c;
                        eza ezaVar7 = izaVar.h;
                        dza dzaVar13 = ezaVar7.b;
                        gza gzaVar = (gza) dzaVar13;
                        float f15 = ezaVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        dza dzaVar14 = ezaVar7.i;
                        if (dzaVar13 == dzaVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        dza dzaVar15 = ezaVar7.c;
                        gza gzaVar2 = (gza) dzaVar15;
                        if (dzaVar15 == dzaVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        dza dzaVar16 = ezaVar7.d;
                        gza gzaVar3 = (gza) dzaVar16;
                        float f17 = f15 + 1.0f;
                        if (dzaVar16 != dzaVar14) {
                            z15 = false;
                        }
                        eza ezaVar8 = izaVar.j;
                        float f18 = ezaVar8.e - f2;
                        lzaVar.a = gzaVar;
                        lzaVar.b = gzaVar2;
                        lzaVar.c = gzaVar3;
                        lzaVar.d = f16;
                        lzaVar.e = f15;
                        lzaVar.f = f17;
                        lzaVar.h = z4;
                        lzaVar.n = z5;
                        lzaVar.r = z15;
                        lzaVar.s = (fza) ezaVar8.b;
                        lzaVar.w = (fza) ezaVar8.c;
                        lzaVar.x = (fza) ezaVar8.d;
                        lzaVar.y = f18 - 1.0f;
                        lzaVar.E = f18;
                        lzaVar.F = f18 + 1.0f;
                        lzaVar.invalidate();
                        izaVar.u = false;
                        izaVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                izaVar.o = false;
                izaVar.a.c.c();
                hwa hwaVar = izaVar.r;
                if (hwaVar != null) {
                    hwaVar.run();
                    return;
                }
                return;
            default:
                hwa hwaVar2 = izaVar.s;
                if (hwaVar2 != null) {
                    hwaVar2.run();
                    return;
                }
                return;
        }
    }
}
