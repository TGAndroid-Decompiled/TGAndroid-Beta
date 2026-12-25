package defpackage;
public final class tcb implements Runnable {
    public final byte a;
    public final zcb b;

    public tcb(zcb zcbVar, byte b) {
        this.a = b;
        this.b = zcbVar;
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
        zcb zcbVar = this.b;
        switch (b) {
            case 0:
                zcbVar.b();
                return;
            case 1:
                jdb jdbVar = zcbVar.a;
                if (!zcbVar.u) {
                    zcbVar.v = false;
                    if (zcbVar.o) {
                        boolean z15 = true;
                        zcbVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - zcbVar.m)) / 1000.0f, 0.25f);
                        float f = zcbVar.n + min;
                        zcbVar.n = f;
                        vcb vcbVar = zcbVar.j;
                        if (f > cn.V1(0.1f, 1.0f, zcbVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = vcbVar.f(z, min);
                        vcb vcbVar2 = zcbVar.k;
                        if (zcbVar.n > cn.V1(0.1f, 1.0f, zcbVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = vcbVar2.f(z2, min);
                        float f4 = zcbVar.i.f(zcbVar.j.b(0.5f), min);
                        vcb vcbVar3 = zcbVar.h;
                        if (zcbVar.j.b(0.5f) && zcbVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = vcbVar3.f(z3, min);
                        zcbVar.m = currentTimeMillis;
                        if (zcbVar.j.c() && zcbVar.i.c() && zcbVar.h.c() && !zcbVar.p) {
                            zcbVar.p = true;
                            cn.g3(new tcb(zcbVar, (byte) 2));
                        }
                        if (zcbVar.j.c() && zcbVar.i.c() && zcbVar.h.b(0.25f) && !zcbVar.q) {
                            zcbVar.q = true;
                            cn.g3(new tcb(zcbVar, (byte) 3));
                        }
                        edb edbVar = zcbVar.b;
                        if (edbVar != null) {
                            vcb vcbVar4 = zcbVar.h;
                            ucb ucbVar = vcbVar4.b;
                            float f6 = vcbVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            ucb ucbVar2 = vcbVar4.i;
                            if (ucbVar == ucbVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            ucb ucbVar3 = vcbVar4.c;
                            if (ucbVar3 == ucbVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            ucb ucbVar4 = vcbVar4.d;
                            float f8 = f6 + 1.0f;
                            if (ucbVar4 == ucbVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            edbVar.a(ucbVar, f7, z12, ucbVar3, f6, z13, ucbVar4, f8, z14);
                        }
                        edb edbVar2 = zcbVar.c;
                        if (edbVar2 != null) {
                            vcb vcbVar5 = zcbVar.i;
                            ucb ucbVar5 = vcbVar5.b;
                            float f9 = vcbVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            ucb ucbVar6 = vcbVar5.i;
                            if (ucbVar5 == ucbVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            ucb ucbVar7 = vcbVar5.c;
                            if (ucbVar7 == ucbVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            ucb ucbVar8 = vcbVar5.d;
                            float f11 = f9 + 1.0f;
                            if (ucbVar8 == ucbVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            edbVar2.a(ucbVar5, f10, z9, ucbVar7, f9, z10, ucbVar8, f11, z11);
                        }
                        edb edbVar3 = zcbVar.d;
                        if (edbVar3 != null) {
                            vcb vcbVar6 = zcbVar.k;
                            ucb ucbVar9 = vcbVar6.b;
                            float f12 = vcbVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            ucb ucbVar10 = vcbVar6.i;
                            if (ucbVar9 == ucbVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            ucb ucbVar11 = vcbVar6.c;
                            if (ucbVar11 == ucbVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            ucb ucbVar12 = vcbVar6.d;
                            float f14 = f12 + 1.0f;
                            if (ucbVar12 == ucbVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            edbVar3.a(ucbVar9, f13, z6, ucbVar11, f12, z7, ucbVar12, f14, z8);
                        }
                        jdbVar.g(0, ((ycb) zcbVar.i.c).c, true);
                        cdb cdbVar = jdbVar.c;
                        vcb vcbVar7 = zcbVar.h;
                        ucb ucbVar13 = vcbVar7.b;
                        xcb xcbVar = (xcb) ucbVar13;
                        float f15 = vcbVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        ucb ucbVar14 = vcbVar7.i;
                        if (ucbVar13 == ucbVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ucb ucbVar15 = vcbVar7.c;
                        xcb xcbVar2 = (xcb) ucbVar15;
                        if (ucbVar15 == ucbVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ucb ucbVar16 = vcbVar7.d;
                        xcb xcbVar3 = (xcb) ucbVar16;
                        float f17 = f15 + 1.0f;
                        if (ucbVar16 != ucbVar14) {
                            z15 = false;
                        }
                        vcb vcbVar8 = zcbVar.j;
                        float f18 = vcbVar8.e - f2;
                        cdbVar.a = xcbVar;
                        cdbVar.b = xcbVar2;
                        cdbVar.c = xcbVar3;
                        cdbVar.d = f16;
                        cdbVar.e = f15;
                        cdbVar.f = f17;
                        cdbVar.h = z4;
                        cdbVar.n = z5;
                        cdbVar.r = z15;
                        cdbVar.s = (wcb) vcbVar8.b;
                        cdbVar.w = (wcb) vcbVar8.c;
                        cdbVar.x = (wcb) vcbVar8.d;
                        cdbVar.y = f18 - 1.0f;
                        cdbVar.H = f18;
                        cdbVar.I = f18 + 1.0f;
                        cdbVar.invalidate();
                        zcbVar.u = false;
                        zcbVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                zcbVar.o = false;
                zcbVar.a.c.c();
                u9b u9bVar = zcbVar.r;
                if (u9bVar != null) {
                    u9bVar.run();
                    return;
                }
                return;
            default:
                u9b u9bVar2 = zcbVar.s;
                if (u9bVar2 != null) {
                    u9bVar2.run();
                    return;
                }
                return;
        }
    }
}
