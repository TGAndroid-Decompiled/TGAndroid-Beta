package defpackage;
public final class vbb implements Runnable {
    public final byte a;
    public final bcb b;

    public vbb(bcb bcbVar, byte b) {
        this.a = b;
        this.b = bcbVar;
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
        bcb bcbVar = this.b;
        switch (b) {
            case 0:
                bcbVar.b();
                return;
            case 1:
                lcb lcbVar = bcbVar.a;
                if (!bcbVar.u) {
                    bcbVar.v = false;
                    if (bcbVar.o) {
                        boolean z15 = true;
                        bcbVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - bcbVar.m)) / 1000.0f, 0.25f);
                        float f = bcbVar.n + min;
                        bcbVar.n = f;
                        xbb xbbVar = bcbVar.j;
                        if (f > cm.U1(0.1f, 1.0f, bcbVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = xbbVar.f(z, min);
                        xbb xbbVar2 = bcbVar.k;
                        if (bcbVar.n > cm.U1(0.1f, 1.0f, bcbVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = xbbVar2.f(z2, min);
                        float f4 = bcbVar.i.f(bcbVar.j.b(0.5f), min);
                        xbb xbbVar3 = bcbVar.h;
                        if (bcbVar.j.b(0.5f) && bcbVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = xbbVar3.f(z3, min);
                        bcbVar.m = currentTimeMillis;
                        if (bcbVar.j.c() && bcbVar.i.c() && bcbVar.h.c() && !bcbVar.p) {
                            bcbVar.p = true;
                            cm.f3(new vbb(bcbVar, (byte) 2));
                        }
                        if (bcbVar.j.c() && bcbVar.i.c() && bcbVar.h.b(0.25f) && !bcbVar.q) {
                            bcbVar.q = true;
                            cm.f3(new vbb(bcbVar, (byte) 3));
                        }
                        gcb gcbVar = bcbVar.b;
                        if (gcbVar != null) {
                            xbb xbbVar4 = bcbVar.h;
                            wbb wbbVar = xbbVar4.b;
                            float f6 = xbbVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            wbb wbbVar2 = xbbVar4.i;
                            if (wbbVar == wbbVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            wbb wbbVar3 = xbbVar4.c;
                            if (wbbVar3 == wbbVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            wbb wbbVar4 = xbbVar4.d;
                            float f8 = f6 + 1.0f;
                            if (wbbVar4 == wbbVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            gcbVar.a(wbbVar, f7, z12, wbbVar3, f6, z13, wbbVar4, f8, z14);
                        }
                        gcb gcbVar2 = bcbVar.c;
                        if (gcbVar2 != null) {
                            xbb xbbVar5 = bcbVar.i;
                            wbb wbbVar5 = xbbVar5.b;
                            float f9 = xbbVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            wbb wbbVar6 = xbbVar5.i;
                            if (wbbVar5 == wbbVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            wbb wbbVar7 = xbbVar5.c;
                            if (wbbVar7 == wbbVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            wbb wbbVar8 = xbbVar5.d;
                            float f11 = f9 + 1.0f;
                            if (wbbVar8 == wbbVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            gcbVar2.a(wbbVar5, f10, z9, wbbVar7, f9, z10, wbbVar8, f11, z11);
                        }
                        gcb gcbVar3 = bcbVar.d;
                        if (gcbVar3 != null) {
                            xbb xbbVar6 = bcbVar.k;
                            wbb wbbVar9 = xbbVar6.b;
                            float f12 = xbbVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            wbb wbbVar10 = xbbVar6.i;
                            if (wbbVar9 == wbbVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            wbb wbbVar11 = xbbVar6.c;
                            if (wbbVar11 == wbbVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            wbb wbbVar12 = xbbVar6.d;
                            float f14 = f12 + 1.0f;
                            if (wbbVar12 == wbbVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            gcbVar3.a(wbbVar9, f13, z6, wbbVar11, f12, z7, wbbVar12, f14, z8);
                        }
                        lcbVar.g(0, ((acb) bcbVar.i.c).c, true);
                        ecb ecbVar = lcbVar.c;
                        xbb xbbVar7 = bcbVar.h;
                        wbb wbbVar13 = xbbVar7.b;
                        zbb zbbVar = (zbb) wbbVar13;
                        float f15 = xbbVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        wbb wbbVar14 = xbbVar7.i;
                        if (wbbVar13 == wbbVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        wbb wbbVar15 = xbbVar7.c;
                        zbb zbbVar2 = (zbb) wbbVar15;
                        if (wbbVar15 == wbbVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        wbb wbbVar16 = xbbVar7.d;
                        zbb zbbVar3 = (zbb) wbbVar16;
                        float f17 = f15 + 1.0f;
                        if (wbbVar16 != wbbVar14) {
                            z15 = false;
                        }
                        xbb xbbVar8 = bcbVar.j;
                        float f18 = xbbVar8.e - f2;
                        ecbVar.a = zbbVar;
                        ecbVar.b = zbbVar2;
                        ecbVar.c = zbbVar3;
                        ecbVar.d = f16;
                        ecbVar.e = f15;
                        ecbVar.f = f17;
                        ecbVar.h = z4;
                        ecbVar.n = z5;
                        ecbVar.r = z15;
                        ecbVar.s = (ybb) xbbVar8.b;
                        ecbVar.w = (ybb) xbbVar8.c;
                        ecbVar.x = (ybb) xbbVar8.d;
                        ecbVar.y = f18 - 1.0f;
                        ecbVar.H = f18;
                        ecbVar.I = f18 + 1.0f;
                        ecbVar.invalidate();
                        bcbVar.u = false;
                        bcbVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                bcbVar.o = false;
                bcbVar.a.c.c();
                u8b u8bVar = bcbVar.r;
                if (u8bVar != null) {
                    u8bVar.run();
                    return;
                }
                return;
            default:
                u8b u8bVar2 = bcbVar.s;
                if (u8bVar2 != null) {
                    u8bVar2.run();
                    return;
                }
                return;
        }
    }
}
