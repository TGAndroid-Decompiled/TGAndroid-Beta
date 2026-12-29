package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
public class ke8 extends FrameLayout implements rle {
    public ck7 H;
    public byte I;
    public final RectF J;
    public final ule a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final sd0 e;
    public final rt1 f;
    public final bwa h;
    public boolean n;
    public final an r;
    public final an s;
    public final an w;
    public final kgb x;
    public final sn y;

    public ke8(int i, long j, ule uleVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        sd0 sd0Var = new sd0((ule) null);
        this.e = sd0Var;
        this.w = new an(nm.M(20.0f), 13, this, false);
        this.x = new kgb(this);
        this.y = new sn(320L, this, i63.h);
        this.J = new RectF();
        this.b = i;
        this.a = uleVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        rt1 rt1Var = new rt1((byte) 2, context, this);
        this.f = rt1Var;
        this.r = new an(nm.M(17.0f), rt1Var);
        this.s = new an(nm.M(24.0f), rt1Var);
        rt1Var.setLeftDrawableOutside(true);
        rt1Var.setRightDrawableOutside(true);
        rt1Var.setTextColor(-1);
        rt1Var.setTextSize(20);
        rt1Var.setTypeface(nm.o());
        rt1Var.setWidthWrapContent(true);
        addView(rt1Var, euh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        bwa bwaVar = new bwa(context);
        this.h = bwaVar;
        bwaVar.setTextSize(14);
        bwaVar.setTextColor(-2130706433);
        bwaVar.setGravity(1);
        addView(bwaVar, euh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.o0(nm.M(96.0f));
        if (z) {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                r = "";
            } else {
                r = O0.title;
            }
            sd0Var.o(O0);
            imageReceiver.S(O0, sd0Var, null);
            c = gj3.c(O0);
            if (O0 != null) {
                j2 = gj3.f(O0.emoji_status);
            }
        } else {
            k2d f = t9f.h(i).f();
            r = faf.r(f);
            sd0Var.p(f);
            imageReceiver.S(f, sd0Var, null);
            c = gj3.c(f);
            if (f != null) {
                j2 = gj3.f(f.emoji_status);
            }
        }
        try {
            r = oz3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            bxb O02 = mk7.w1(i).O0(Long.valueOf(j3));
            dxb P0 = mk7.w1(i).P0(j3);
            if (P0 != null && P0.participants_count > 0) {
                boolean V = qe2.V(O02);
                bwa bwaVar2 = this.h;
                int i4 = P0.participants_count;
                if (V) {
                    bwaVar2.l(fj6.H(',', "Subscribers", i4), false);
                } else {
                    bwaVar2.l(fj6.H(',', "Members", i4), false);
                }
            } else if (O02 != null && O02.participants_count > 0) {
                boolean V2 = qe2.V(O02);
                bwa bwaVar3 = this.h;
                int i5 = O02.participants_count;
                if (V2) {
                    bwaVar3.l(fj6.H(',', "Subscribers", i5), false);
                } else {
                    bwaVar3.l(fj6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = qe2.t0(O02);
                boolean V3 = qe2.V(O02);
                bwa bwaVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752247;
                    } else {
                        i3 = 2131752258;
                    }
                    bwaVar4.l(fj6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748244;
                    } else {
                        i2 = 2131748247;
                    }
                    bwaVar4.l(fj6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(fj6.M0(2131747358, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        ck7 ck7Var;
        ule uleVar = this.a;
        if (i >= 14) {
            l01 l01Var = mk7.w1(t9f.w0).K3;
            if (l01Var != null) {
                ck7Var = l01Var.g(i);
            } else {
                ck7Var = null;
            }
            if (ck7Var != null) {
                int f = ck7Var.f();
                u0 = yle.u0(yle.j8[sd0.e(f)], uleVar);
                u02 = yle.u0(yle.k8[sd0.e(f)], uleVar);
            } else {
                long j = i;
                u0 = yle.u0(yle.j8[sd0.d(j)], uleVar);
                u02 = yle.u0(yle.k8[sd0.d(j)], uleVar);
            }
        } else {
            long j2 = i;
            u0 = yle.u0(yle.j8[sd0.d(j2)], uleVar);
            u02 = yle.u0(yle.k8[sd0.d(j2)], uleVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.v8));
        hashSet.add(Integer.valueOf(yle.h6));
        hashSet.add(Integer.valueOf(yle.ii));
        hashSet.add(Integer.valueOf(yle.b8));
    }

    public void b(int i, boolean z) {
        ck7 g;
        l01 l01Var = mk7.w1(this.b).L3;
        if (l01Var == null) {
            g = null;
        } else {
            g = l01Var.g(i);
        }
        c(g, z);
    }

    public final void c(ck7 ck7Var, boolean z) {
        boolean o;
        this.H = ck7Var;
        ule uleVar = this.a;
        if (uleVar != null) {
            o = uleVar.a();
        } else {
            o = yle.I.o();
        }
        rt1 rt1Var = this.f;
        bwa bwaVar = this.h;
        an anVar = this.r;
        an anVar2 = this.s;
        an anVar3 = this.w;
        if (ck7Var != null) {
            int i = ck7Var.a;
            if (i != 0) {
                anVar3.k(Integer.valueOf(i));
            } else {
                anVar3.k(Integer.valueOf(ne8.H0(ck7Var.c(o))));
            }
            anVar2.k(Integer.valueOf(so2.f(0.25f, ck7Var.m(yle.I.o()), -1)));
            anVar.k(Integer.valueOf(so2.f(0.25f, ck7Var.m(yle.I.o()), -1)));
            int f = so2.f(0.5f, ck7Var.m(o), ck7Var.n(o));
            int i2 = yle.m8;
            if (!yle.d1(yle.u0(i2, uleVar))) {
                bwaVar.setTextColor(f);
            } else {
                bwaVar.setTextColor(yle.z(o, yle.u0(i2, uleVar), f, yle.u0(yle.b8, uleVar), f));
            }
            rt1Var.setTextColor(-1);
        } else {
            int i3 = yle.m8;
            if (nm.B(yle.u0(i3, uleVar)) > 0.8f) {
                anVar3.k(Integer.valueOf(yle.u0(yle.h6, uleVar)));
            } else if (nm.B(yle.u0(i3, uleVar)) < 0.2f) {
                anVar3.k(Integer.valueOf(yle.q1(0.5f, yle.u0(yle.u8, uleVar))));
            } else {
                anVar3.k(Integer.valueOf(ne8.H0(yle.u0(i3, uleVar))));
            }
            int i4 = yle.ii;
            anVar2.k(Integer.valueOf(yle.u0(i4, uleVar)));
            anVar.k(Integer.valueOf(yle.u0(i4, uleVar)));
            bwaVar.setTextColor(yle.u0(yle.v8, uleVar));
            rt1Var.setTextColor(yle.u0(yle.u8, uleVar));
        }
        this.I = (byte) 0;
        this.x.c(ck7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        boolean o;
        int i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        an anVar = this.w;
        if (i2 == 0) {
            anVar.g(null, z2);
        } else {
            anVar.j(j, z2);
        }
        ule uleVar = this.a;
        if (uleVar != null) {
            o = uleVar.a();
        } else {
            o = yle.I.o();
        }
        ck7 ck7Var = this.H;
        if (ck7Var != null) {
            int i3 = ck7Var.a;
            if (i3 != 0) {
                anVar.k(Integer.valueOf(i3));
            } else {
                anVar.k(Integer.valueOf(ne8.H0(ck7Var.c(o))));
            }
        } else {
            int i4 = yle.m8;
            if (nm.B(yle.u0(i4, uleVar)) > 0.8f) {
                anVar.k(Integer.valueOf(yle.u0(yle.h6, uleVar)));
            } else if (nm.B(yle.u0(i4, uleVar)) < 0.2f) {
                anVar.k(Integer.valueOf(yle.q1(0.5f, yle.v0(null, yle.u8, false))));
            } else {
                anVar.k(Integer.valueOf(ne8.H0(yle.v0(null, i4, false))));
            }
        }
        ck7 ck7Var2 = this.H;
        an anVar2 = this.s;
        if (ck7Var2 != null) {
            int e = ck7Var2.e(1, uleVar);
            boolean o2 = this.H.o(o);
            ck7 ck7Var3 = this.H;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            anVar2.k(Integer.valueOf(so2.f(0.5f, e, ck7Var3.e(i, uleVar))));
        } else {
            anVar2.k(Integer.valueOf(yle.u0(yle.ii, uleVar)));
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
        rectF.set((getWidth() - nm.M(86.0f)) / 2.0f, getHeight() - nm.M(168.0f), (nm.M(86.0f) + width) / 2.0f, getHeight() - nm.M(82.0f));
        s0b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int M = nm.M(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.o0(M);
        imageReceiver.i0(rectF);
        imageReceiver.g(canvas);
        float width2 = (rectF.width() / 2.0f) + nm.M(4.0f);
        if (this.n) {
            f2 = 22.0f;
        } else {
            f2 = 58.0f;
        }
        float M2 = nm.M(f2);
        canvas.drawRoundRect(rectF.centerX() - width2, rectF.centerY() - width2, rectF.centerX() + width2, rectF.centerY() + width2, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        boolean o;
        int j2;
        int[] iArr;
        an anVar = this.s;
        anVar.j(j, z2);
        anVar.m(z, z2);
        ule uleVar = this.a;
        if (uleVar != null) {
            o = uleVar.a();
        } else {
            o = yle.I.o();
        }
        ck7 ck7Var = this.H;
        if (ck7Var != null) {
            int h = ck7Var.h(o);
            boolean o2 = this.H.o(o);
            ck7 ck7Var2 = this.H;
            if (o2) {
                if (o) {
                    iArr = ck7Var2.h;
                } else {
                    iArr = ck7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = ck7Var2.j(o);
            }
            anVar.k(Integer.valueOf(so2.f(0.5f, h, j2)));
        } else {
            anVar.k(Integer.valueOf(yle.u0(yle.ii, uleVar)));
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
        an anVar;
        an anVar2;
        rt1 rt1Var;
        bwa bwaVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        an anVar3 = this.w;
        if (anVar3 != null && (anVar = this.s) != null && (anVar2 = this.r) != null && (rt1Var = this.f) != null && (bwaVar = this.h) != null) {
            ule uleVar = this.a;
            try {
                if (uleVar != null) {
                    o = uleVar.a();
                } else {
                    o = yle.I.o();
                }
                ck7 ck7Var = this.H;
                if (ck7Var != null) {
                    int i = ck7Var.a;
                    if (i != 0) {
                        anVar3.k(Integer.valueOf(i));
                    } else {
                        anVar3.k(Integer.valueOf(ne8.H0(ck7Var.c(o))));
                    }
                    anVar2.k(Integer.valueOf(so2.f(0.25f, this.H.m(yle.I.o()), -1)));
                    byte b = this.I;
                    if (b == 1) {
                        int e2 = this.H.e(1, uleVar);
                        boolean o2 = this.H.o(o);
                        ck7 ck7Var2 = this.H;
                        if (o2) {
                            e = ck7Var2.e(4, uleVar);
                        } else {
                            e = ck7Var2.e(2, uleVar);
                        }
                        anVar.k(Integer.valueOf(so2.f(0.5f, e2, e)));
                    } else {
                        ck7 ck7Var3 = this.H;
                        if (b == 2) {
                            int h = ck7Var3.h(o);
                            boolean o3 = this.H.o(o);
                            ck7 ck7Var4 = this.H;
                            if (o3) {
                                if (o) {
                                    iArr = ck7Var4.h;
                                } else {
                                    iArr = ck7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = ck7Var4.j(o);
                            }
                            anVar.k(Integer.valueOf(so2.f(0.5f, h, j)));
                        } else {
                            anVar.k(Integer.valueOf(so2.f(0.25f, ck7Var3.m(yle.I.o()), -1)));
                        }
                    }
                    int f = so2.f(0.5f, this.H.m(o), this.H.n(o));
                    int i2 = yle.m8;
                    if (!yle.d1(yle.u0(i2, uleVar))) {
                        bwaVar.setTextColor(f);
                    } else {
                        bwaVar.setTextColor(yle.z(o, yle.u0(i2, uleVar), f, yle.u0(yle.b8, uleVar), f));
                    }
                    rt1Var.setTextColor(-1);
                } else {
                    int i3 = yle.m8;
                    if (nm.B(yle.u0(i3, uleVar)) > 0.8f) {
                        anVar3.k(Integer.valueOf(yle.u0(yle.h6, uleVar)));
                    } else if (nm.B(yle.u0(i3, uleVar)) < 0.2f) {
                        anVar3.k(Integer.valueOf(yle.q1(0.5f, yle.u0(yle.u8, uleVar))));
                    } else {
                        anVar3.k(Integer.valueOf(ne8.H0(yle.u0(i3, uleVar))));
                    }
                    int i4 = yle.ii;
                    anVar.k(Integer.valueOf(yle.u0(i4, uleVar)));
                    anVar2.k(Integer.valueOf(yle.u0(i4, uleVar)));
                    bwaVar.setTextColor(yle.u0(yle.v8, uleVar));
                    rt1Var.setTextColor(yle.u0(yle.u8, uleVar));
                }
                invalidate();
            } catch (Exception e3) {
                ug4.g(e3, true);
            }
        }
    }
}
