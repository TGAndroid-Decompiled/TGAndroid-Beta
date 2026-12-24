package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class bl8 extends FrameLayout implements e8c {
    public fq7 H;
    public byte I;
    public final RectF J;
    public final h8c a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final le0 e;
    public final kv1 f;
    public final p5b h;
    public boolean n;
    public final pn r;
    public final pn s;
    public final pn w;
    public final iqb x;
    public final io y;

    public bl8(int i, long j, h8c h8cVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        le0 le0Var = new le0((h8c) null);
        this.e = le0Var;
        this.w = new pn(cn.M(20.0f), 13, this, false);
        this.x = new iqb(this);
        this.y = new io(320L, this, m93.h);
        this.J = new RectF();
        this.b = i;
        this.a = h8cVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        kv1 kv1Var = new kv1((byte) 2, context, this);
        this.f = kv1Var;
        this.r = new pn(cn.M(17.0f), kv1Var);
        this.s = new pn(cn.M(24.0f), kv1Var);
        kv1Var.setLeftDrawableOutside(true);
        kv1Var.setRightDrawableOutside(true);
        kv1Var.setTextColor(-1);
        kv1Var.setTextSize(20);
        kv1Var.setTypeface(cn.o());
        kv1Var.setWidthWrapContent(true);
        addView(kv1Var, mgf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        p5b p5bVar = new p5b(context);
        this.h = p5bVar;
        p5bVar.setTextSize(14);
        p5bVar.setTextColor(-2130706433);
        p5bVar.setGravity(1);
        addView(p5bVar, mgf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.p0(cn.M(96.0f));
        if (z) {
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
            if (N0 == null) {
                r = "";
            } else {
                r = N0.title;
            }
            le0Var.p(N0);
            imageReceiver.T(N0, le0Var, null);
            c = km3.c(N0);
            if (N0 != null) {
                j2 = km3.f(N0.emoji_status);
            }
        } else {
            TLRPC.User f = hwc.h(i).f();
            r = uwc.r(f);
            le0Var.q(f);
            imageReceiver.T(f, le0Var, null);
            c = km3.c(f);
            if (f != null) {
                j2 = km3.f(f.emoji_status);
            }
        }
        try {
            r = u24.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat N02 = pq7.v1(i).N0(Long.valueOf(j3));
            TLRPC.ChatFull O0 = pq7.v1(i).O0(j3);
            if (O0 != null && O0.participants_count > 0) {
                boolean V = hh2.V(N02);
                p5b p5bVar2 = this.h;
                int i4 = O0.participants_count;
                if (V) {
                    p5bVar2.l(xo6.H(',', "Subscribers", i4), false);
                } else {
                    p5bVar2.l(xo6.H(',', "Members", i4), false);
                }
            } else if (N02 != null && N02.participants_count > 0) {
                boolean V2 = hh2.V(N02);
                p5b p5bVar3 = this.h;
                int i5 = N02.participants_count;
                if (V2) {
                    p5bVar3.l(xo6.H(',', "Subscribers", i5), false);
                } else {
                    p5bVar3.l(xo6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = hh2.t0(N02);
                boolean V3 = hh2.V(N02);
                p5b p5bVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752247;
                    } else {
                        i3 = 2131752258;
                    }
                    p5bVar4.l(xo6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748274;
                    } else {
                        i2 = 2131748277;
                    }
                    p5bVar4.l(xo6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(xo6.M0(2131747388, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        fq7 fq7Var;
        h8c h8cVar = this.a;
        if (i >= 14) {
            gq7 gq7Var = pq7.v1(hwc.w0).K3;
            if (gq7Var != null) {
                fq7Var = gq7Var.d(i);
            } else {
                fq7Var = null;
            }
            if (fq7Var != null) {
                int f = fq7Var.f();
                u0 = l8c.u0(l8c.j8[le0.e(f)], h8cVar);
                u02 = l8c.u0(l8c.k8[le0.e(f)], h8cVar);
            } else {
                long j = i;
                u0 = l8c.u0(l8c.j8[le0.d(j)], h8cVar);
                u02 = l8c.u0(l8c.k8[le0.d(j)], h8cVar);
            }
        } else {
            long j2 = i;
            u0 = l8c.u0(l8c.j8[le0.d(j2)], h8cVar);
            u02 = l8c.u0(l8c.k8[le0.d(j2)], h8cVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.v8));
        hashSet.add(Integer.valueOf(l8c.h6));
        hashSet.add(Integer.valueOf(l8c.ii));
        hashSet.add(Integer.valueOf(l8c.b8));
    }

    public void b(int i, boolean z) {
        fq7 d;
        gq7 gq7Var = pq7.v1(this.b).L3;
        if (gq7Var == null) {
            d = null;
        } else {
            d = gq7Var.d(i);
        }
        c(d, z);
    }

    public final void c(fq7 fq7Var, boolean z) {
        boolean o;
        this.H = fq7Var;
        h8c h8cVar = this.a;
        if (h8cVar != null) {
            o = h8cVar.a();
        } else {
            o = l8c.I.o();
        }
        kv1 kv1Var = this.f;
        p5b p5bVar = this.h;
        pn pnVar = this.r;
        pn pnVar2 = this.s;
        pn pnVar3 = this.w;
        if (fq7Var != null) {
            int i = fq7Var.a;
            if (i != 0) {
                pnVar3.k(Integer.valueOf(i));
            } else {
                pnVar3.k(Integer.valueOf(dl8.H0(fq7Var.c(o))));
            }
            pnVar2.k(Integer.valueOf(or2.f(0.25f, fq7Var.m(l8c.I.o()), -1)));
            pnVar.k(Integer.valueOf(or2.f(0.25f, fq7Var.m(l8c.I.o()), -1)));
            int f = or2.f(0.5f, fq7Var.m(o), fq7Var.n(o));
            int i2 = l8c.m8;
            if (!l8c.d1(l8c.u0(i2, h8cVar))) {
                p5bVar.setTextColor(f);
            } else {
                p5bVar.setTextColor(l8c.z(o, l8c.u0(i2, h8cVar), f, l8c.u0(l8c.b8, h8cVar), f));
            }
            kv1Var.setTextColor(-1);
        } else {
            int i3 = l8c.m8;
            if (cn.B(l8c.u0(i3, h8cVar)) > 0.8f) {
                pnVar3.k(Integer.valueOf(l8c.u0(l8c.h6, h8cVar)));
            } else if (cn.B(l8c.u0(i3, h8cVar)) < 0.2f) {
                pnVar3.k(Integer.valueOf(l8c.q1(0.5f, l8c.u0(l8c.u8, h8cVar))));
            } else {
                pnVar3.k(Integer.valueOf(dl8.H0(l8c.u0(i3, h8cVar))));
            }
            int i4 = l8c.ii;
            pnVar2.k(Integer.valueOf(l8c.u0(i4, h8cVar)));
            pnVar.k(Integer.valueOf(l8c.u0(i4, h8cVar)));
            p5bVar.setTextColor(l8c.u0(l8c.v8, h8cVar));
            kv1Var.setTextColor(l8c.u0(l8c.u8, h8cVar));
        }
        this.I = (byte) 0;
        this.x.c(fq7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        boolean o;
        int i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        pn pnVar = this.w;
        if (i2 == 0) {
            pnVar.g(null, z2);
        } else {
            pnVar.j(j, z2);
        }
        h8c h8cVar = this.a;
        if (h8cVar != null) {
            o = h8cVar.a();
        } else {
            o = l8c.I.o();
        }
        fq7 fq7Var = this.H;
        if (fq7Var != null) {
            int i3 = fq7Var.a;
            if (i3 != 0) {
                pnVar.k(Integer.valueOf(i3));
            } else {
                pnVar.k(Integer.valueOf(dl8.H0(fq7Var.c(o))));
            }
        } else {
            int i4 = l8c.m8;
            if (cn.B(l8c.u0(i4, h8cVar)) > 0.8f) {
                pnVar.k(Integer.valueOf(l8c.u0(l8c.h6, h8cVar)));
            } else if (cn.B(l8c.u0(i4, h8cVar)) < 0.2f) {
                pnVar.k(Integer.valueOf(l8c.q1(0.5f, l8c.v0(null, l8c.u8, false))));
            } else {
                pnVar.k(Integer.valueOf(dl8.H0(l8c.v0(null, i4, false))));
            }
        }
        fq7 fq7Var2 = this.H;
        pn pnVar2 = this.s;
        if (fq7Var2 != null) {
            int e = fq7Var2.e(1, h8cVar);
            boolean o2 = this.H.o(o);
            fq7 fq7Var3 = this.H;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            pnVar2.k(Integer.valueOf(or2.f(0.5f, e, fq7Var3.e(i, h8cVar))));
        } else {
            pnVar2.k(Integer.valueOf(l8c.u0(l8c.ii, h8cVar)));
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
        rectF.set((getWidth() - cn.M(86.0f)) / 2.0f, getHeight() - cn.M(168.0f), (cn.M(86.0f) + width) / 2.0f, getHeight() - cn.M(82.0f));
        gab.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int M = cn.M(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.p0(M);
        imageReceiver.j0(rectF);
        imageReceiver.g(canvas);
        float width2 = (rectF.width() / 2.0f) + cn.M(4.0f);
        if (this.n) {
            f2 = 22.0f;
        } else {
            f2 = 58.0f;
        }
        float M2 = cn.M(f2);
        canvas.drawRoundRect(rectF.centerX() - width2, rectF.centerY() - width2, rectF.centerX() + width2, rectF.centerY() + width2, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        boolean o;
        int j2;
        int[] iArr;
        pn pnVar = this.s;
        pnVar.j(j, z2);
        pnVar.m(z, z2);
        h8c h8cVar = this.a;
        if (h8cVar != null) {
            o = h8cVar.a();
        } else {
            o = l8c.I.o();
        }
        fq7 fq7Var = this.H;
        if (fq7Var != null) {
            int h = fq7Var.h(o);
            boolean o2 = this.H.o(o);
            fq7 fq7Var2 = this.H;
            if (o2) {
                if (o) {
                    iArr = fq7Var2.h;
                } else {
                    iArr = fq7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = fq7Var2.j(o);
            }
            pnVar.k(Integer.valueOf(or2.f(0.5f, h, j2)));
        } else {
            pnVar.k(Integer.valueOf(l8c.u0(l8c.ii, h8cVar)));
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
        pn pnVar;
        pn pnVar2;
        kv1 kv1Var;
        p5b p5bVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        pn pnVar3 = this.w;
        if (pnVar3 != null && (pnVar = this.s) != null && (pnVar2 = this.r) != null && (kv1Var = this.f) != null && (p5bVar = this.h) != null) {
            h8c h8cVar = this.a;
            try {
                if (h8cVar != null) {
                    o = h8cVar.a();
                } else {
                    o = l8c.I.o();
                }
                fq7 fq7Var = this.H;
                if (fq7Var != null) {
                    int i = fq7Var.a;
                    if (i != 0) {
                        pnVar3.k(Integer.valueOf(i));
                    } else {
                        pnVar3.k(Integer.valueOf(dl8.H0(fq7Var.c(o))));
                    }
                    pnVar2.k(Integer.valueOf(or2.f(0.25f, this.H.m(l8c.I.o()), -1)));
                    byte b = this.I;
                    if (b == 1) {
                        int e2 = this.H.e(1, h8cVar);
                        boolean o2 = this.H.o(o);
                        fq7 fq7Var2 = this.H;
                        if (o2) {
                            e = fq7Var2.e(4, h8cVar);
                        } else {
                            e = fq7Var2.e(2, h8cVar);
                        }
                        pnVar.k(Integer.valueOf(or2.f(0.5f, e2, e)));
                    } else {
                        fq7 fq7Var3 = this.H;
                        if (b == 2) {
                            int h = fq7Var3.h(o);
                            boolean o3 = this.H.o(o);
                            fq7 fq7Var4 = this.H;
                            if (o3) {
                                if (o) {
                                    iArr = fq7Var4.h;
                                } else {
                                    iArr = fq7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = fq7Var4.j(o);
                            }
                            pnVar.k(Integer.valueOf(or2.f(0.5f, h, j)));
                        } else {
                            pnVar.k(Integer.valueOf(or2.f(0.25f, fq7Var3.m(l8c.I.o()), -1)));
                        }
                    }
                    int f = or2.f(0.5f, this.H.m(o), this.H.n(o));
                    int i2 = l8c.m8;
                    if (!l8c.d1(l8c.u0(i2, h8cVar))) {
                        p5bVar.setTextColor(f);
                    } else {
                        p5bVar.setTextColor(l8c.z(o, l8c.u0(i2, h8cVar), f, l8c.u0(l8c.b8, h8cVar), f));
                    }
                    kv1Var.setTextColor(-1);
                } else {
                    int i3 = l8c.m8;
                    if (cn.B(l8c.u0(i3, h8cVar)) > 0.8f) {
                        pnVar3.k(Integer.valueOf(l8c.u0(l8c.h6, h8cVar)));
                    } else if (cn.B(l8c.u0(i3, h8cVar)) < 0.2f) {
                        pnVar3.k(Integer.valueOf(l8c.q1(0.5f, l8c.u0(l8c.u8, h8cVar))));
                    } else {
                        pnVar3.k(Integer.valueOf(dl8.H0(l8c.u0(i3, h8cVar))));
                    }
                    int i4 = l8c.ii;
                    pnVar.k(Integer.valueOf(l8c.u0(i4, h8cVar)));
                    pnVar2.k(Integer.valueOf(l8c.u0(i4, h8cVar)));
                    p5bVar.setTextColor(l8c.u0(l8c.v8, h8cVar));
                    kv1Var.setTextColor(l8c.u0(l8c.u8, h8cVar));
                }
                invalidate();
            } catch (Exception e3) {
                tk4.g(e3, true);
            }
        }
    }
}
