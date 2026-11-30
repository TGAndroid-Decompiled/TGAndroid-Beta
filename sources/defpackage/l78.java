package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class l78 extends FrameLayout implements qrb {
    public ue7 E;
    public byte F;
    public final RectF G;
    public final trb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final rb0 e;
    public final ps1 f;
    public final xpa h;
    public boolean n;
    public final ul r;
    public final ul s;
    public final ul w;
    public final nab x;
    public final mm y;

    public l78(int i, long j, trb trbVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        rb0 rb0Var = new rb0((trb) null);
        this.e = rb0Var;
        this.w = new ul(hl.M(20.0f), 13, this, false);
        this.x = new nab(this);
        this.y = new mm(320L, this, v43.h);
        this.G = new RectF();
        this.b = i;
        this.a = trbVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        ps1 ps1Var = new ps1((byte) 2, context, this);
        this.f = ps1Var;
        this.r = new ul(hl.M(17.0f), ps1Var);
        this.s = new ul(hl.M(24.0f), ps1Var);
        ps1Var.setLeftDrawableOutside(true);
        ps1Var.setRightDrawableOutside(true);
        ps1Var.setTextColor(-1);
        ps1Var.setTextSize(20);
        ps1Var.setTypeface(hl.o());
        ps1Var.setWidthWrapContent(true);
        addView(ps1Var, rwe.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        xpa xpaVar = new xpa(context);
        this.h = xpaVar;
        xpaVar.setTextSize(14);
        xpaVar.setTextColor(-2130706433);
        xpaVar.setGravity(1);
        addView(xpaVar, rwe.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(hl.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                r = "";
            } else {
                r = M0.title;
            }
            rb0Var.p(M0);
            imageReceiver.U(M0, rb0Var, null);
            c = ig3.c(M0);
            if (M0 != null) {
                j2 = ig3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = wec.h(i).f();
            r = jfc.r(f);
            rb0Var.q(f);
            imageReceiver.U(f, rb0Var, null);
            c = ig3.c(f);
            if (f != null) {
                j2 = ig3.f(f.emoji_status);
            }
        }
        try {
            r = bw3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = ef7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = ef7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = gd2.V(M02);
                xpa xpaVar2 = this.h;
                int i4 = N0.participants_count;
                if (V) {
                    xpaVar2.l(xd6.H(',', "Subscribers", i4), false);
                } else {
                    xpaVar2.l(xd6.H(',', "Members", i4), false);
                }
            } else if (M02 != null && M02.participants_count > 0) {
                boolean V2 = gd2.V(M02);
                xpa xpaVar3 = this.h;
                int i5 = M02.participants_count;
                if (V2) {
                    xpaVar3.l(xd6.H(',', "Subscribers", i5), false);
                } else {
                    xpaVar3.l(xd6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = gd2.t0(M02);
                boolean V3 = gd2.V(M02);
                xpa xpaVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752280;
                    } else {
                        i3 = 2131752291;
                    }
                    xpaVar4.l(xd6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748384;
                    } else {
                        i2 = 2131748387;
                    }
                    xpaVar4.l(xd6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(xd6.M0(2131747545, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int v0;
        int v02;
        ue7 ue7Var;
        trb trbVar = this.a;
        if (i >= 14) {
            ve7 ve7Var = ef7.s1(wec.t0).F3;
            if (ve7Var != null) {
                ue7Var = ve7Var.d(i);
            } else {
                ue7Var = null;
            }
            if (ue7Var != null) {
                int f = ue7Var.f();
                v0 = xrb.v0(xrb.p8[rb0.e(f)], trbVar);
                v02 = xrb.v0(xrb.q8[rb0.e(f)], trbVar);
            } else {
                long j = i;
                v0 = xrb.v0(xrb.p8[rb0.d(j)], trbVar);
                v02 = xrb.v0(xrb.q8[rb0.d(j)], trbVar);
            }
        } else {
            long j2 = i;
            v0 = xrb.v0(xrb.p8[rb0.d(j2)], trbVar);
            v02 = xrb.v0(xrb.q8[rb0.d(j2)], trbVar);
        }
        this.e.h(v0, v02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.B8));
        hashSet.add(Integer.valueOf(xrb.n6));
        hashSet.add(Integer.valueOf(xrb.qi));
        hashSet.add(Integer.valueOf(xrb.h8));
    }

    public void b(int i, boolean z) {
        ue7 d;
        ve7 ve7Var = ef7.s1(this.b).G3;
        if (ve7Var == null) {
            d = null;
        } else {
            d = ve7Var.d(i);
        }
        c(d, z);
    }

    public final void c(ue7 ue7Var, boolean z) {
        boolean o;
        this.E = ue7Var;
        trb trbVar = this.a;
        if (trbVar != null) {
            o = trbVar.a();
        } else {
            o = xrb.I.o();
        }
        ps1 ps1Var = this.f;
        xpa xpaVar = this.h;
        ul ulVar = this.r;
        ul ulVar2 = this.s;
        ul ulVar3 = this.w;
        if (ue7Var != null) {
            int i = ue7Var.a;
            if (i != 0) {
                ulVar3.k(Integer.valueOf(i));
            } else {
                ulVar3.k(Integer.valueOf(n78.y0(ue7Var.c(o))));
            }
            ulVar2.k(Integer.valueOf(fn2.f(0.25f, ue7Var.m(xrb.I.o()), -1)));
            ulVar.k(Integer.valueOf(fn2.f(0.25f, ue7Var.m(xrb.I.o()), -1)));
            int f = fn2.f(0.5f, ue7Var.m(o), ue7Var.n(o));
            int i2 = xrb.s8;
            if (!xrb.c1(xrb.v0(i2, trbVar))) {
                xpaVar.setTextColor(f);
            } else {
                xpaVar.setTextColor(xrb.C(o, xrb.v0(i2, trbVar), f, xrb.v0(xrb.h8, trbVar), f));
            }
            ps1Var.setTextColor(-1);
        } else {
            int i3 = xrb.s8;
            if (hl.B(xrb.v0(i3, trbVar)) > 0.8f) {
                ulVar3.k(Integer.valueOf(xrb.v0(xrb.n6, trbVar)));
            } else if (hl.B(xrb.v0(i3, trbVar)) < 0.2f) {
                ulVar3.k(Integer.valueOf(xrb.p1(0.5f, xrb.v0(xrb.A8, trbVar))));
            } else {
                ulVar3.k(Integer.valueOf(n78.y0(xrb.v0(i3, trbVar))));
            }
            int i4 = xrb.qi;
            ulVar2.k(Integer.valueOf(xrb.v0(i4, trbVar)));
            ulVar.k(Integer.valueOf(xrb.v0(i4, trbVar)));
            xpaVar.setTextColor(xrb.v0(xrb.B8, trbVar));
            ps1Var.setTextColor(xrb.v0(xrb.A8, trbVar));
        }
        this.F = (byte) 0;
        this.x.c(ue7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        boolean o;
        int i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ul ulVar = this.w;
        if (i2 == 0) {
            ulVar.g(null, z2);
        } else {
            ulVar.j(j, z2);
        }
        trb trbVar = this.a;
        if (trbVar != null) {
            o = trbVar.a();
        } else {
            o = xrb.I.o();
        }
        ue7 ue7Var = this.E;
        if (ue7Var != null) {
            int i3 = ue7Var.a;
            if (i3 != 0) {
                ulVar.k(Integer.valueOf(i3));
            } else {
                ulVar.k(Integer.valueOf(n78.y0(ue7Var.c(o))));
            }
        } else {
            int i4 = xrb.s8;
            if (hl.B(xrb.v0(i4, trbVar)) > 0.8f) {
                ulVar.k(Integer.valueOf(xrb.v0(xrb.n6, trbVar)));
            } else if (hl.B(xrb.v0(i4, trbVar)) < 0.2f) {
                ulVar.k(Integer.valueOf(xrb.p1(0.5f, xrb.w0(null, xrb.A8, false))));
            } else {
                ulVar.k(Integer.valueOf(n78.y0(xrb.w0(null, i4, false))));
            }
        }
        ue7 ue7Var2 = this.E;
        ul ulVar2 = this.s;
        if (ue7Var2 != null) {
            int e = ue7Var2.e(1, trbVar);
            boolean o2 = this.E.o(o);
            ue7 ue7Var3 = this.E;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            ulVar2.k(Integer.valueOf(fn2.f(0.5f, e, ue7Var3.e(i, trbVar))));
        } else {
            ulVar2.k(Integer.valueOf(xrb.v0(xrb.qi, trbVar)));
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
        rectF.set((getWidth() - hl.M(86.0f)) / 2.0f, getHeight() - hl.M(168.0f), (hl.M(86.0f) + width) / 2.0f, getHeight() - hl.M(82.0f));
        rua.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int M = hl.M(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width2 = (rectF.width() / 2.0f) + hl.M(4.0f);
        if (this.n) {
            f2 = 22.0f;
        } else {
            f2 = 58.0f;
        }
        float M2 = hl.M(f2);
        canvas.drawRoundRect(rectF.centerX() - width2, rectF.centerY() - width2, rectF.centerX() + width2, rectF.centerY() + width2, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        boolean o;
        int j2;
        int[] iArr;
        ul ulVar = this.s;
        ulVar.j(j, z2);
        ulVar.m(z, z2);
        trb trbVar = this.a;
        if (trbVar != null) {
            o = trbVar.a();
        } else {
            o = xrb.I.o();
        }
        ue7 ue7Var = this.E;
        if (ue7Var != null) {
            int h = ue7Var.h(o);
            boolean o2 = this.E.o(o);
            ue7 ue7Var2 = this.E;
            if (o2) {
                if (o) {
                    iArr = ue7Var2.h;
                } else {
                    iArr = ue7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = ue7Var2.j(o);
            }
            ulVar.k(Integer.valueOf(fn2.f(0.5f, h, j2)));
        } else {
            ulVar.k(Integer.valueOf(xrb.v0(xrb.qi, trbVar)));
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
        ul ulVar;
        ul ulVar2;
        ps1 ps1Var;
        xpa xpaVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        ul ulVar3 = this.w;
        if (ulVar3 != null && (ulVar = this.s) != null && (ulVar2 = this.r) != null && (ps1Var = this.f) != null && (xpaVar = this.h) != null) {
            trb trbVar = this.a;
            try {
                if (trbVar != null) {
                    o = trbVar.a();
                } else {
                    o = xrb.I.o();
                }
                ue7 ue7Var = this.E;
                if (ue7Var != null) {
                    int i = ue7Var.a;
                    if (i != 0) {
                        ulVar3.k(Integer.valueOf(i));
                    } else {
                        ulVar3.k(Integer.valueOf(n78.y0(ue7Var.c(o))));
                    }
                    ulVar2.k(Integer.valueOf(fn2.f(0.25f, this.E.m(xrb.I.o()), -1)));
                    byte b = this.F;
                    if (b == 1) {
                        int e2 = this.E.e(1, trbVar);
                        boolean o2 = this.E.o(o);
                        ue7 ue7Var2 = this.E;
                        if (o2) {
                            e = ue7Var2.e(4, trbVar);
                        } else {
                            e = ue7Var2.e(2, trbVar);
                        }
                        ulVar.k(Integer.valueOf(fn2.f(0.5f, e2, e)));
                    } else {
                        ue7 ue7Var3 = this.E;
                        if (b == 2) {
                            int h = ue7Var3.h(o);
                            boolean o3 = this.E.o(o);
                            ue7 ue7Var4 = this.E;
                            if (o3) {
                                if (o) {
                                    iArr = ue7Var4.h;
                                } else {
                                    iArr = ue7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = ue7Var4.j(o);
                            }
                            ulVar.k(Integer.valueOf(fn2.f(0.5f, h, j)));
                        } else {
                            ulVar.k(Integer.valueOf(fn2.f(0.25f, ue7Var3.m(xrb.I.o()), -1)));
                        }
                    }
                    int f = fn2.f(0.5f, this.E.m(o), this.E.n(o));
                    int i2 = xrb.s8;
                    if (!xrb.c1(xrb.v0(i2, trbVar))) {
                        xpaVar.setTextColor(f);
                    } else {
                        xpaVar.setTextColor(xrb.C(o, xrb.v0(i2, trbVar), f, xrb.v0(xrb.h8, trbVar), f));
                    }
                    ps1Var.setTextColor(-1);
                } else {
                    int i3 = xrb.s8;
                    if (hl.B(xrb.v0(i3, trbVar)) > 0.8f) {
                        ulVar3.k(Integer.valueOf(xrb.v0(xrb.n6, trbVar)));
                    } else if (hl.B(xrb.v0(i3, trbVar)) < 0.2f) {
                        ulVar3.k(Integer.valueOf(xrb.p1(0.5f, xrb.v0(xrb.A8, trbVar))));
                    } else {
                        ulVar3.k(Integer.valueOf(n78.y0(xrb.v0(i3, trbVar))));
                    }
                    int i4 = xrb.qi;
                    ulVar.k(Integer.valueOf(xrb.v0(i4, trbVar)));
                    ulVar2.k(Integer.valueOf(xrb.v0(i4, trbVar)));
                    xpaVar.setTextColor(xrb.v0(xrb.B8, trbVar));
                    ps1Var.setTextColor(xrb.v0(xrb.A8, trbVar));
                }
                invalidate();
            } catch (Exception e3) {
                ed4.g(e3, true);
            }
        }
    }
}
