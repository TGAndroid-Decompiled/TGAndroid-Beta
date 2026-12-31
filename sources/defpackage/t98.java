package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
public class t98 extends FrameLayout implements tue {
    public wf7 H;
    public byte I;
    public final RectF J;
    public final wue a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final nd0 e;
    public final ts1 f;
    public final kpa h;
    public boolean n;
    public final cn r;
    public final cn s;
    public final cn w;
    public final g9b x;
    public final un y;

    public t98(int i, long j, wue wueVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        nd0 nd0Var = new nd0((wue) null);
        this.e = nd0Var;
        this.w = new cn(pm.M(20.0f), 13, this, false);
        this.x = new g9b(this);
        this.y = new un(320L, this, t43.h);
        this.J = new RectF();
        this.b = i;
        this.a = wueVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        ts1 ts1Var = new ts1((byte) 2, context, this);
        this.f = ts1Var;
        this.r = new cn(pm.M(17.0f), ts1Var);
        this.s = new cn(pm.M(24.0f), ts1Var);
        ts1Var.setLeftDrawableOutside(true);
        ts1Var.setRightDrawableOutside(true);
        ts1Var.setTextColor(-1);
        ts1Var.setTextSize(20);
        ts1Var.setTypeface(pm.o());
        ts1Var.setWidthWrapContent(true);
        addView(ts1Var, g2i.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        kpa kpaVar = new kpa(context);
        this.h = kpaVar;
        kpaVar.setTextSize(14);
        kpaVar.setTextColor(-2130706433);
        kpaVar.setGravity(1);
        addView(kpaVar, g2i.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.o0(pm.M(96.0f));
        if (z) {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                r = "";
            } else {
                r = O0.title;
            }
            nd0Var.o(O0);
            imageReceiver.S(O0, nd0Var, null);
            c = nth.c(O0);
            if (O0 != null) {
                j2 = nth.f(O0.emoji_status);
            }
        } else {
            s8d f = zhf.h(i).f();
            r = iif.r(f);
            nd0Var.p(f);
            imageReceiver.S(f, nd0Var, null);
            c = nth.c(f);
            if (f != null) {
                j2 = nth.f(f.emoji_status);
            }
        }
        try {
            r = wx3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            iqb O02 = gg7.w1(i).O0(Long.valueOf(j3));
            lqb P0 = gg7.w1(i).P0(j3);
            if (P0 != null && P0.participants_count > 0) {
                boolean V = gd2.V(O02);
                kpa kpaVar2 = this.h;
                int i4 = P0.participants_count;
                if (V) {
                    kpaVar2.l(rf6.H(',', "Subscribers", i4), false);
                } else {
                    kpaVar2.l(rf6.H(',', "Members", i4), false);
                }
            } else if (O02 != null && O02.participants_count > 0) {
                boolean V2 = gd2.V(O02);
                kpa kpaVar3 = this.h;
                int i5 = O02.participants_count;
                if (V2) {
                    kpaVar3.l(rf6.H(',', "Subscribers", i5), false);
                } else {
                    kpaVar3.l(rf6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = gd2.t0(O02);
                boolean V3 = gd2.V(O02);
                kpa kpaVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752247;
                    } else {
                        i3 = 2131752258;
                    }
                    kpaVar4.l(rf6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748244;
                    } else {
                        i2 = 2131748247;
                    }
                    kpaVar4.l(rf6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(rf6.M0(2131747358, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        wf7 wf7Var;
        wue wueVar = this.a;
        if (i >= 14) {
            a01 a01Var = gg7.w1(zhf.w0).K3;
            if (a01Var != null) {
                wf7Var = a01Var.g(i);
            } else {
                wf7Var = null;
            }
            if (wf7Var != null) {
                int f = wf7Var.f();
                u0 = ave.u0(ave.j8[nd0.e(f)], wueVar);
                u02 = ave.u0(ave.k8[nd0.e(f)], wueVar);
            } else {
                long j = i;
                u0 = ave.u0(ave.j8[nd0.d(j)], wueVar);
                u02 = ave.u0(ave.k8[nd0.d(j)], wueVar);
            }
        } else {
            long j2 = i;
            u0 = ave.u0(ave.j8[nd0.d(j2)], wueVar);
            u02 = ave.u0(ave.k8[nd0.d(j2)], wueVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.v8));
        hashSet.add(Integer.valueOf(ave.h6));
        hashSet.add(Integer.valueOf(ave.ii));
        hashSet.add(Integer.valueOf(ave.b8));
    }

    public void b(int i, boolean z) {
        wf7 g;
        a01 a01Var = gg7.w1(this.b).L3;
        if (a01Var == null) {
            g = null;
        } else {
            g = a01Var.g(i);
        }
        c(g, z);
    }

    public final void c(wf7 wf7Var, boolean z) {
        boolean o;
        this.H = wf7Var;
        wue wueVar = this.a;
        if (wueVar != null) {
            o = wueVar.a();
        } else {
            o = ave.I.o();
        }
        ts1 ts1Var = this.f;
        kpa kpaVar = this.h;
        cn cnVar = this.r;
        cn cnVar2 = this.s;
        cn cnVar3 = this.w;
        if (wf7Var != null) {
            int i = wf7Var.a;
            if (i != 0) {
                cnVar3.k(Integer.valueOf(i));
            } else {
                cnVar3.k(Integer.valueOf(w98.H0(wf7Var.c(o))));
            }
            cnVar2.k(Integer.valueOf(en2.f(0.25f, wf7Var.m(ave.I.o()), -1)));
            cnVar.k(Integer.valueOf(en2.f(0.25f, wf7Var.m(ave.I.o()), -1)));
            int f = en2.f(0.5f, wf7Var.m(o), wf7Var.n(o));
            int i2 = ave.m8;
            if (!ave.d1(ave.u0(i2, wueVar))) {
                kpaVar.setTextColor(f);
            } else {
                kpaVar.setTextColor(ave.z(o, ave.u0(i2, wueVar), f, ave.u0(ave.b8, wueVar), f));
            }
            ts1Var.setTextColor(-1);
        } else {
            int i3 = ave.m8;
            if (pm.B(ave.u0(i3, wueVar)) > 0.8f) {
                cnVar3.k(Integer.valueOf(ave.u0(ave.h6, wueVar)));
            } else if (pm.B(ave.u0(i3, wueVar)) < 0.2f) {
                cnVar3.k(Integer.valueOf(ave.q1(0.5f, ave.u0(ave.u8, wueVar))));
            } else {
                cnVar3.k(Integer.valueOf(w98.H0(ave.u0(i3, wueVar))));
            }
            int i4 = ave.ii;
            cnVar2.k(Integer.valueOf(ave.u0(i4, wueVar)));
            cnVar.k(Integer.valueOf(ave.u0(i4, wueVar)));
            kpaVar.setTextColor(ave.u0(ave.v8, wueVar));
            ts1Var.setTextColor(ave.u0(ave.u8, wueVar));
        }
        this.I = (byte) 0;
        this.x.c(wf7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        boolean o;
        int i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        cn cnVar = this.w;
        if (i2 == 0) {
            cnVar.g(null, z2);
        } else {
            cnVar.j(j, z2);
        }
        wue wueVar = this.a;
        if (wueVar != null) {
            o = wueVar.a();
        } else {
            o = ave.I.o();
        }
        wf7 wf7Var = this.H;
        if (wf7Var != null) {
            int i3 = wf7Var.a;
            if (i3 != 0) {
                cnVar.k(Integer.valueOf(i3));
            } else {
                cnVar.k(Integer.valueOf(w98.H0(wf7Var.c(o))));
            }
        } else {
            int i4 = ave.m8;
            if (pm.B(ave.u0(i4, wueVar)) > 0.8f) {
                cnVar.k(Integer.valueOf(ave.u0(ave.h6, wueVar)));
            } else if (pm.B(ave.u0(i4, wueVar)) < 0.2f) {
                cnVar.k(Integer.valueOf(ave.q1(0.5f, ave.v0(null, ave.u8, false))));
            } else {
                cnVar.k(Integer.valueOf(w98.H0(ave.v0(null, i4, false))));
            }
        }
        wf7 wf7Var2 = this.H;
        cn cnVar2 = this.s;
        if (wf7Var2 != null) {
            int e = wf7Var2.e(1, wueVar);
            boolean o2 = this.H.o(o);
            wf7 wf7Var3 = this.H;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            cnVar2.k(Integer.valueOf(en2.f(0.5f, e, wf7Var3.e(i, wueVar))));
        } else {
            cnVar2.k(Integer.valueOf(ave.u0(ave.ii, wueVar)));
        }
        this.I = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int width = getWidth();
        RectF rectF = this.J;
        rectF.set((getWidth() - pm.M(86.0f)) / 2.0f, getHeight() - pm.M(168.0f), (pm.M(86.0f) + width) / 2.0f, getHeight() - pm.M(82.0f));
        aua.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int M = pm.M(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.o0(M);
        imageReceiver.i0(rectF);
        imageReceiver.g(canvas);
        float width2 = (rectF.width() / 2.0f) + pm.M(4.0f);
        if (this.n) {
            f2 = 22.0f;
        } else {
            f2 = 58.0f;
        }
        float M2 = pm.M(f2);
        canvas.drawRoundRect(rectF.centerX() - width2, rectF.centerY() - width2, rectF.centerX() + width2, rectF.centerY() + width2, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        boolean o;
        int j2;
        int[] iArr;
        cn cnVar = this.s;
        cnVar.j(j, z2);
        cnVar.m(z, z2);
        wue wueVar = this.a;
        if (wueVar != null) {
            o = wueVar.a();
        } else {
            o = ave.I.o();
        }
        wf7 wf7Var = this.H;
        if (wf7Var != null) {
            int h = wf7Var.h(o);
            boolean o2 = this.H.o(o);
            wf7 wf7Var2 = this.H;
            if (o2) {
                if (o) {
                    iArr = wf7Var2.h;
                } else {
                    iArr = wf7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = wf7Var2.j(o);
            }
            cnVar.k(Integer.valueOf(en2.f(0.5f, h, j2)));
        } else {
            cnVar.k(Integer.valueOf(ave.u0(ave.ii, wueVar)));
        }
        this.I = (byte) 2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w.a();
        this.d.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w.b();
        this.d.J();
    }

    public void setForum(boolean z) {
        if (this.n != z) {
            invalidate();
        }
        this.n = z;
    }

    @Override
    public final void updateColors() {
        cn cnVar;
        cn cnVar2;
        ts1 ts1Var;
        kpa kpaVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        cn cnVar3 = this.w;
        if (cnVar3 != null && (cnVar = this.s) != null && (cnVar2 = this.r) != null && (ts1Var = this.f) != null && (kpaVar = this.h) != null) {
            wue wueVar = this.a;
            try {
                if (wueVar != null) {
                    o = wueVar.a();
                } else {
                    o = ave.I.o();
                }
                wf7 wf7Var = this.H;
                if (wf7Var != null) {
                    int i = wf7Var.a;
                    if (i != 0) {
                        cnVar3.k(Integer.valueOf(i));
                    } else {
                        cnVar3.k(Integer.valueOf(w98.H0(wf7Var.c(o))));
                    }
                    cnVar2.k(Integer.valueOf(en2.f(0.25f, this.H.m(ave.I.o()), -1)));
                    byte b = this.I;
                    if (b == 1) {
                        int e2 = this.H.e(1, wueVar);
                        boolean o2 = this.H.o(o);
                        wf7 wf7Var2 = this.H;
                        if (o2) {
                            e = wf7Var2.e(4, wueVar);
                        } else {
                            e = wf7Var2.e(2, wueVar);
                        }
                        cnVar.k(Integer.valueOf(en2.f(0.5f, e2, e)));
                    } else {
                        wf7 wf7Var3 = this.H;
                        if (b == 2) {
                            int h = wf7Var3.h(o);
                            boolean o3 = this.H.o(o);
                            wf7 wf7Var4 = this.H;
                            if (o3) {
                                if (o) {
                                    iArr = wf7Var4.h;
                                } else {
                                    iArr = wf7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = wf7Var4.j(o);
                            }
                            cnVar.k(Integer.valueOf(en2.f(0.5f, h, j)));
                        } else {
                            cnVar.k(Integer.valueOf(en2.f(0.25f, wf7Var3.m(ave.I.o()), -1)));
                        }
                    }
                    int f = en2.f(0.5f, this.H.m(o), this.H.n(o));
                    int i2 = ave.m8;
                    if (!ave.d1(ave.u0(i2, wueVar))) {
                        kpaVar.setTextColor(f);
                    } else {
                        kpaVar.setTextColor(ave.z(o, ave.u0(i2, wueVar), f, ave.u0(ave.b8, wueVar), f));
                    }
                    ts1Var.setTextColor(-1);
                } else {
                    int i3 = ave.m8;
                    if (pm.B(ave.u0(i3, wueVar)) > 0.8f) {
                        cnVar3.k(Integer.valueOf(ave.u0(ave.h6, wueVar)));
                    } else if (pm.B(ave.u0(i3, wueVar)) < 0.2f) {
                        cnVar3.k(Integer.valueOf(ave.q1(0.5f, ave.u0(ave.u8, wueVar))));
                    } else {
                        cnVar3.k(Integer.valueOf(w98.H0(ave.u0(i3, wueVar))));
                    }
                    int i4 = ave.ii;
                    cnVar.k(Integer.valueOf(ave.u0(i4, wueVar)));
                    cnVar2.k(Integer.valueOf(ave.u0(i4, wueVar)));
                    kpaVar.setTextColor(ave.u0(ave.v8, wueVar));
                    ts1Var.setTextColor(ave.u0(ave.u8, wueVar));
                }
                invalidate();
            } catch (Exception e3) {
                qe4.g(e3, true);
            }
        }
    }
}
