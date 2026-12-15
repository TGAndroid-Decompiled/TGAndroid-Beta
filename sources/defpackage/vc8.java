package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class vc8 extends FrameLayout implements vxb {
    public aj7 E;
    public byte F;
    public final RectF G;
    public final yxb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final ad0 e;
    public final ut1 f;
    public final vva h;
    public boolean n;
    public final om r;
    public final om s;
    public final om w;
    public final pgb x;
    public final gn y;

    public vc8(int i, long j, yxb yxbVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        ad0 ad0Var = new ad0((yxb) null);
        this.e = ad0Var;
        this.w = new om(bm.M(20.0f), 13, this, false);
        this.x = new pgb(this);
        this.y = new gn(320L, this, f73.h);
        this.G = new RectF();
        this.b = i;
        this.a = yxbVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        ut1 ut1Var = new ut1((byte) 2, context, this);
        this.f = ut1Var;
        this.r = new om(bm.M(17.0f), ut1Var);
        this.s = new om(bm.M(24.0f), ut1Var);
        ut1Var.setLeftDrawableOutside(true);
        ut1Var.setRightDrawableOutside(true);
        ut1Var.setTextColor(-1);
        ut1Var.setTextSize(20);
        ut1Var.setTypeface(bm.o());
        ut1Var.setWidthWrapContent(true);
        addView(ut1Var, h3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        vva vvaVar = new vva(context);
        this.h = vvaVar;
        vvaVar.setTextSize(14);
        vvaVar.setTextColor(-2130706433);
        vvaVar.setGravity(1);
        addView(vvaVar, h3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(bm.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                r = "";
            } else {
                r = M0.title;
            }
            ad0Var.p(M0);
            imageReceiver.U(M0, ad0Var, null);
            c = si3.c(M0);
            if (M0 != null) {
                j2 = si3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = dlc.h(i).f();
            r = rlc.r(f);
            ad0Var.q(f);
            imageReceiver.U(f, ad0Var, null);
            c = si3.c(f);
            if (f != null) {
                j2 = si3.f(f.emoji_status);
            }
        }
        try {
            r = qy3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = lj7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = lj7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = bf2.V(M02);
                vva vvaVar2 = this.h;
                int i4 = N0.participants_count;
                if (V) {
                    vvaVar2.l(hi6.H(',', "Subscribers", i4), false);
                } else {
                    vvaVar2.l(hi6.H(',', "Members", i4), false);
                }
            } else if (M02 != null && M02.participants_count > 0) {
                boolean V2 = bf2.V(M02);
                vva vvaVar3 = this.h;
                int i5 = M02.participants_count;
                if (V2) {
                    vvaVar3.l(hi6.H(',', "Subscribers", i5), false);
                } else {
                    vvaVar3.l(hi6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = bf2.t0(M02);
                boolean V3 = bf2.V(M02);
                vva vvaVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752282;
                    } else {
                        i3 = 2131752293;
                    }
                    vvaVar4.l(hi6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748356;
                    } else {
                        i2 = 2131748359;
                    }
                    vvaVar4.l(hi6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(hi6.M0(2131747468, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        aj7 aj7Var;
        yxb yxbVar = this.a;
        if (i >= 14) {
            bj7 bj7Var = lj7.s1(dlc.t0).H3;
            if (bj7Var != null) {
                aj7Var = bj7Var.d(i);
            } else {
                aj7Var = null;
            }
            if (aj7Var != null) {
                int f = aj7Var.f();
                u0 = cyb.u0(cyb.j8[ad0.e(f)], yxbVar);
                u02 = cyb.u0(cyb.k8[ad0.e(f)], yxbVar);
            } else {
                long j = i;
                u0 = cyb.u0(cyb.j8[ad0.d(j)], yxbVar);
                u02 = cyb.u0(cyb.k8[ad0.d(j)], yxbVar);
            }
        } else {
            long j2 = i;
            u0 = cyb.u0(cyb.j8[ad0.d(j2)], yxbVar);
            u02 = cyb.u0(cyb.k8[ad0.d(j2)], yxbVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.v8));
        hashSet.add(Integer.valueOf(cyb.h6));
        hashSet.add(Integer.valueOf(cyb.ii));
        hashSet.add(Integer.valueOf(cyb.b8));
    }

    public void b(int i, boolean z) {
        aj7 d;
        bj7 bj7Var = lj7.s1(this.b).I3;
        if (bj7Var == null) {
            d = null;
        } else {
            d = bj7Var.d(i);
        }
        c(d, z);
    }

    public final void c(aj7 aj7Var, boolean z) {
        boolean o;
        this.E = aj7Var;
        yxb yxbVar = this.a;
        if (yxbVar != null) {
            o = yxbVar.a();
        } else {
            o = cyb.I.o();
        }
        ut1 ut1Var = this.f;
        vva vvaVar = this.h;
        om omVar = this.r;
        om omVar2 = this.s;
        om omVar3 = this.w;
        if (aj7Var != null) {
            int i = aj7Var.a;
            if (i != 0) {
                omVar3.k(Integer.valueOf(i));
            } else {
                omVar3.k(Integer.valueOf(xc8.A0(aj7Var.c(o))));
            }
            omVar2.k(Integer.valueOf(hp2.f(0.25f, aj7Var.m(cyb.I.o()), -1)));
            omVar.k(Integer.valueOf(hp2.f(0.25f, aj7Var.m(cyb.I.o()), -1)));
            int f = hp2.f(0.5f, aj7Var.m(o), aj7Var.n(o));
            int i2 = cyb.m8;
            if (!cyb.c1(cyb.u0(i2, yxbVar))) {
                vvaVar.setTextColor(f);
            } else {
                vvaVar.setTextColor(cyb.z(o, cyb.u0(i2, yxbVar), f, cyb.u0(cyb.b8, yxbVar), f));
            }
            ut1Var.setTextColor(-1);
        } else {
            int i3 = cyb.m8;
            if (bm.B(cyb.u0(i3, yxbVar)) > 0.8f) {
                omVar3.k(Integer.valueOf(cyb.u0(cyb.h6, yxbVar)));
            } else if (bm.B(cyb.u0(i3, yxbVar)) < 0.2f) {
                omVar3.k(Integer.valueOf(cyb.p1(0.5f, cyb.u0(cyb.u8, yxbVar))));
            } else {
                omVar3.k(Integer.valueOf(xc8.A0(cyb.u0(i3, yxbVar))));
            }
            int i4 = cyb.ii;
            omVar2.k(Integer.valueOf(cyb.u0(i4, yxbVar)));
            omVar.k(Integer.valueOf(cyb.u0(i4, yxbVar)));
            vvaVar.setTextColor(cyb.u0(cyb.v8, yxbVar));
            ut1Var.setTextColor(cyb.u0(cyb.u8, yxbVar));
        }
        this.F = (byte) 0;
        this.x.c(aj7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        boolean o;
        int i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar = this.w;
        if (i2 == 0) {
            omVar.g(null, z2);
        } else {
            omVar.j(j, z2);
        }
        yxb yxbVar = this.a;
        if (yxbVar != null) {
            o = yxbVar.a();
        } else {
            o = cyb.I.o();
        }
        aj7 aj7Var = this.E;
        if (aj7Var != null) {
            int i3 = aj7Var.a;
            if (i3 != 0) {
                omVar.k(Integer.valueOf(i3));
            } else {
                omVar.k(Integer.valueOf(xc8.A0(aj7Var.c(o))));
            }
        } else {
            int i4 = cyb.m8;
            if (bm.B(cyb.u0(i4, yxbVar)) > 0.8f) {
                omVar.k(Integer.valueOf(cyb.u0(cyb.h6, yxbVar)));
            } else if (bm.B(cyb.u0(i4, yxbVar)) < 0.2f) {
                omVar.k(Integer.valueOf(cyb.p1(0.5f, cyb.v0(null, cyb.u8, false))));
            } else {
                omVar.k(Integer.valueOf(xc8.A0(cyb.v0(null, i4, false))));
            }
        }
        aj7 aj7Var2 = this.E;
        om omVar2 = this.s;
        if (aj7Var2 != null) {
            int e = aj7Var2.e(1, yxbVar);
            boolean o2 = this.E.o(o);
            aj7 aj7Var3 = this.E;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            omVar2.k(Integer.valueOf(hp2.f(0.5f, e, aj7Var3.e(i, yxbVar))));
        } else {
            omVar2.k(Integer.valueOf(cyb.u0(cyb.ii, yxbVar)));
        }
        this.F = (byte) 1;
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
        RectF rectF = this.G;
        rectF.set((getWidth() - bm.M(86.0f)) / 2.0f, getHeight() - bm.M(168.0f), (bm.M(86.0f) + width) / 2.0f, getHeight() - bm.M(82.0f));
        o0b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int M = bm.M(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width2 = (rectF.width() / 2.0f) + bm.M(4.0f);
        if (this.n) {
            f2 = 22.0f;
        } else {
            f2 = 58.0f;
        }
        float M2 = bm.M(f2);
        canvas.drawRoundRect(rectF.centerX() - width2, rectF.centerY() - width2, rectF.centerX() + width2, rectF.centerY() + width2, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        boolean o;
        int j2;
        int[] iArr;
        om omVar = this.s;
        omVar.j(j, z2);
        omVar.m(z, z2);
        yxb yxbVar = this.a;
        if (yxbVar != null) {
            o = yxbVar.a();
        } else {
            o = cyb.I.o();
        }
        aj7 aj7Var = this.E;
        if (aj7Var != null) {
            int h = aj7Var.h(o);
            boolean o2 = this.E.o(o);
            aj7 aj7Var2 = this.E;
            if (o2) {
                if (o) {
                    iArr = aj7Var2.h;
                } else {
                    iArr = aj7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = aj7Var2.j(o);
            }
            omVar.k(Integer.valueOf(hp2.f(0.5f, h, j2)));
        } else {
            omVar.k(Integer.valueOf(cyb.u0(cyb.ii, yxbVar)));
        }
        this.F = (byte) 2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w.a();
        this.d.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w.b();
        this.d.K();
    }

    public void setForum(boolean z) {
        if (this.n != z) {
            invalidate();
        }
        this.n = z;
    }

    @Override
    public final void updateColors() {
        om omVar;
        om omVar2;
        ut1 ut1Var;
        vva vvaVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        om omVar3 = this.w;
        if (omVar3 != null && (omVar = this.s) != null && (omVar2 = this.r) != null && (ut1Var = this.f) != null && (vvaVar = this.h) != null) {
            yxb yxbVar = this.a;
            try {
                if (yxbVar != null) {
                    o = yxbVar.a();
                } else {
                    o = cyb.I.o();
                }
                aj7 aj7Var = this.E;
                if (aj7Var != null) {
                    int i = aj7Var.a;
                    if (i != 0) {
                        omVar3.k(Integer.valueOf(i));
                    } else {
                        omVar3.k(Integer.valueOf(xc8.A0(aj7Var.c(o))));
                    }
                    omVar2.k(Integer.valueOf(hp2.f(0.25f, this.E.m(cyb.I.o()), -1)));
                    byte b = this.F;
                    if (b == 1) {
                        int e2 = this.E.e(1, yxbVar);
                        boolean o2 = this.E.o(o);
                        aj7 aj7Var2 = this.E;
                        if (o2) {
                            e = aj7Var2.e(4, yxbVar);
                        } else {
                            e = aj7Var2.e(2, yxbVar);
                        }
                        omVar.k(Integer.valueOf(hp2.f(0.5f, e2, e)));
                    } else {
                        aj7 aj7Var3 = this.E;
                        if (b == 2) {
                            int h = aj7Var3.h(o);
                            boolean o3 = this.E.o(o);
                            aj7 aj7Var4 = this.E;
                            if (o3) {
                                if (o) {
                                    iArr = aj7Var4.h;
                                } else {
                                    iArr = aj7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = aj7Var4.j(o);
                            }
                            omVar.k(Integer.valueOf(hp2.f(0.5f, h, j)));
                        } else {
                            omVar.k(Integer.valueOf(hp2.f(0.25f, aj7Var3.m(cyb.I.o()), -1)));
                        }
                    }
                    int f = hp2.f(0.5f, this.E.m(o), this.E.n(o));
                    int i2 = cyb.m8;
                    if (!cyb.c1(cyb.u0(i2, yxbVar))) {
                        vvaVar.setTextColor(f);
                    } else {
                        vvaVar.setTextColor(cyb.z(o, cyb.u0(i2, yxbVar), f, cyb.u0(cyb.b8, yxbVar), f));
                    }
                    ut1Var.setTextColor(-1);
                } else {
                    int i3 = cyb.m8;
                    if (bm.B(cyb.u0(i3, yxbVar)) > 0.8f) {
                        omVar3.k(Integer.valueOf(cyb.u0(cyb.h6, yxbVar)));
                    } else if (bm.B(cyb.u0(i3, yxbVar)) < 0.2f) {
                        omVar3.k(Integer.valueOf(cyb.p1(0.5f, cyb.u0(cyb.u8, yxbVar))));
                    } else {
                        omVar3.k(Integer.valueOf(xc8.A0(cyb.u0(i3, yxbVar))));
                    }
                    int i4 = cyb.ii;
                    omVar.k(Integer.valueOf(cyb.u0(i4, yxbVar)));
                    omVar2.k(Integer.valueOf(cyb.u0(i4, yxbVar)));
                    vvaVar.setTextColor(cyb.u0(cyb.v8, yxbVar));
                    ut1Var.setTextColor(cyb.u0(cyb.u8, yxbVar));
                }
                invalidate();
            } catch (Exception e3) {
                bg4.g(e3, true);
            }
        }
    }
}
