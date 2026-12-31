package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class pf9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final tm E;
    public final tm F;
    public final tm G;
    public final tm H;
    public final tm I;
    public final un J;
    public final un K;
    public final un L;
    public final un M;
    public final un N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public wue T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public of9[] a0;
    public float b0;
    public boolean c0;
    public ge6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public cn t;
    public cn u;
    public long v;
    public long w;
    public int x;
    public int y;
    public int z;
    public final RectF a = new RectF();
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(3);
    public final Matrix d = new Matrix();
    public final float[] e = new float[8];
    private final Path f = new Path();
    public final Paint g = new Paint();
    public int q = 0;
    public float r = 1.0f;

    public pf9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new ie(this, (byte) 14));
        }
        t43 t43Var = t43.h;
        this.E = new tm(view, 400L, t43Var, 0);
        this.F = new tm(view, 400L, t43Var, 0);
        this.G = new tm(view, 400L, t43Var, 0);
        this.H = new tm(view, 400L, t43Var, 0);
        this.I = new tm(view, 400L, t43Var, 0);
        this.J = new un(view, 0L, 400L, t43Var);
        this.K = new un(view, 0L, 400L, t43Var);
        this.L = new un(view, 0L, 440L, t43Var);
        this.M = new un(view, 0L, 320L, t43Var);
        this.N = new un(view, 0L, 320L, t43Var);
    }

    public final int a(z77 z77Var, s8d s8dVar, iqb iqbVar, wue wueVar, int i) {
        boolean o;
        boolean z;
        tm tmVar;
        ArrayList<Integer> arrayList;
        boolean z2;
        boolean z3;
        fac facVar;
        ihc ihcVar;
        jfc jfcVar;
        z77 z77Var2;
        fac facVar2;
        int F;
        s8d s8dVar2;
        jfc jfcVar2;
        bnc bncVar;
        int i2;
        dnc dncVar;
        fac facVar3;
        dnc dncVar2;
        jfc jfcVar3;
        int u0;
        fac facVar4;
        int i3;
        float f;
        gnc gncVar;
        s8d s8dVar3 = s8dVar;
        this.R = false;
        if (wueVar != null) {
            o = wueVar.a();
        } else {
            o = ave.I.o();
        }
        if (z77Var != null && !z77Var.c4() && i != 2 && (gncVar = z77Var.g1) != null) {
            return l(z77Var, gncVar, wueVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        if (z77Var != null && z77Var.E4()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        tm tmVar2 = this.I;
        float f2 = 0.1f;
        if (z77Var == null) {
            this.R = true;
            this.S = i;
            this.T = wueVar;
            this.U = bwe.b;
            this.j = false;
            this.i = false;
            int u02 = ave.u0(ave.Fd, wueVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            if (o) {
                f = 0.12f;
            } else {
                f = 0.1f;
            }
            this.x = ave.q1(f, u02);
            this.C = h();
            int u03 = ave.u0(ave.Hd, wueVar);
            this.y = u03;
            return tmVar2.a(u03, false);
        }
        int i4 = z77Var.K1;
        gnc gncVar2 = null;
        s8d s8dVar4 = null;
        gncVar2 = null;
        gncVar2 = null;
        gncVar2 = null;
        gncVar2 = null;
        gncVar2 = null;
        gncVar2 = null;
        gncVar2 = null;
        if (i == 4 && (facVar4 = z77Var.k) != null && z77.s1(facVar4) != null && (z77.s1(z77Var.k) instanceof nfc)) {
            long j = z77.s1(z77Var.k).user_id;
            if (j != 0) {
                s8dVar4 = gg7.w1(i4).b2(Long.valueOf(j));
            }
            s8d s8dVar5 = s8dVar4;
            if (!z77Var.c4() && i != 2 && s8dVar5 != null) {
                dnc dncVar3 = s8dVar5.color;
                if (dncVar3 instanceof gnc) {
                    return l(z77Var, (gnc) dncVar3, wueVar);
                }
            }
            if (s8dVar5 != null) {
                i3 = iif.f(s8dVar5);
                tmVar = tmVar2;
                this.v = iif.g(s8dVar5);
            } else {
                tmVar = tmVar2;
                i3 = 0;
            }
            m(z77Var, i3, wueVar);
            this.x = ave.q1(0.1f, this.z);
            this.y = this.z;
        } else {
            tmVar = tmVar2;
            if (i != 0 && (z77Var.e1 >= 0 || (z77Var.k != null && (((z77Var.D3() || nth.B(z77.E0(z77Var.k))) && s8dVar3 != null) || ((z77Var.B3() && iqbVar != null) || (((facVar3 = z77Var.k) != null && (jfcVar3 = facVar3.fwd_from) != null && jfcVar3.from_id != null) || (z77Var.E4() && (dncVar2 = z77Var.Z0) != null && dncVar2.color != -1))))))) {
                int i5 = z77Var.e1;
                if (i5 < 0) {
                    if (z77Var.E4() && (dncVar = z77Var.Z0) != null && (i2 = dncVar.color) != -1) {
                        if (i == 3) {
                            this.v = dncVar.background_emoji_id;
                        }
                    } else {
                        fac facVar5 = z77Var.k;
                        if (facVar5 != null && (jfcVar2 = facVar5.fwd_from) != null && (bncVar = jfcVar2.from_id) != null) {
                            long n = nth.n(bncVar);
                            i2 = 5;
                            if (n < 0) {
                                iqb O0 = gg7.w1(i4).O0(Long.valueOf(-n));
                                if (!z77Var.c4() && i != 2 && O0 != null) {
                                    dnc dncVar4 = O0.color;
                                    if (dncVar4 instanceof gnc) {
                                        return l(z77Var, (gnc) dncVar4, wueVar);
                                    }
                                }
                                if (O0 != null) {
                                    i2 = gd2.F(O0);
                                }
                                if (i == 3) {
                                    this.v = gd2.G(O0);
                                }
                            } else {
                                s8d b2 = gg7.w1(i4).b2(Long.valueOf(n));
                                if (!z77Var.c4() && i != 2 && b2 != null) {
                                    dnc dncVar5 = b2.color;
                                    if (dncVar5 instanceof gnc) {
                                        return l(z77Var, (gnc) dncVar5, wueVar);
                                    }
                                }
                                if (b2 != null) {
                                    i2 = iif.f(b2);
                                }
                                if (i == 3) {
                                    this.v = iif.g(b2);
                                }
                            }
                        } else if (nth.B(z77.E0(facVar5)) && s8dVar3 != null) {
                            if (z77Var.c4()) {
                                s8dVar2 = zhf.h(i4).f();
                            } else {
                                s8dVar2 = s8dVar3;
                            }
                            if (s8dVar2 != null) {
                                s8dVar3 = s8dVar2;
                            }
                            if (!z77Var.c4() && i != 2) {
                                dnc dncVar6 = s8dVar3.color;
                                if (dncVar6 instanceof gnc) {
                                    return l(z77Var, (gnc) dncVar6, wueVar);
                                }
                            }
                            i5 = iif.f(s8dVar3);
                            if (i == 3) {
                                this.v = iif.g(s8dVar3);
                            }
                        } else if (z77Var.D3() && s8dVar3 != null) {
                            if (!z77Var.c4() && i != 2) {
                                dnc dncVar7 = s8dVar3.color;
                                if (dncVar7 instanceof gnc) {
                                    return l(z77Var, (gnc) dncVar7, wueVar);
                                }
                            }
                            i5 = iif.f(s8dVar3);
                            if (i == 3) {
                                this.v = iif.g(s8dVar3);
                            }
                        } else if (z77Var.B3() && iqbVar != null) {
                            if (!z77Var.c4() && i != 2) {
                                dnc dncVar8 = iqbVar.color;
                                if (dncVar8 instanceof gnc) {
                                    return l(z77Var, (gnc) dncVar8, wueVar);
                                }
                            }
                            if (iqbVar.signature_profiles) {
                                long d1 = z77Var.d1();
                                if (d1 >= 0) {
                                    s8d b22 = gg7.w1(i4).b2(Long.valueOf(d1));
                                    F = iif.f(b22);
                                    if (i == 3) {
                                        this.v = iif.g(b22);
                                    }
                                } else {
                                    iqb O02 = gg7.w1(i4).O0(Long.valueOf(-d1));
                                    F = gd2.F(O02);
                                    if (i == 3) {
                                        this.v = gd2.G(O02);
                                    }
                                }
                                i5 = F;
                            } else {
                                i5 = gd2.F(iqbVar);
                                if (i == 3) {
                                    this.v = gd2.G(iqbVar);
                                }
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i2;
                }
                m(z77Var, i5, wueVar);
                this.x = ave.q1(0.1f, this.z);
                this.y = this.z;
            } else if (i == 0 && (z77Var.e1 >= 0 || ((facVar = z77Var.k) != null && z77Var.C != null && (ihcVar = facVar.reply_to) != null && (((jfcVar = ihcVar.reply_from) == null || TextUtils.isEmpty(jfcVar.from_name)) && (facVar2 = (z77Var2 = z77Var.C).k) != null && facVar2.from_id != null && (z77Var2.D3() || nth.B(z77.E0(z77Var.k)) || z77Var.C.B3()))))) {
                int i6 = z77Var.e1;
                if (i6 < 0) {
                    boolean B = nth.B(z77.E0(z77Var.C.k));
                    z77 z77Var3 = z77Var.C;
                    if (B) {
                        if (z77Var3.c4()) {
                            s8dVar3 = zhf.h(z77Var.C.K1).f();
                        }
                        if (s8dVar3 != null) {
                            i6 = iif.f(s8dVar3);
                            this.v = iif.g(s8dVar3);
                        }
                        i6 = 0;
                    } else if (z77Var3.D3()) {
                        s8d b23 = gg7.w1(i4).b2(Long.valueOf(z77Var.C.k.from_id.user_id));
                        if (!z77Var.c4() && i != 2 && b23 != null) {
                            dnc dncVar9 = b23.color;
                            if (dncVar9 instanceof gnc) {
                                return l(z77Var, (gnc) dncVar9, wueVar);
                            }
                        }
                        if (b23 != null) {
                            dnc dncVar10 = b23.color;
                            if (dncVar10 instanceof gnc) {
                                gncVar2 = (gnc) dncVar10;
                            }
                        }
                        if (b23 != null) {
                            i6 = iif.f(b23);
                            this.v = iif.g(b23);
                        }
                        i6 = 0;
                    } else {
                        if (z77Var.C.B3()) {
                            iqb O03 = gg7.w1(i4).O0(Long.valueOf(z77Var.C.k.from_id.channel_id));
                            if (!z77Var.c4() && i != 2 && O03 != null) {
                                dnc dncVar11 = O03.color;
                                if (dncVar11 instanceof gnc) {
                                    return l(z77Var, (gnc) dncVar11, wueVar);
                                }
                            }
                            if (O03 != null) {
                                dnc dncVar12 = O03.color;
                                if (dncVar12 instanceof gnc) {
                                    gncVar2 = (gnc) dncVar12;
                                }
                            }
                            if (O03 != null) {
                                i6 = gd2.F(O03);
                                this.v = gd2.G(O03);
                            }
                        }
                        i6 = 0;
                    }
                }
                gnc gncVar3 = gncVar2;
                m(z77Var.C, i6, wueVar);
                if (gncVar3 != null) {
                    if (o && (gncVar3.flags & 2) != 0) {
                        arrayList = gncVar3.dark_colors;
                    } else {
                        arrayList = gncVar3.colors;
                    }
                    if (arrayList != null && arrayList.size() >= 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.i = z2;
                    if (arrayList != null && arrayList.size() >= 3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.j = z3;
                    this.v = gncVar3.background_emoji_id;
                    this.w = gncVar3.gift_emoji_id;
                }
                this.x = ave.q1(0.1f, this.z);
                this.y = this.z;
            } else {
                this.i = false;
                this.j = false;
                int u04 = ave.u0(ave.Fd, wueVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = ave.q1(0.1f, u04);
                this.y = ave.u0(ave.Hd, wueVar);
            }
        }
        if (z77Var.f6()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = ave.u0(ave.Id, wueVar);
        } else if (z77Var.c4() || i == 2) {
            if (i == 2 && !z77Var.c4()) {
                u0 = ave.u0(ave.Yk, wueVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                int i7 = ave.Lb;
                Integer x0 = ave.x0(i7, wueVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i7 = ave.Mb;
                    }
                    u0 = ave.u0(i7, wueVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = ave.q1(0.2f, u0);
                this.A = ave.q1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = ave.q1(0.35f, u0);
            }
            int i8 = this.B;
            if (o) {
                f2 = 0.12f;
            }
            this.x = ave.q1(f2, i8);
            int i9 = ave.Nb;
            this.y = ave.u0(i9, wueVar);
            if (oia.B0 && z77Var.c4()) {
                this.x = en2.l(ave.u0(ave.Ia, wueVar), ave.y0(wueVar));
                this.y = ave.x0(i9, wueVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = z77Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        int i10 = (this.v > 0L ? 1 : (this.v == 0L ? 0 : -1));
        View view = this.D;
        if (i10 != 0 && this.t == null && view != null) {
            this.t = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof hc2) ? view.isAttachedToWindow() : ((hc2) view).R0) {
                this.t.a();
            }
        }
        cn cnVar = this.t;
        if (cnVar != null && cnVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof hc2) ? view.isAttachedToWindow() : ((hc2) view).R0) {
                this.u.a();
            }
        }
        cn cnVar2 = this.u;
        if (cnVar2 != null) {
            cnVar2.j(this.w, true);
        }
        this.C = h();
        return tmVar.a(this.y, false);
    }

    public final void b() {
        pf9 pf9Var;
        if (this.R && this.U != bwe.b) {
            try {
                pf9Var = this;
            } catch (Exception e) {
                e = e;
                pf9Var = this;
            }
            try {
                pf9Var.a(null, null, null, this.T, this.S);
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                pf9Var.R = false;
                qe4.g(exc, true);
            }
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(pm.M((int) Math.floor(oia.U0 / 3.0f)), pm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = pm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = pm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(pm.M((int) Math.floor(oia.U0 / 3.0f)), pm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        vm vmVar;
        float e;
        int i;
        cn cnVar;
        float f2;
        b();
        if (!z2) {
            int q1 = ave.q1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(q1);
            float[] fArr = this.e;
            if (q7i.a(fArr)) {
                float f3 = fArr[0];
                canvas.drawRoundRect(rectF, f3, f3, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        cn cnVar2 = this.t;
        if (cnVar2 != null) {
            if (!this.c0) {
                Drawable drawable = cnVar2.f[0];
                if ((drawable instanceof en) && (vmVar = ((en) drawable).k) != null && vmVar.B()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    e = this.L.e(z3);
                    if (e <= 0.0f && this.r > 0.0f) {
                        if (this.a0 == null) {
                            i = 0;
                            this.a0 = new of9[]{new of9(4.0f, -6.33f, 1.0f, 1.0f), new of9(30.0f, 3.0f, 0.78f, 0.9f), new of9(46.0f, -17.0f, 0.6f, 0.6f), new of9(69.66f, -0.666f, 0.87f, 0.7f), new of9(98.0f, -12.6f, 1.03f, 0.3f), new of9(51.0f, 24.0f, 1.0f, 0.5f), new of9(6.33f, 20.0f, 0.77f, 0.7f), new of9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new of9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                        } else {
                            i = 0;
                        }
                        canvas.save();
                        canvas.clipRect(rectF);
                        canvas.translate(0.0f, this.b0);
                        float max = Math.max(rectF.right - pm.M(15.0f), rectF.centerX());
                        if (z) {
                            max -= pm.M(12.0f);
                        }
                        float min = Math.min(rectF.centerY(), rectF.top + pm.M(21.0f));
                        cn cnVar3 = this.u;
                        if (cnVar3 != null) {
                            cnVar3.w = (int) (f * 255.0f);
                        }
                        this.t.k(Integer.valueOf(this.C));
                        int i2 = i;
                        while (true) {
                            of9[] of9VarArr = this.a0;
                            if (i2 < of9VarArr.length) {
                                if (i2 != 0 || (cnVar = this.u) == null || this.w == 0) {
                                    cnVar = this.t;
                                }
                                of9 of9Var = of9VarArr[i2];
                                if (!of9Var.e || z) {
                                    if (cnVar == this.u) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.3f;
                                    }
                                    cnVar.w = (int) (f2 * 255.0f * of9Var.d * this.r);
                                    float M = max - pm.M(of9Var.a);
                                    float M2 = pm.M(of9Var.b) + min;
                                    float M3 = pm.M(10.0f) * of9Var.c * e;
                                    cnVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                                    cnVar.draw(canvas);
                                }
                                i2++;
                            } else {
                                canvas.restore();
                                return;
                            }
                        }
                    }
                }
            }
            z3 = true;
            e = this.L.e(z3);
            if (e <= 0.0f) {
            }
        }
    }

    public final void f(android.graphics.Canvas r27, android.graphics.RectF r28, float r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf9.f(android.graphics.Canvas, android.graphics.RectF, float):void");
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        ge6 ge6Var;
        float max = Math.max(pm.M((int) Math.floor(oia.U0 / 3.0f)), pm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = pm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = pm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(pm.M((int) Math.floor(oia.U0 / 3.0f)), pm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((ge6Var = this.h) == null || !ge6Var.d())) {
            ge6 ge6Var2 = this.h;
            if (ge6Var2 != null) {
                ge6Var2.b = -1L;
                return;
            }
            return;
        }
        ge6 ge6Var3 = this.h;
        if (ge6Var3 == null) {
            ge6Var3 = new ge6();
            this.h = ge6Var3;
            ge6Var3.D = true;
            ge6Var3.t = 3.5f;
            ge6Var3.u = 0.5f;
        }
        ge6Var3.g(ave.q1(0.1f, this.z), ave.q1(0.3f, this.z), ave.q1(0.3f, this.z), ave.q1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(pm.M(1.0f));
        this.h.setAlpha((int) (f4 * 255.0f));
        this.h.draw(canvas);
        View view = this.D;
        if (view != null) {
            view.invalidate();
        }
    }

    public final int h() {
        if (this.V) {
            return this.A;
        }
        return this.z;
    }

    public final void i() {
        long currentTimeMillis = System.currentTimeMillis();
        float e = this.M.e(this.W);
        this.X = (((float) Math.min(30L, currentTimeMillis - this.Z)) * e) + this.X;
        this.Y = (((float) Math.min(30L, currentTimeMillis - this.Z)) * e) + this.Y;
        this.Z = currentTimeMillis;
    }

    public final void j(float f) {
        this.b0 = f;
    }

    public final void k() {
        this.F.a(this.z, true);
        this.G.a(this.A, true);
        this.J.g(this.i, true);
        this.I.a(this.y, true);
        this.E.a(this.x, true);
        cn cnVar = this.t;
        if (cnVar != null) {
            cnVar.d.f(true, 1.0f);
        }
    }

    public final int l(z77 z77Var, gnc gncVar, wue wueVar) {
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        boolean z;
        boolean z2;
        int i2;
        if (wueVar != null) {
            o = wueVar.a();
        } else {
            o = ave.I.o();
        }
        if (o && (gncVar.flags & 1) != 0) {
            i = gncVar.dark_accent_color;
        } else {
            i = gncVar.accent_color;
        }
        if (o && (gncVar.flags & 2) != 0) {
            arrayList = gncVar.dark_colors;
        } else {
            arrayList = gncVar.colors;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != gncVar.collectible_id) {
            if (z77Var != null) {
                i2 = z77Var.j1();
            } else {
                i2 = 0;
            }
            if (i2 == this.O) {
                this.q++;
            }
            this.P = 0;
            this.Q = gncVar.collectible_id;
            this.O = i2;
        }
        this.V = false;
        this.z = gncVar.colors.get(0).intValue() | (-16777216);
        if (arrayList.size() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        if (z) {
            this.A = gncVar.colors.get(1).intValue() | (-16777216);
        }
        if (arrayList.size() >= 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j = z2;
        if (z2) {
            this.B = gncVar.colors.get(2).intValue() | (-16777216);
        }
        int i3 = i | (-16777216);
        this.y = i3;
        this.x = ave.q1(0.1f, i3);
        long j = gncVar.background_emoji_id;
        this.v = j;
        this.w = gncVar.gift_emoji_id;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        View view = this.D;
        if (i4 != 0 && this.t == null && view != null) {
            this.t = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof hc2) ? view.isAttachedToWindow() : ((hc2) view).R0) {
                this.t.a();
            }
        }
        cn cnVar = this.t;
        if (cnVar != null && cnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof hc2) ? view.isAttachedToWindow() : ((hc2) view).R0) {
                this.u.a();
            }
        }
        cn cnVar2 = this.u;
        if (cnVar2 != null) {
            cnVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(z77 z77Var, int i, wue wueVar) {
        int i2;
        wf7 wf7Var;
        boolean z;
        int i3;
        int i4;
        if (wueVar != null) {
            wueVar.a();
        } else {
            ave.i1();
        }
        boolean z2 = true;
        if (this.P != i) {
            if (z77Var != null) {
                i4 = z77Var.j1();
            } else {
                i4 = 0;
            }
            if (i4 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = i4;
        }
        if (i < 7) {
            int u0 = ave.u0(ave.l8[i], wueVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        if (z77Var != null) {
            i2 = z77Var.K1;
        } else {
            i2 = zhf.w0;
        }
        a01 a01Var = gg7.w1(i2).K3;
        if (a01Var != null) {
            wf7Var = a01Var.g(i);
        } else {
            wf7Var = null;
        }
        if (wf7Var == null) {
            if (z77Var != null && z77Var.c4()) {
                i3 = ave.Lb;
            } else {
                i3 = ave.Fd;
            }
            int u02 = ave.u0(i3, wueVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = wf7Var.e(0, wueVar);
        this.A = wf7Var.e(1, wueVar);
        int e = wf7Var.e(2, wueVar);
        this.B = e;
        int i5 = this.A;
        int i6 = this.z;
        if (i5 != i6) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        if (e == i6) {
            z2 = false;
        }
        this.j = z2;
        if (z2) {
            this.B = i5;
            this.A = e;
        }
    }

    public final int n(wue wueVar) {
        View view;
        this.R = false;
        int i = ave.k7;
        this.y = ave.u0(i, wueVar);
        this.z = ave.u0(i, wueVar);
        this.i = false;
        this.j = false;
        this.x = ave.q1(0.1f, ave.u0(i, wueVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof hc2) ? view.isAttachedToWindow() : ((hc2) view).R0) {
                this.t.a();
            }
        }
        cn cnVar = this.t;
        if (cnVar != null && cnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        ge6 ge6Var;
        boolean z2 = this.W;
        if (!z) {
            if (z2) {
                this.X = 0.0f;
                ge6 ge6Var2 = this.h;
                if (ge6Var2 != null) {
                    ge6Var2.a();
                }
            }
        } else if (!z2 && (ge6Var = this.h) != null) {
            ge6Var.c = -1L;
            ge6Var.b = -1L;
        }
        this.W = z;
    }

    public final void p(int i, boolean z) {
        float f;
        this.R = false;
        this.V = false;
        this.j = false;
        this.i = false;
        this.B = i;
        this.A = i;
        this.z = i;
        if (z) {
            f = 0.12f;
        } else {
            f = 0.1f;
        }
        this.x = ave.q1(f, i);
        this.C = i;
    }
}
