package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
public class rc8 extends FrameLayout implements tie {
    public xi7 H;
    public byte I;
    public final RectF J;
    public final wie a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final sd0 e;
    public final pt1 f;
    public final hua h;
    public boolean n;
    public final an r;
    public final an s;
    public final an w;
    public final reb x;
    public final sn y;

    public rc8(int i, long j, wie wieVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        sd0 sd0Var = new sd0((wie) null);
        this.e = sd0Var;
        this.w = new an(nm.M(20.0f), 13, this, false);
        this.x = new reb(this);
        this.y = new sn(320L, this, h63.h);
        this.J = new RectF();
        this.b = i;
        this.a = wieVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        pt1 pt1Var = new pt1((byte) 2, context, this);
        this.f = pt1Var;
        this.r = new an(nm.M(17.0f), pt1Var);
        this.s = new an(nm.M(24.0f), pt1Var);
        pt1Var.setLeftDrawableOutside(true);
        pt1Var.setRightDrawableOutside(true);
        pt1Var.setTextColor(-1);
        pt1Var.setTextSize(20);
        pt1Var.setTypeface(nm.o());
        pt1Var.setWidthWrapContent(true);
        addView(pt1Var, nqh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        hua huaVar = new hua(context);
        this.h = huaVar;
        huaVar.setTextSize(14);
        huaVar.setTextColor(-2130706433);
        huaVar.setGravity(1);
        addView(huaVar, nqh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.o0(nm.M(96.0f));
        if (z) {
            tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                r = "";
            } else {
                r = O0.title;
            }
            sd0Var.o(O0);
            imageReceiver.S(O0, sd0Var, null);
            c = fj3.c(O0);
            if (O0 != null) {
                j2 = fj3.f(O0.emoji_status);
            }
        } else {
            qzc f = b6f.h(i).f();
            r = n6f.r(f);
            sd0Var.p(f);
            imageReceiver.S(f, sd0Var, null);
            c = fj3.c(f);
            if (f != null) {
                j2 = fj3.f(f.emoji_status);
            }
        }
        try {
            r = nz3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            tub O02 = gj7.w1(i).O0(Long.valueOf(j3));
            vub P0 = gj7.w1(i).P0(j3);
            if (P0 != null && P0.participants_count > 0) {
                boolean V = pe2.V(O02);
                hua huaVar2 = this.h;
                int i4 = P0.participants_count;
                if (V) {
                    huaVar2.l(ki6.H(',', "Subscribers", i4), false);
                } else {
                    huaVar2.l(ki6.H(',', "Members", i4), false);
                }
            } else if (O02 != null && O02.participants_count > 0) {
                boolean V2 = pe2.V(O02);
                hua huaVar3 = this.h;
                int i5 = O02.participants_count;
                if (V2) {
                    huaVar3.l(ki6.H(',', "Subscribers", i5), false);
                } else {
                    huaVar3.l(ki6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = pe2.t0(O02);
                boolean V3 = pe2.V(O02);
                hua huaVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752247;
                    } else {
                        i3 = 2131752258;
                    }
                    huaVar4.l(ki6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748277;
                    } else {
                        i2 = 2131748280;
                    }
                    huaVar4.l(ki6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(ki6.M0(2131747391, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        xi7 xi7Var;
        wie wieVar = this.a;
        if (i >= 14) {
            l01 l01Var = gj7.w1(b6f.w0).K3;
            if (l01Var != null) {
                xi7Var = l01Var.g(i);
            } else {
                xi7Var = null;
            }
            if (xi7Var != null) {
                int f = xi7Var.f();
                u0 = aje.u0(aje.j8[sd0.e(f)], wieVar);
                u02 = aje.u0(aje.k8[sd0.e(f)], wieVar);
            } else {
                long j = i;
                u0 = aje.u0(aje.j8[sd0.d(j)], wieVar);
                u02 = aje.u0(aje.k8[sd0.d(j)], wieVar);
            }
        } else {
            long j2 = i;
            u0 = aje.u0(aje.j8[sd0.d(j2)], wieVar);
            u02 = aje.u0(aje.k8[sd0.d(j2)], wieVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.v8));
        hashSet.add(Integer.valueOf(aje.h6));
        hashSet.add(Integer.valueOf(aje.ii));
        hashSet.add(Integer.valueOf(aje.b8));
    }

    public void b(int i, boolean z) {
        xi7 g;
        l01 l01Var = gj7.w1(this.b).L3;
        if (l01Var == null) {
            g = null;
        } else {
            g = l01Var.g(i);
        }
        c(g, z);
    }

    public final void c(xi7 xi7Var, boolean z) {
        boolean o;
        this.H = xi7Var;
        wie wieVar = this.a;
        if (wieVar != null) {
            o = wieVar.a();
        } else {
            o = aje.I.o();
        }
        pt1 pt1Var = this.f;
        hua huaVar = this.h;
        an anVar = this.r;
        an anVar2 = this.s;
        an anVar3 = this.w;
        if (xi7Var != null) {
            int i = xi7Var.a;
            if (i != 0) {
                anVar3.k(Integer.valueOf(i));
            } else {
                anVar3.k(Integer.valueOf(uc8.H0(xi7Var.c(o))));
            }
            anVar2.k(Integer.valueOf(ro2.f(0.25f, xi7Var.m(aje.I.o()), -1)));
            anVar.k(Integer.valueOf(ro2.f(0.25f, xi7Var.m(aje.I.o()), -1)));
            int f = ro2.f(0.5f, xi7Var.m(o), xi7Var.n(o));
            int i2 = aje.m8;
            if (!aje.d1(aje.u0(i2, wieVar))) {
                huaVar.setTextColor(f);
            } else {
                huaVar.setTextColor(aje.z(o, aje.u0(i2, wieVar), f, aje.u0(aje.b8, wieVar), f));
            }
            pt1Var.setTextColor(-1);
        } else {
            int i3 = aje.m8;
            if (nm.B(aje.u0(i3, wieVar)) > 0.8f) {
                anVar3.k(Integer.valueOf(aje.u0(aje.h6, wieVar)));
            } else if (nm.B(aje.u0(i3, wieVar)) < 0.2f) {
                anVar3.k(Integer.valueOf(aje.q1(0.5f, aje.u0(aje.u8, wieVar))));
            } else {
                anVar3.k(Integer.valueOf(uc8.H0(aje.u0(i3, wieVar))));
            }
            int i4 = aje.ii;
            anVar2.k(Integer.valueOf(aje.u0(i4, wieVar)));
            anVar.k(Integer.valueOf(aje.u0(i4, wieVar)));
            huaVar.setTextColor(aje.u0(aje.v8, wieVar));
            pt1Var.setTextColor(aje.u0(aje.u8, wieVar));
        }
        this.I = (byte) 0;
        this.x.c(xi7Var, z);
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
        wie wieVar = this.a;
        if (wieVar != null) {
            o = wieVar.a();
        } else {
            o = aje.I.o();
        }
        xi7 xi7Var = this.H;
        if (xi7Var != null) {
            int i3 = xi7Var.a;
            if (i3 != 0) {
                anVar.k(Integer.valueOf(i3));
            } else {
                anVar.k(Integer.valueOf(uc8.H0(xi7Var.c(o))));
            }
        } else {
            int i4 = aje.m8;
            if (nm.B(aje.u0(i4, wieVar)) > 0.8f) {
                anVar.k(Integer.valueOf(aje.u0(aje.h6, wieVar)));
            } else if (nm.B(aje.u0(i4, wieVar)) < 0.2f) {
                anVar.k(Integer.valueOf(aje.q1(0.5f, aje.v0(null, aje.u8, false))));
            } else {
                anVar.k(Integer.valueOf(uc8.H0(aje.v0(null, i4, false))));
            }
        }
        xi7 xi7Var2 = this.H;
        an anVar2 = this.s;
        if (xi7Var2 != null) {
            int e = xi7Var2.e(1, wieVar);
            boolean o2 = this.H.o(o);
            xi7 xi7Var3 = this.H;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            anVar2.k(Integer.valueOf(ro2.f(0.5f, e, xi7Var3.e(i, wieVar))));
        } else {
            anVar2.k(Integer.valueOf(aje.u0(aje.ii, wieVar)));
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
        xya.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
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
        wie wieVar = this.a;
        if (wieVar != null) {
            o = wieVar.a();
        } else {
            o = aje.I.o();
        }
        xi7 xi7Var = this.H;
        if (xi7Var != null) {
            int h = xi7Var.h(o);
            boolean o2 = this.H.o(o);
            xi7 xi7Var2 = this.H;
            if (o2) {
                if (o) {
                    iArr = xi7Var2.h;
                } else {
                    iArr = xi7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = xi7Var2.j(o);
            }
            anVar.k(Integer.valueOf(ro2.f(0.5f, h, j2)));
        } else {
            anVar.k(Integer.valueOf(aje.u0(aje.ii, wieVar)));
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
        pt1 pt1Var;
        hua huaVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        an anVar3 = this.w;
        if (anVar3 != null && (anVar = this.s) != null && (anVar2 = this.r) != null && (pt1Var = this.f) != null && (huaVar = this.h) != null) {
            wie wieVar = this.a;
            try {
                if (wieVar != null) {
                    o = wieVar.a();
                } else {
                    o = aje.I.o();
                }
                xi7 xi7Var = this.H;
                if (xi7Var != null) {
                    int i = xi7Var.a;
                    if (i != 0) {
                        anVar3.k(Integer.valueOf(i));
                    } else {
                        anVar3.k(Integer.valueOf(uc8.H0(xi7Var.c(o))));
                    }
                    anVar2.k(Integer.valueOf(ro2.f(0.25f, this.H.m(aje.I.o()), -1)));
                    byte b = this.I;
                    if (b == 1) {
                        int e2 = this.H.e(1, wieVar);
                        boolean o2 = this.H.o(o);
                        xi7 xi7Var2 = this.H;
                        if (o2) {
                            e = xi7Var2.e(4, wieVar);
                        } else {
                            e = xi7Var2.e(2, wieVar);
                        }
                        anVar.k(Integer.valueOf(ro2.f(0.5f, e2, e)));
                    } else {
                        xi7 xi7Var3 = this.H;
                        if (b == 2) {
                            int h = xi7Var3.h(o);
                            boolean o3 = this.H.o(o);
                            xi7 xi7Var4 = this.H;
                            if (o3) {
                                if (o) {
                                    iArr = xi7Var4.h;
                                } else {
                                    iArr = xi7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = xi7Var4.j(o);
                            }
                            anVar.k(Integer.valueOf(ro2.f(0.5f, h, j)));
                        } else {
                            anVar.k(Integer.valueOf(ro2.f(0.25f, xi7Var3.m(aje.I.o()), -1)));
                        }
                    }
                    int f = ro2.f(0.5f, this.H.m(o), this.H.n(o));
                    int i2 = aje.m8;
                    if (!aje.d1(aje.u0(i2, wieVar))) {
                        huaVar.setTextColor(f);
                    } else {
                        huaVar.setTextColor(aje.z(o, aje.u0(i2, wieVar), f, aje.u0(aje.b8, wieVar), f));
                    }
                    pt1Var.setTextColor(-1);
                } else {
                    int i3 = aje.m8;
                    if (nm.B(aje.u0(i3, wieVar)) > 0.8f) {
                        anVar3.k(Integer.valueOf(aje.u0(aje.h6, wieVar)));
                    } else if (nm.B(aje.u0(i3, wieVar)) < 0.2f) {
                        anVar3.k(Integer.valueOf(aje.q1(0.5f, aje.u0(aje.u8, wieVar))));
                    } else {
                        anVar3.k(Integer.valueOf(uc8.H0(aje.u0(i3, wieVar))));
                    }
                    int i4 = aje.ii;
                    anVar.k(Integer.valueOf(aje.u0(i4, wieVar)));
                    anVar2.k(Integer.valueOf(aje.u0(i4, wieVar)));
                    huaVar.setTextColor(aje.u0(aje.v8, wieVar));
                    pt1Var.setTextColor(aje.u0(aje.u8, wieVar));
                }
                invalidate();
            } catch (Exception e3) {
                tg4.g(e3, true);
            }
        }
    }
}
