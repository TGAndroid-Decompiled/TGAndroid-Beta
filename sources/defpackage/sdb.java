package defpackage;
public final class sdb implements Runnable {
    public final byte a;
    public final ydb b;

    public sdb(ydb ydbVar, byte b) {
        this.a = b;
        this.b = ydbVar;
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
        ydb ydbVar = this.b;
        switch (b) {
            case 0:
                ydbVar.b();
                return;
            case 1:
                ieb iebVar = ydbVar.a;
                if (!ydbVar.u) {
                    ydbVar.v = false;
                    if (ydbVar.o) {
                        boolean z15 = true;
                        ydbVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - ydbVar.m)) / 1000.0f, 0.25f);
                        float f = ydbVar.n + min;
                        ydbVar.n = f;
                        udb udbVar = ydbVar.j;
                        if (f > cn.V1(0.1f, 1.0f, ydbVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = udbVar.f(z, min);
                        udb udbVar2 = ydbVar.k;
                        if (ydbVar.n > cn.V1(0.1f, 1.0f, ydbVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = udbVar2.f(z2, min);
                        float f4 = ydbVar.i.f(ydbVar.j.b(0.5f), min);
                        udb udbVar3 = ydbVar.h;
                        if (ydbVar.j.b(0.5f) && ydbVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = udbVar3.f(z3, min);
                        ydbVar.m = currentTimeMillis;
                        if (ydbVar.j.c() && ydbVar.i.c() && ydbVar.h.c() && !ydbVar.p) {
                            ydbVar.p = true;
                            cn.g3(new sdb(ydbVar, (byte) 2));
                        }
                        if (ydbVar.j.c() && ydbVar.i.c() && ydbVar.h.b(0.25f) && !ydbVar.q) {
                            ydbVar.q = true;
                            cn.g3(new sdb(ydbVar, (byte) 3));
                        }
                        deb debVar = ydbVar.b;
                        if (debVar != null) {
                            udb udbVar4 = ydbVar.h;
                            tdb tdbVar = udbVar4.b;
                            float f6 = udbVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            tdb tdbVar2 = udbVar4.i;
                            if (tdbVar == tdbVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            tdb tdbVar3 = udbVar4.c;
                            if (tdbVar3 == tdbVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            tdb tdbVar4 = udbVar4.d;
                            float f8 = f6 + 1.0f;
                            if (tdbVar4 == tdbVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            debVar.a(tdbVar, f7, z12, tdbVar3, f6, z13, tdbVar4, f8, z14);
                        }
                        deb debVar2 = ydbVar.c;
                        if (debVar2 != null) {
                            udb udbVar5 = ydbVar.i;
                            tdb tdbVar5 = udbVar5.b;
                            float f9 = udbVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            tdb tdbVar6 = udbVar5.i;
                            if (tdbVar5 == tdbVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            tdb tdbVar7 = udbVar5.c;
                            if (tdbVar7 == tdbVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            tdb tdbVar8 = udbVar5.d;
                            float f11 = f9 + 1.0f;
                            if (tdbVar8 == tdbVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            debVar2.a(tdbVar5, f10, z9, tdbVar7, f9, z10, tdbVar8, f11, z11);
                        }
                        deb debVar3 = ydbVar.d;
                        if (debVar3 != null) {
                            udb udbVar6 = ydbVar.k;
                            tdb tdbVar9 = udbVar6.b;
                            float f12 = udbVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            tdb tdbVar10 = udbVar6.i;
                            if (tdbVar9 == tdbVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            tdb tdbVar11 = udbVar6.c;
                            if (tdbVar11 == tdbVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            tdb tdbVar12 = udbVar6.d;
                            float f14 = f12 + 1.0f;
                            if (tdbVar12 == tdbVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            debVar3.a(tdbVar9, f13, z6, tdbVar11, f12, z7, tdbVar12, f14, z8);
                        }
                        iebVar.g(0, ((xdb) ydbVar.i.c).c, true);
                        beb bebVar = iebVar.c;
                        udb udbVar7 = ydbVar.h;
                        tdb tdbVar13 = udbVar7.b;
                        wdb wdbVar = (wdb) tdbVar13;
                        float f15 = udbVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        tdb tdbVar14 = udbVar7.i;
                        if (tdbVar13 == tdbVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        tdb tdbVar15 = udbVar7.c;
                        wdb wdbVar2 = (wdb) tdbVar15;
                        if (tdbVar15 == tdbVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        tdb tdbVar16 = udbVar7.d;
                        wdb wdbVar3 = (wdb) tdbVar16;
                        float f17 = f15 + 1.0f;
                        if (tdbVar16 != tdbVar14) {
                            z15 = false;
                        }
                        udb udbVar8 = ydbVar.j;
                        float f18 = udbVar8.e - f2;
                        bebVar.a = wdbVar;
                        bebVar.b = wdbVar2;
                        bebVar.c = wdbVar3;
                        bebVar.d = f16;
                        bebVar.e = f15;
                        bebVar.f = f17;
                        bebVar.h = z4;
                        bebVar.n = z5;
                        bebVar.r = z15;
                        bebVar.s = (vdb) udbVar8.b;
                        bebVar.w = (vdb) udbVar8.c;
                        bebVar.x = (vdb) udbVar8.d;
                        bebVar.y = f18 - 1.0f;
                        bebVar.H = f18;
                        bebVar.I = f18 + 1.0f;
                        bebVar.invalidate();
                        ydbVar.u = false;
                        ydbVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ydbVar.o = false;
                ydbVar.a.c.c();
                tab tabVar = ydbVar.r;
                if (tabVar != null) {
                    tabVar.run();
                    return;
                }
                return;
            default:
                tab tabVar2 = ydbVar.s;
                if (tabVar2 != null) {
                    tabVar2.run();
                    return;
                }
                return;
        }
    }
}
