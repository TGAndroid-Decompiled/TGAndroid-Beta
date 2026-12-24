package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class me8 extends FrameLayout implements h0c {
    public fk7 E;
    public byte F;
    public final RectF G;
    public final k0c a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final ad0 e;
    public final nt1 f;
    public final xxa h;
    public boolean n;
    public final om r;
    public final om s;
    public final om w;
    public final mib x;
    public final gn y;

    public me8(int i, long j, k0c k0cVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        ad0 ad0Var = new ad0((k0c) null);
        this.e = ad0Var;
        this.w = new om(bm.M(20.0f), 13, this, false);
        this.x = new mib(this);
        this.y = new gn(320L, this, a73.h);
        this.G = new RectF();
        this.b = i;
        this.a = k0cVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        nt1 nt1Var = new nt1((byte) 2, context, this);
        this.f = nt1Var;
        this.r = new om(bm.M(17.0f), nt1Var);
        this.s = new om(bm.M(24.0f), nt1Var);
        nt1Var.setLeftDrawableOutside(true);
        nt1Var.setRightDrawableOutside(true);
        nt1Var.setTextColor(-1);
        nt1Var.setTextSize(20);
        nt1Var.setTypeface(bm.o());
        nt1Var.setWidthWrapContent(true);
        addView(nt1Var, o6f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        xxa xxaVar = new xxa(context);
        this.h = xxaVar;
        xxaVar.setTextSize(14);
        xxaVar.setTextColor(-2130706433);
        xxaVar.setGravity(1);
        addView(xxaVar, o6f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.o0(bm.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                r = "";
            } else {
                r = M0.title;
            }
            ad0Var.p(M0);
            imageReceiver.S(M0, ad0Var, null);
            c = qi3.c(M0);
            if (M0 != null) {
                j2 = qi3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = znc.h(i).f();
            r = moc.r(f);
            ad0Var.q(f);
            imageReceiver.S(f, ad0Var, null);
            c = qi3.c(f);
            if (f != null) {
                j2 = qi3.f(f.emoji_status);
            }
        }
        try {
            r = sy3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = pk7.u1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = pk7.u1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = bf2.V(M02);
                xxa xxaVar2 = this.h;
                int i4 = N0.participants_count;
                if (V) {
                    xxaVar2.l(wi6.H(',', "Subscribers", i4), false);
                } else {
                    xxaVar2.l(wi6.H(',', "Members", i4), false);
                }
            } else if (M02 != null && M02.participants_count > 0) {
                boolean V2 = bf2.V(M02);
                xxa xxaVar3 = this.h;
                int i5 = M02.participants_count;
                if (V2) {
                    xxaVar3.l(wi6.H(',', "Subscribers", i5), false);
                } else {
                    xxaVar3.l(wi6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = bf2.t0(M02);
                boolean V3 = bf2.V(M02);
                xxa xxaVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752279;
                    } else {
                        i3 = 2131752290;
                    }
                    xxaVar4.l(wi6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748307;
                    } else {
                        i2 = 2131748310;
                    }
                    xxaVar4.l(wi6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(wi6.M0(2131747419, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        fk7 fk7Var;
        k0c k0cVar = this.a;
        if (i >= 14) {
            gk7 gk7Var = pk7.u1(znc.t0).H3;
            if (gk7Var != null) {
                fk7Var = gk7Var.d(i);
            } else {
                fk7Var = null;
            }
            if (fk7Var != null) {
                int f = fk7Var.f();
                u0 = p0c.u0(p0c.j8[ad0.e(f)], k0cVar);
                u02 = p0c.u0(p0c.k8[ad0.e(f)], k0cVar);
            } else {
                long j = i;
                u0 = p0c.u0(p0c.j8[ad0.d(j)], k0cVar);
                u02 = p0c.u0(p0c.k8[ad0.d(j)], k0cVar);
            }
        } else {
            long j2 = i;
            u0 = p0c.u0(p0c.j8[ad0.d(j2)], k0cVar);
            u02 = p0c.u0(p0c.k8[ad0.d(j2)], k0cVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.v8));
        hashSet.add(Integer.valueOf(p0c.h6));
        hashSet.add(Integer.valueOf(p0c.ii));
        hashSet.add(Integer.valueOf(p0c.b8));
    }

    public void b(int i, boolean z) {
        fk7 d;
        gk7 gk7Var = pk7.u1(this.b).I3;
        if (gk7Var == null) {
            d = null;
        } else {
            d = gk7Var.d(i);
        }
        c(d, z);
    }

    public final void c(fk7 fk7Var, boolean z) {
        boolean o;
        this.E = fk7Var;
        k0c k0cVar = this.a;
        if (k0cVar != null) {
            o = k0cVar.a();
        } else {
            o = p0c.I.o();
        }
        nt1 nt1Var = this.f;
        xxa xxaVar = this.h;
        om omVar = this.r;
        om omVar2 = this.s;
        om omVar3 = this.w;
        if (fk7Var != null) {
            int i = fk7Var.a;
            if (i != 0) {
                omVar3.k(Integer.valueOf(i));
            } else {
                omVar3.k(Integer.valueOf(oe8.A0(fk7Var.c(o))));
            }
            omVar2.k(Integer.valueOf(fp2.f(0.25f, fk7Var.m(p0c.I.o()), -1)));
            omVar.k(Integer.valueOf(fp2.f(0.25f, fk7Var.m(p0c.I.o()), -1)));
            int f = fp2.f(0.5f, fk7Var.m(o), fk7Var.n(o));
            int i2 = p0c.m8;
            if (!p0c.c1(p0c.u0(i2, k0cVar))) {
                xxaVar.setTextColor(f);
            } else {
                xxaVar.setTextColor(p0c.z(o, p0c.u0(i2, k0cVar), f, p0c.u0(p0c.b8, k0cVar), f));
            }
            nt1Var.setTextColor(-1);
        } else {
            int i3 = p0c.m8;
            if (bm.B(p0c.u0(i3, k0cVar)) > 0.8f) {
                omVar3.k(Integer.valueOf(p0c.u0(p0c.h6, k0cVar)));
            } else if (bm.B(p0c.u0(i3, k0cVar)) < 0.2f) {
                omVar3.k(Integer.valueOf(p0c.p1(0.5f, p0c.u0(p0c.u8, k0cVar))));
            } else {
                omVar3.k(Integer.valueOf(oe8.A0(p0c.u0(i3, k0cVar))));
            }
            int i4 = p0c.ii;
            omVar2.k(Integer.valueOf(p0c.u0(i4, k0cVar)));
            omVar.k(Integer.valueOf(p0c.u0(i4, k0cVar)));
            xxaVar.setTextColor(p0c.u0(p0c.v8, k0cVar));
            nt1Var.setTextColor(p0c.u0(p0c.u8, k0cVar));
        }
        this.F = (byte) 0;
        this.x.c(fk7Var, z);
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
        k0c k0cVar = this.a;
        if (k0cVar != null) {
            o = k0cVar.a();
        } else {
            o = p0c.I.o();
        }
        fk7 fk7Var = this.E;
        if (fk7Var != null) {
            int i3 = fk7Var.a;
            if (i3 != 0) {
                omVar.k(Integer.valueOf(i3));
            } else {
                omVar.k(Integer.valueOf(oe8.A0(fk7Var.c(o))));
            }
        } else {
            int i4 = p0c.m8;
            if (bm.B(p0c.u0(i4, k0cVar)) > 0.8f) {
                omVar.k(Integer.valueOf(p0c.u0(p0c.h6, k0cVar)));
            } else if (bm.B(p0c.u0(i4, k0cVar)) < 0.2f) {
                omVar.k(Integer.valueOf(p0c.p1(0.5f, p0c.v0(null, p0c.u8, false))));
            } else {
                omVar.k(Integer.valueOf(oe8.A0(p0c.v0(null, i4, false))));
            }
        }
        fk7 fk7Var2 = this.E;
        om omVar2 = this.s;
        if (fk7Var2 != null) {
            int e = fk7Var2.e(1, k0cVar);
            boolean o2 = this.E.o(o);
            fk7 fk7Var3 = this.E;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            omVar2.k(Integer.valueOf(fp2.f(0.5f, e, fk7Var3.e(i, k0cVar))));
        } else {
            omVar2.k(Integer.valueOf(p0c.u0(p0c.ii, k0cVar)));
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
        l2b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int M = bm.M(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.o0(M);
        imageReceiver.i0(rectF);
        imageReceiver.g(canvas);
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
        k0c k0cVar = this.a;
        if (k0cVar != null) {
            o = k0cVar.a();
        } else {
            o = p0c.I.o();
        }
        fk7 fk7Var = this.E;
        if (fk7Var != null) {
            int h = fk7Var.h(o);
            boolean o2 = this.E.o(o);
            fk7 fk7Var2 = this.E;
            if (o2) {
                if (o) {
                    iArr = fk7Var2.h;
                } else {
                    iArr = fk7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = fk7Var2.j(o);
            }
            omVar.k(Integer.valueOf(fp2.f(0.5f, h, j2)));
        } else {
            omVar.k(Integer.valueOf(p0c.u0(p0c.ii, k0cVar)));
        }
        this.F = (byte) 2;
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
        om omVar;
        om omVar2;
        nt1 nt1Var;
        xxa xxaVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        om omVar3 = this.w;
        if (omVar3 != null && (omVar = this.s) != null && (omVar2 = this.r) != null && (nt1Var = this.f) != null && (xxaVar = this.h) != null) {
            k0c k0cVar = this.a;
            try {
                if (k0cVar != null) {
                    o = k0cVar.a();
                } else {
                    o = p0c.I.o();
                }
                fk7 fk7Var = this.E;
                if (fk7Var != null) {
                    int i = fk7Var.a;
                    if (i != 0) {
                        omVar3.k(Integer.valueOf(i));
                    } else {
                        omVar3.k(Integer.valueOf(oe8.A0(fk7Var.c(o))));
                    }
                    omVar2.k(Integer.valueOf(fp2.f(0.25f, this.E.m(p0c.I.o()), -1)));
                    byte b = this.F;
                    if (b == 1) {
                        int e2 = this.E.e(1, k0cVar);
                        boolean o2 = this.E.o(o);
                        fk7 fk7Var2 = this.E;
                        if (o2) {
                            e = fk7Var2.e(4, k0cVar);
                        } else {
                            e = fk7Var2.e(2, k0cVar);
                        }
                        omVar.k(Integer.valueOf(fp2.f(0.5f, e2, e)));
                    } else {
                        fk7 fk7Var3 = this.E;
                        if (b == 2) {
                            int h = fk7Var3.h(o);
                            boolean o3 = this.E.o(o);
                            fk7 fk7Var4 = this.E;
                            if (o3) {
                                if (o) {
                                    iArr = fk7Var4.h;
                                } else {
                                    iArr = fk7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = fk7Var4.j(o);
                            }
                            omVar.k(Integer.valueOf(fp2.f(0.5f, h, j)));
                        } else {
                            omVar.k(Integer.valueOf(fp2.f(0.25f, fk7Var3.m(p0c.I.o()), -1)));
                        }
                    }
                    int f = fp2.f(0.5f, this.E.m(o), this.E.n(o));
                    int i2 = p0c.m8;
                    if (!p0c.c1(p0c.u0(i2, k0cVar))) {
                        xxaVar.setTextColor(f);
                    } else {
                        xxaVar.setTextColor(p0c.z(o, p0c.u0(i2, k0cVar), f, p0c.u0(p0c.b8, k0cVar), f));
                    }
                    nt1Var.setTextColor(-1);
                } else {
                    int i3 = p0c.m8;
                    if (bm.B(p0c.u0(i3, k0cVar)) > 0.8f) {
                        omVar3.k(Integer.valueOf(p0c.u0(p0c.h6, k0cVar)));
                    } else if (bm.B(p0c.u0(i3, k0cVar)) < 0.2f) {
                        omVar3.k(Integer.valueOf(p0c.p1(0.5f, p0c.u0(p0c.u8, k0cVar))));
                    } else {
                        omVar3.k(Integer.valueOf(oe8.A0(p0c.u0(i3, k0cVar))));
                    }
                    int i4 = p0c.ii;
                    omVar.k(Integer.valueOf(p0c.u0(i4, k0cVar)));
                    omVar2.k(Integer.valueOf(p0c.u0(i4, k0cVar)));
                    xxaVar.setTextColor(p0c.u0(p0c.v8, k0cVar));
                    nt1Var.setTextColor(p0c.u0(p0c.u8, k0cVar));
                }
                invalidate();
            } catch (Exception e3) {
                zf4.g(e3, true);
            }
        }
    }
}
