package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class oj8 extends FrameLayout implements c6c {
    public uo7 H;
    public byte I;
    public final RectF J;
    public final f6c a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final ld0 e;
    public final mu1 f;
    public final t3b h;
    public boolean n;
    public final pm r;
    public final pm s;
    public final pm w;
    public final kob x;
    public final hn y;

    public oj8(int i, long j, f6c f6cVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        ld0 ld0Var = new ld0((f6c) null);
        this.e = ld0Var;
        this.w = new pm(cm.M(20.0f), 13, this, false);
        this.x = new kob(this);
        this.y = new hn(320L, this, i83.h);
        this.J = new RectF();
        this.b = i;
        this.a = f6cVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        mu1 mu1Var = new mu1((byte) 2, context, this);
        this.f = mu1Var;
        this.r = new pm(cm.M(17.0f), mu1Var);
        this.s = new pm(cm.M(24.0f), mu1Var);
        mu1Var.setLeftDrawableOutside(true);
        mu1Var.setRightDrawableOutside(true);
        mu1Var.setTextColor(-1);
        mu1Var.setTextSize(20);
        mu1Var.setTypeface(cm.o());
        mu1Var.setWidthWrapContent(true);
        addView(mu1Var, zdf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        t3b t3bVar = new t3b(context);
        this.h = t3bVar;
        t3bVar.setTextSize(14);
        t3bVar.setTextColor(-2130706433);
        t3bVar.setGravity(1);
        addView(t3bVar, zdf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.p0(cm.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                r = "";
            } else {
                r = M0.title;
            }
            ld0Var.p(M0);
            imageReceiver.T(M0, ld0Var, null);
            c = gl3.c(M0);
            if (M0 != null) {
                j2 = gl3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = ztc.h(i).f();
            r = muc.r(f);
            ld0Var.q(f);
            imageReceiver.T(f, ld0Var, null);
            c = gl3.c(f);
            if (f != null) {
                j2 = gl3.f(f.emoji_status);
            }
        }
        try {
            r = m14.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = ep7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = ep7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = dg2.V(M02);
                t3b t3bVar2 = this.h;
                int i4 = N0.participants_count;
                if (V) {
                    t3bVar2.l(on6.H(',', "Subscribers", i4), false);
                } else {
                    t3bVar2.l(on6.H(',', "Members", i4), false);
                }
            } else if (M02 != null && M02.participants_count > 0) {
                boolean V2 = dg2.V(M02);
                t3b t3bVar3 = this.h;
                int i5 = M02.participants_count;
                if (V2) {
                    t3bVar3.l(on6.H(',', "Subscribers", i5), false);
                } else {
                    t3bVar3.l(on6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = dg2.t0(M02);
                boolean V3 = dg2.V(M02);
                t3b t3bVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752282;
                    } else {
                        i3 = 2131752293;
                    }
                    t3bVar4.l(on6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748320;
                    } else {
                        i2 = 2131748323;
                    }
                    t3bVar4.l(on6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(on6.M0(2131747432, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        uo7 uo7Var;
        f6c f6cVar = this.a;
        if (i >= 14) {
            vo7 vo7Var = ep7.s1(ztc.w0).K3;
            if (vo7Var != null) {
                uo7Var = vo7Var.d(i);
            } else {
                uo7Var = null;
            }
            if (uo7Var != null) {
                int f = uo7Var.f();
                u0 = j6c.u0(j6c.j8[ld0.e(f)], f6cVar);
                u02 = j6c.u0(j6c.k8[ld0.e(f)], f6cVar);
            } else {
                long j = i;
                u0 = j6c.u0(j6c.j8[ld0.d(j)], f6cVar);
                u02 = j6c.u0(j6c.k8[ld0.d(j)], f6cVar);
            }
        } else {
            long j2 = i;
            u0 = j6c.u0(j6c.j8[ld0.d(j2)], f6cVar);
            u02 = j6c.u0(j6c.k8[ld0.d(j2)], f6cVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.v8));
        hashSet.add(Integer.valueOf(j6c.h6));
        hashSet.add(Integer.valueOf(j6c.ii));
        hashSet.add(Integer.valueOf(j6c.b8));
    }

    public void b(int i, boolean z) {
        uo7 d;
        vo7 vo7Var = ep7.s1(this.b).L3;
        if (vo7Var == null) {
            d = null;
        } else {
            d = vo7Var.d(i);
        }
        c(d, z);
    }

    public final void c(uo7 uo7Var, boolean z) {
        boolean o;
        this.H = uo7Var;
        f6c f6cVar = this.a;
        if (f6cVar != null) {
            o = f6cVar.a();
        } else {
            o = j6c.I.o();
        }
        mu1 mu1Var = this.f;
        t3b t3bVar = this.h;
        pm pmVar = this.r;
        pm pmVar2 = this.s;
        pm pmVar3 = this.w;
        if (uo7Var != null) {
            int i = uo7Var.a;
            if (i != 0) {
                pmVar3.k(Integer.valueOf(i));
            } else {
                pmVar3.k(Integer.valueOf(qj8.H0(uo7Var.c(o))));
            }
            pmVar2.k(Integer.valueOf(lq2.f(0.25f, uo7Var.m(j6c.I.o()), -1)));
            pmVar.k(Integer.valueOf(lq2.f(0.25f, uo7Var.m(j6c.I.o()), -1)));
            int f = lq2.f(0.5f, uo7Var.m(o), uo7Var.n(o));
            int i2 = j6c.m8;
            if (!j6c.c1(j6c.u0(i2, f6cVar))) {
                t3bVar.setTextColor(f);
            } else {
                t3bVar.setTextColor(j6c.z(o, j6c.u0(i2, f6cVar), f, j6c.u0(j6c.b8, f6cVar), f));
            }
            mu1Var.setTextColor(-1);
        } else {
            int i3 = j6c.m8;
            if (cm.B(j6c.u0(i3, f6cVar)) > 0.8f) {
                pmVar3.k(Integer.valueOf(j6c.u0(j6c.h6, f6cVar)));
            } else if (cm.B(j6c.u0(i3, f6cVar)) < 0.2f) {
                pmVar3.k(Integer.valueOf(j6c.p1(0.5f, j6c.u0(j6c.u8, f6cVar))));
            } else {
                pmVar3.k(Integer.valueOf(qj8.H0(j6c.u0(i3, f6cVar))));
            }
            int i4 = j6c.ii;
            pmVar2.k(Integer.valueOf(j6c.u0(i4, f6cVar)));
            pmVar.k(Integer.valueOf(j6c.u0(i4, f6cVar)));
            t3bVar.setTextColor(j6c.u0(j6c.v8, f6cVar));
            mu1Var.setTextColor(j6c.u0(j6c.u8, f6cVar));
        }
        this.I = (byte) 0;
        this.x.c(uo7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        boolean o;
        int i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        pm pmVar = this.w;
        if (i2 == 0) {
            pmVar.g(null, z2);
        } else {
            pmVar.j(j, z2);
        }
        f6c f6cVar = this.a;
        if (f6cVar != null) {
            o = f6cVar.a();
        } else {
            o = j6c.I.o();
        }
        uo7 uo7Var = this.H;
        if (uo7Var != null) {
            int i3 = uo7Var.a;
            if (i3 != 0) {
                pmVar.k(Integer.valueOf(i3));
            } else {
                pmVar.k(Integer.valueOf(qj8.H0(uo7Var.c(o))));
            }
        } else {
            int i4 = j6c.m8;
            if (cm.B(j6c.u0(i4, f6cVar)) > 0.8f) {
                pmVar.k(Integer.valueOf(j6c.u0(j6c.h6, f6cVar)));
            } else if (cm.B(j6c.u0(i4, f6cVar)) < 0.2f) {
                pmVar.k(Integer.valueOf(j6c.p1(0.5f, j6c.v0(null, j6c.u8, false))));
            } else {
                pmVar.k(Integer.valueOf(qj8.H0(j6c.v0(null, i4, false))));
            }
        }
        uo7 uo7Var2 = this.H;
        pm pmVar2 = this.s;
        if (uo7Var2 != null) {
            int e = uo7Var2.e(1, f6cVar);
            boolean o2 = this.H.o(o);
            uo7 uo7Var3 = this.H;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            pmVar2.k(Integer.valueOf(lq2.f(0.5f, e, uo7Var3.e(i, f6cVar))));
        } else {
            pmVar2.k(Integer.valueOf(j6c.u0(j6c.ii, f6cVar)));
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
        rectF.set((getWidth() - cm.M(86.0f)) / 2.0f, getHeight() - cm.M(168.0f), (cm.M(86.0f) + width) / 2.0f, getHeight() - cm.M(82.0f));
        k8b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int M = cm.M(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.p0(M);
        imageReceiver.j0(rectF);
        imageReceiver.g(canvas);
        float width2 = (rectF.width() / 2.0f) + cm.M(4.0f);
        if (this.n) {
            f2 = 22.0f;
        } else {
            f2 = 58.0f;
        }
        float M2 = cm.M(f2);
        canvas.drawRoundRect(rectF.centerX() - width2, rectF.centerY() - width2, rectF.centerX() + width2, rectF.centerY() + width2, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        boolean o;
        int j2;
        int[] iArr;
        pm pmVar = this.s;
        pmVar.j(j, z2);
        pmVar.m(z, z2);
        f6c f6cVar = this.a;
        if (f6cVar != null) {
            o = f6cVar.a();
        } else {
            o = j6c.I.o();
        }
        uo7 uo7Var = this.H;
        if (uo7Var != null) {
            int h = uo7Var.h(o);
            boolean o2 = this.H.o(o);
            uo7 uo7Var2 = this.H;
            if (o2) {
                if (o) {
                    iArr = uo7Var2.h;
                } else {
                    iArr = uo7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = uo7Var2.j(o);
            }
            pmVar.k(Integer.valueOf(lq2.f(0.5f, h, j2)));
        } else {
            pmVar.k(Integer.valueOf(j6c.u0(j6c.ii, f6cVar)));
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
        pm pmVar;
        pm pmVar2;
        mu1 mu1Var;
        t3b t3bVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        pm pmVar3 = this.w;
        if (pmVar3 != null && (pmVar = this.s) != null && (pmVar2 = this.r) != null && (mu1Var = this.f) != null && (t3bVar = this.h) != null) {
            f6c f6cVar = this.a;
            try {
                if (f6cVar != null) {
                    o = f6cVar.a();
                } else {
                    o = j6c.I.o();
                }
                uo7 uo7Var = this.H;
                if (uo7Var != null) {
                    int i = uo7Var.a;
                    if (i != 0) {
                        pmVar3.k(Integer.valueOf(i));
                    } else {
                        pmVar3.k(Integer.valueOf(qj8.H0(uo7Var.c(o))));
                    }
                    pmVar2.k(Integer.valueOf(lq2.f(0.25f, this.H.m(j6c.I.o()), -1)));
                    byte b = this.I;
                    if (b == 1) {
                        int e2 = this.H.e(1, f6cVar);
                        boolean o2 = this.H.o(o);
                        uo7 uo7Var2 = this.H;
                        if (o2) {
                            e = uo7Var2.e(4, f6cVar);
                        } else {
                            e = uo7Var2.e(2, f6cVar);
                        }
                        pmVar.k(Integer.valueOf(lq2.f(0.5f, e2, e)));
                    } else {
                        uo7 uo7Var3 = this.H;
                        if (b == 2) {
                            int h = uo7Var3.h(o);
                            boolean o3 = this.H.o(o);
                            uo7 uo7Var4 = this.H;
                            if (o3) {
                                if (o) {
                                    iArr = uo7Var4.h;
                                } else {
                                    iArr = uo7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = uo7Var4.j(o);
                            }
                            pmVar.k(Integer.valueOf(lq2.f(0.5f, h, j)));
                        } else {
                            pmVar.k(Integer.valueOf(lq2.f(0.25f, uo7Var3.m(j6c.I.o()), -1)));
                        }
                    }
                    int f = lq2.f(0.5f, this.H.m(o), this.H.n(o));
                    int i2 = j6c.m8;
                    if (!j6c.c1(j6c.u0(i2, f6cVar))) {
                        t3bVar.setTextColor(f);
                    } else {
                        t3bVar.setTextColor(j6c.z(o, j6c.u0(i2, f6cVar), f, j6c.u0(j6c.b8, f6cVar), f));
                    }
                    mu1Var.setTextColor(-1);
                } else {
                    int i3 = j6c.m8;
                    if (cm.B(j6c.u0(i3, f6cVar)) > 0.8f) {
                        pmVar3.k(Integer.valueOf(j6c.u0(j6c.h6, f6cVar)));
                    } else if (cm.B(j6c.u0(i3, f6cVar)) < 0.2f) {
                        pmVar3.k(Integer.valueOf(j6c.p1(0.5f, j6c.u0(j6c.u8, f6cVar))));
                    } else {
                        pmVar3.k(Integer.valueOf(qj8.H0(j6c.u0(i3, f6cVar))));
                    }
                    int i4 = j6c.ii;
                    pmVar.k(Integer.valueOf(j6c.u0(i4, f6cVar)));
                    pmVar2.k(Integer.valueOf(j6c.u0(i4, f6cVar)));
                    t3bVar.setTextColor(j6c.u0(j6c.v8, f6cVar));
                    mu1Var.setTextColor(j6c.u0(j6c.u8, f6cVar));
                }
                invalidate();
            } catch (Exception e3) {
                pj4.g(e3, true);
            }
        }
    }
}
