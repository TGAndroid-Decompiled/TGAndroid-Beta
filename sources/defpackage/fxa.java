package defpackage;
public final class fxa implements Runnable {
    public final byte a;
    public final lxa b;

    public fxa(lxa lxaVar, byte b) {
        this.a = b;
        this.b = lxaVar;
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
        lxa lxaVar = this.b;
        switch (b) {
            case 0:
                lxaVar.b();
                return;
            case 1:
                vxa vxaVar = lxaVar.a;
                if (!lxaVar.u) {
                    lxaVar.v = false;
                    if (lxaVar.o) {
                        boolean z15 = true;
                        lxaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - lxaVar.m)) / 1000.0f, 0.25f);
                        float f = lxaVar.n + min;
                        lxaVar.n = f;
                        hxa hxaVar = lxaVar.j;
                        if (f > pm.V1(0.1f, 1.0f, lxaVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = hxaVar.f(z, min);
                        hxa hxaVar2 = lxaVar.k;
                        if (lxaVar.n > pm.V1(0.1f, 1.0f, lxaVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = hxaVar2.f(z2, min);
                        float f4 = lxaVar.i.f(lxaVar.j.b(0.5f), min);
                        hxa hxaVar3 = lxaVar.h;
                        if (lxaVar.j.b(0.5f) && lxaVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = hxaVar3.f(z3, min);
                        lxaVar.m = currentTimeMillis;
                        if (lxaVar.j.c() && lxaVar.i.c() && lxaVar.h.c() && !lxaVar.p) {
                            lxaVar.p = true;
                            pm.h3(new fxa(lxaVar, (byte) 2));
                        }
                        if (lxaVar.j.c() && lxaVar.i.c() && lxaVar.h.b(0.25f) && !lxaVar.q) {
                            lxaVar.q = true;
                            pm.h3(new fxa(lxaVar, (byte) 3));
                        }
                        qxa qxaVar = lxaVar.b;
                        if (qxaVar != null) {
                            hxa hxaVar4 = lxaVar.h;
                            gxa gxaVar = hxaVar4.b;
                            float f6 = hxaVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            gxa gxaVar2 = hxaVar4.i;
                            if (gxaVar == gxaVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            gxa gxaVar3 = hxaVar4.c;
                            if (gxaVar3 == gxaVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            gxa gxaVar4 = hxaVar4.d;
                            float f8 = f6 + 1.0f;
                            if (gxaVar4 == gxaVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            qxaVar.a(gxaVar, f7, z12, gxaVar3, f6, z13, gxaVar4, f8, z14);
                        }
                        qxa qxaVar2 = lxaVar.c;
                        if (qxaVar2 != null) {
                            hxa hxaVar5 = lxaVar.i;
                            gxa gxaVar5 = hxaVar5.b;
                            float f9 = hxaVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            gxa gxaVar6 = hxaVar5.i;
                            if (gxaVar5 == gxaVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            gxa gxaVar7 = hxaVar5.c;
                            if (gxaVar7 == gxaVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            gxa gxaVar8 = hxaVar5.d;
                            float f11 = f9 + 1.0f;
                            if (gxaVar8 == gxaVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            qxaVar2.a(gxaVar5, f10, z9, gxaVar7, f9, z10, gxaVar8, f11, z11);
                        }
                        qxa qxaVar3 = lxaVar.d;
                        if (qxaVar3 != null) {
                            hxa hxaVar6 = lxaVar.k;
                            gxa gxaVar9 = hxaVar6.b;
                            float f12 = hxaVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            gxa gxaVar10 = hxaVar6.i;
                            if (gxaVar9 == gxaVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            gxa gxaVar11 = hxaVar6.c;
                            if (gxaVar11 == gxaVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            gxa gxaVar12 = hxaVar6.d;
                            float f14 = f12 + 1.0f;
                            if (gxaVar12 == gxaVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            qxaVar3.a(gxaVar9, f13, z6, gxaVar11, f12, z7, gxaVar12, f14, z8);
                        }
                        vxaVar.g(0, ((kxa) lxaVar.i.c).c, true);
                        oxa oxaVar = vxaVar.c;
                        hxa hxaVar7 = lxaVar.h;
                        gxa gxaVar13 = hxaVar7.b;
                        jxa jxaVar = (jxa) gxaVar13;
                        float f15 = hxaVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        gxa gxaVar14 = hxaVar7.i;
                        if (gxaVar13 == gxaVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        gxa gxaVar15 = hxaVar7.c;
                        jxa jxaVar2 = (jxa) gxaVar15;
                        if (gxaVar15 == gxaVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        gxa gxaVar16 = hxaVar7.d;
                        jxa jxaVar3 = (jxa) gxaVar16;
                        float f17 = f15 + 1.0f;
                        if (gxaVar16 != gxaVar14) {
                            z15 = false;
                        }
                        hxa hxaVar8 = lxaVar.j;
                        float f18 = hxaVar8.e - f2;
                        oxaVar.a = jxaVar;
                        oxaVar.b = jxaVar2;
                        oxaVar.c = jxaVar3;
                        oxaVar.d = f16;
                        oxaVar.e = f15;
                        oxaVar.f = f17;
                        oxaVar.h = z4;
                        oxaVar.n = z5;
                        oxaVar.r = z15;
                        oxaVar.s = (ixa) hxaVar8.b;
                        oxaVar.w = (ixa) hxaVar8.c;
                        oxaVar.x = (ixa) hxaVar8.d;
                        oxaVar.y = f18 - 1.0f;
                        oxaVar.H = f18;
                        oxaVar.I = f18 + 1.0f;
                        oxaVar.invalidate();
                        lxaVar.u = false;
                        lxaVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                lxaVar.o = false;
                lxaVar.a.c.c();
                bwa bwaVar = lxaVar.r;
                if (bwaVar != null) {
                    bwaVar.run();
                    return;
                }
                return;
            default:
                bwa bwaVar2 = lxaVar.s;
                if (bwaVar2 != null) {
                    bwaVar2.run();
                    return;
                }
                return;
        }
    }
}
