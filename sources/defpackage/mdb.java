package defpackage;
public final class mdb implements Runnable {
    public final byte a;
    public final sdb b;

    public mdb(sdb sdbVar, byte b) {
        this.a = b;
        this.b = sdbVar;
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
        sdb sdbVar = this.b;
        switch (b) {
            case 0:
                sdbVar.b();
                return;
            case 1:
                ceb cebVar = sdbVar.a;
                if (!sdbVar.u) {
                    sdbVar.v = false;
                    if (sdbVar.o) {
                        boolean z15 = true;
                        sdbVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - sdbVar.m)) / 1000.0f, 0.25f);
                        float f = sdbVar.n + min;
                        sdbVar.n = f;
                        odb odbVar = sdbVar.j;
                        if (f > an.V1(0.1f, 1.0f, sdbVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = odbVar.f(z, min);
                        odb odbVar2 = sdbVar.k;
                        if (sdbVar.n > an.V1(0.1f, 1.0f, sdbVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = odbVar2.f(z2, min);
                        float f4 = sdbVar.i.f(sdbVar.j.b(0.5f), min);
                        odb odbVar3 = sdbVar.h;
                        if (sdbVar.j.b(0.5f) && sdbVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = odbVar3.f(z3, min);
                        sdbVar.m = currentTimeMillis;
                        if (sdbVar.j.c() && sdbVar.i.c() && sdbVar.h.c() && !sdbVar.p) {
                            sdbVar.p = true;
                            an.h3(new mdb(sdbVar, (byte) 2));
                        }
                        if (sdbVar.j.c() && sdbVar.i.c() && sdbVar.h.b(0.25f) && !sdbVar.q) {
                            sdbVar.q = true;
                            an.h3(new mdb(sdbVar, (byte) 3));
                        }
                        xdb xdbVar = sdbVar.b;
                        if (xdbVar != null) {
                            odb odbVar4 = sdbVar.h;
                            ndb ndbVar = odbVar4.b;
                            float f6 = odbVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            ndb ndbVar2 = odbVar4.i;
                            if (ndbVar == ndbVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            ndb ndbVar3 = odbVar4.c;
                            if (ndbVar3 == ndbVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            ndb ndbVar4 = odbVar4.d;
                            float f8 = f6 + 1.0f;
                            if (ndbVar4 == ndbVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            xdbVar.a(ndbVar, f7, z12, ndbVar3, f6, z13, ndbVar4, f8, z14);
                        }
                        xdb xdbVar2 = sdbVar.c;
                        if (xdbVar2 != null) {
                            odb odbVar5 = sdbVar.i;
                            ndb ndbVar5 = odbVar5.b;
                            float f9 = odbVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            ndb ndbVar6 = odbVar5.i;
                            if (ndbVar5 == ndbVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            ndb ndbVar7 = odbVar5.c;
                            if (ndbVar7 == ndbVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            ndb ndbVar8 = odbVar5.d;
                            float f11 = f9 + 1.0f;
                            if (ndbVar8 == ndbVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            xdbVar2.a(ndbVar5, f10, z9, ndbVar7, f9, z10, ndbVar8, f11, z11);
                        }
                        xdb xdbVar3 = sdbVar.d;
                        if (xdbVar3 != null) {
                            odb odbVar6 = sdbVar.k;
                            ndb ndbVar9 = odbVar6.b;
                            float f12 = odbVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            ndb ndbVar10 = odbVar6.i;
                            if (ndbVar9 == ndbVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            ndb ndbVar11 = odbVar6.c;
                            if (ndbVar11 == ndbVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            ndb ndbVar12 = odbVar6.d;
                            float f14 = f12 + 1.0f;
                            if (ndbVar12 == ndbVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            xdbVar3.a(ndbVar9, f13, z6, ndbVar11, f12, z7, ndbVar12, f14, z8);
                        }
                        cebVar.g(0, ((rdb) sdbVar.i.c).c, true);
                        vdb vdbVar = cebVar.c;
                        odb odbVar7 = sdbVar.h;
                        ndb ndbVar13 = odbVar7.b;
                        qdb qdbVar = (qdb) ndbVar13;
                        float f15 = odbVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        ndb ndbVar14 = odbVar7.i;
                        if (ndbVar13 == ndbVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ndb ndbVar15 = odbVar7.c;
                        qdb qdbVar2 = (qdb) ndbVar15;
                        if (ndbVar15 == ndbVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ndb ndbVar16 = odbVar7.d;
                        qdb qdbVar3 = (qdb) ndbVar16;
                        float f17 = f15 + 1.0f;
                        if (ndbVar16 != ndbVar14) {
                            z15 = false;
                        }
                        odb odbVar8 = sdbVar.j;
                        float f18 = odbVar8.e - f2;
                        vdbVar.a = qdbVar;
                        vdbVar.b = qdbVar2;
                        vdbVar.c = qdbVar3;
                        vdbVar.d = f16;
                        vdbVar.e = f15;
                        vdbVar.f = f17;
                        vdbVar.h = z4;
                        vdbVar.n = z5;
                        vdbVar.r = z15;
                        vdbVar.s = (pdb) odbVar8.b;
                        vdbVar.w = (pdb) odbVar8.c;
                        vdbVar.x = (pdb) odbVar8.d;
                        vdbVar.y = f18 - 1.0f;
                        vdbVar.H = f18;
                        vdbVar.I = f18 + 1.0f;
                        vdbVar.invalidate();
                        sdbVar.u = false;
                        sdbVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                sdbVar.o = false;
                sdbVar.a.c.c();
                mab mabVar = sdbVar.r;
                if (mabVar != null) {
                    mabVar.run();
                    return;
                }
                return;
            default:
                mab mabVar2 = sdbVar.s;
                if (mabVar2 != null) {
                    mabVar2.run();
                    return;
                }
                return;
        }
    }
}
