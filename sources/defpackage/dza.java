package defpackage;
public final class dza implements Runnable {
    public final byte a;
    public final jza b;

    public dza(jza jzaVar, byte b) {
        this.a = b;
        this.b = jzaVar;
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
        jza jzaVar = this.b;
        switch (b) {
            case 0:
                jzaVar.b();
                return;
            case 1:
                tza tzaVar = jzaVar.a;
                if (!jzaVar.u) {
                    jzaVar.v = false;
                    if (jzaVar.o) {
                        boolean z15 = true;
                        jzaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - jzaVar.m)) / 1000.0f, 0.25f);
                        float f = jzaVar.n + min;
                        jzaVar.n = f;
                        fza fzaVar = jzaVar.j;
                        if (f > gl.S1(0.1f, 1.0f, jzaVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = fzaVar.f(z, min);
                        fza fzaVar2 = jzaVar.k;
                        if (jzaVar.n > gl.S1(0.1f, 1.0f, jzaVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = fzaVar2.f(z2, min);
                        float f4 = jzaVar.i.f(jzaVar.j.b(0.5f), min);
                        fza fzaVar3 = jzaVar.h;
                        if (jzaVar.j.b(0.5f) && jzaVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = fzaVar3.f(z3, min);
                        jzaVar.m = currentTimeMillis;
                        if (jzaVar.j.c() && jzaVar.i.c() && jzaVar.h.c() && !jzaVar.p) {
                            jzaVar.p = true;
                            gl.d3(new dza(jzaVar, (byte) 2));
                        }
                        if (jzaVar.j.c() && jzaVar.i.c() && jzaVar.h.b(0.25f) && !jzaVar.q) {
                            jzaVar.q = true;
                            gl.d3(new dza(jzaVar, (byte) 3));
                        }
                        oza ozaVar = jzaVar.b;
                        if (ozaVar != null) {
                            fza fzaVar4 = jzaVar.h;
                            eza ezaVar = fzaVar4.b;
                            float f6 = fzaVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            eza ezaVar2 = fzaVar4.i;
                            if (ezaVar == ezaVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            eza ezaVar3 = fzaVar4.c;
                            if (ezaVar3 == ezaVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            eza ezaVar4 = fzaVar4.d;
                            float f8 = f6 + 1.0f;
                            if (ezaVar4 == ezaVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            ozaVar.a(ezaVar, f7, z12, ezaVar3, f6, z13, ezaVar4, f8, z14);
                        }
                        oza ozaVar2 = jzaVar.c;
                        if (ozaVar2 != null) {
                            fza fzaVar5 = jzaVar.i;
                            eza ezaVar5 = fzaVar5.b;
                            float f9 = fzaVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            eza ezaVar6 = fzaVar5.i;
                            if (ezaVar5 == ezaVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            eza ezaVar7 = fzaVar5.c;
                            if (ezaVar7 == ezaVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            eza ezaVar8 = fzaVar5.d;
                            float f11 = f9 + 1.0f;
                            if (ezaVar8 == ezaVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            ozaVar2.a(ezaVar5, f10, z9, ezaVar7, f9, z10, ezaVar8, f11, z11);
                        }
                        oza ozaVar3 = jzaVar.d;
                        if (ozaVar3 != null) {
                            fza fzaVar6 = jzaVar.k;
                            eza ezaVar9 = fzaVar6.b;
                            float f12 = fzaVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            eza ezaVar10 = fzaVar6.i;
                            if (ezaVar9 == ezaVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            eza ezaVar11 = fzaVar6.c;
                            if (ezaVar11 == ezaVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            eza ezaVar12 = fzaVar6.d;
                            float f14 = f12 + 1.0f;
                            if (ezaVar12 == ezaVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            ozaVar3.a(ezaVar9, f13, z6, ezaVar11, f12, z7, ezaVar12, f14, z8);
                        }
                        tzaVar.g(0, ((iza) jzaVar.i.c).c, true);
                        mza mzaVar = tzaVar.c;
                        fza fzaVar7 = jzaVar.h;
                        eza ezaVar13 = fzaVar7.b;
                        hza hzaVar = (hza) ezaVar13;
                        float f15 = fzaVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        eza ezaVar14 = fzaVar7.i;
                        if (ezaVar13 == ezaVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        eza ezaVar15 = fzaVar7.c;
                        hza hzaVar2 = (hza) ezaVar15;
                        if (ezaVar15 == ezaVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        eza ezaVar16 = fzaVar7.d;
                        hza hzaVar3 = (hza) ezaVar16;
                        float f17 = f15 + 1.0f;
                        if (ezaVar16 != ezaVar14) {
                            z15 = false;
                        }
                        fza fzaVar8 = jzaVar.j;
                        float f18 = fzaVar8.e - f2;
                        mzaVar.a = hzaVar;
                        mzaVar.b = hzaVar2;
                        mzaVar.c = hzaVar3;
                        mzaVar.d = f16;
                        mzaVar.e = f15;
                        mzaVar.f = f17;
                        mzaVar.h = z4;
                        mzaVar.n = z5;
                        mzaVar.r = z15;
                        mzaVar.s = (gza) fzaVar8.b;
                        mzaVar.w = (gza) fzaVar8.c;
                        mzaVar.x = (gza) fzaVar8.d;
                        mzaVar.y = f18 - 1.0f;
                        mzaVar.E = f18;
                        mzaVar.F = f18 + 1.0f;
                        mzaVar.invalidate();
                        jzaVar.u = false;
                        jzaVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                jzaVar.o = false;
                jzaVar.a.c.c();
                iwa iwaVar = jzaVar.r;
                if (iwaVar != null) {
                    iwaVar.run();
                    return;
                }
                return;
            default:
                iwa iwaVar2 = jzaVar.s;
                if (iwaVar2 != null) {
                    iwaVar2.run();
                    return;
                }
                return;
        }
    }
}
