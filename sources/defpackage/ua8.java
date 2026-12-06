package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class ua8 extends FrameLayout implements kvb {
    public gh7 E;
    public byte F;
    public final RectF G;
    public final nvb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final uc0 e;
    public final tt1 f;
    public final tta h;
    public boolean n;
    public final hm r;
    public final hm s;
    public final hm w;
    public final keb x;
    public final zm y;

    public ua8(int i, long j, nvb nvbVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        uc0 uc0Var = new uc0((nvb) null);
        this.e = uc0Var;
        this.w = new hm(ul.M(20.0f), 13, this, false);
        this.x = new keb(this);
        this.y = new zm(320L, this, n63.h);
        this.G = new RectF();
        this.b = i;
        this.a = nvbVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        tt1 tt1Var = new tt1((byte) 2, context, this);
        this.f = tt1Var;
        this.r = new hm(ul.M(17.0f), tt1Var);
        this.s = new hm(ul.M(24.0f), tt1Var);
        tt1Var.setLeftDrawableOutside(true);
        tt1Var.setRightDrawableOutside(true);
        tt1Var.setTextColor(-1);
        tt1Var.setTextSize(20);
        tt1Var.setTypeface(ul.o());
        tt1Var.setWidthWrapContent(true);
        addView(tt1Var, n0f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        tta ttaVar = new tta(context);
        this.h = ttaVar;
        ttaVar.setTextSize(14);
        ttaVar.setTextColor(-2130706433);
        ttaVar.setGravity(1);
        addView(ttaVar, n0f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(ul.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                r = "";
            } else {
                r = M0.title;
            }
            uc0Var.p(M0);
            imageReceiver.U(M0, uc0Var, null);
            c = ai3.c(M0);
            if (M0 != null) {
                j2 = ai3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = uic.h(i).f();
            r = ijc.r(f);
            uc0Var.q(f);
            imageReceiver.U(f, uc0Var, null);
            c = ai3.c(f);
            if (f != null) {
                j2 = ai3.f(f.emoji_status);
            }
        }
        try {
            r = yx3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = qh7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = qh7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = se2.V(M02);
                tta ttaVar2 = this.h;
                int i4 = N0.participants_count;
                if (V) {
                    ttaVar2.l(fg6.H(',', "Subscribers", i4), false);
                } else {
                    ttaVar2.l(fg6.H(',', "Members", i4), false);
                }
            } else if (M02 != null && M02.participants_count > 0) {
                boolean V2 = se2.V(M02);
                tta ttaVar3 = this.h;
                int i5 = M02.participants_count;
                if (V2) {
                    ttaVar3.l(fg6.H(',', "Subscribers", i5), false);
                } else {
                    ttaVar3.l(fg6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = se2.t0(M02);
                boolean V3 = se2.V(M02);
                tta ttaVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752281;
                    } else {
                        i3 = 2131752292;
                    }
                    ttaVar4.l(fg6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748382;
                    } else {
                        i2 = 2131748385;
                    }
                    ttaVar4.l(fg6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(fg6.M0(2131747501, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int w0;
        int w02;
        gh7 gh7Var;
        nvb nvbVar = this.a;
        if (i >= 14) {
            hh7 hh7Var = qh7.s1(uic.t0).H3;
            if (hh7Var != null) {
                gh7Var = hh7Var.d(i);
            } else {
                gh7Var = null;
            }
            if (gh7Var != null) {
                int f = gh7Var.f();
                w0 = svb.w0(svb.p8[uc0.e(f)], nvbVar);
                w02 = svb.w0(svb.q8[uc0.e(f)], nvbVar);
            } else {
                long j = i;
                w0 = svb.w0(svb.p8[uc0.d(j)], nvbVar);
                w02 = svb.w0(svb.q8[uc0.d(j)], nvbVar);
            }
        } else {
            long j2 = i;
            w0 = svb.w0(svb.p8[uc0.d(j2)], nvbVar);
            w02 = svb.w0(svb.q8[uc0.d(j2)], nvbVar);
        }
        this.e.h(w0, w02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.B8));
        hashSet.add(Integer.valueOf(svb.n6));
        hashSet.add(Integer.valueOf(svb.oi));
        hashSet.add(Integer.valueOf(svb.h8));
    }

    public void b(int i, boolean z) {
        gh7 d;
        hh7 hh7Var = qh7.s1(this.b).I3;
        if (hh7Var == null) {
            d = null;
        } else {
            d = hh7Var.d(i);
        }
        c(d, z);
    }

    public final void c(gh7 gh7Var, boolean z) {
        boolean o;
        this.E = gh7Var;
        nvb nvbVar = this.a;
        if (nvbVar != null) {
            o = nvbVar.b();
        } else {
            o = svb.I.o();
        }
        tt1 tt1Var = this.f;
        tta ttaVar = this.h;
        hm hmVar = this.r;
        hm hmVar2 = this.s;
        hm hmVar3 = this.w;
        if (gh7Var != null) {
            int i = gh7Var.a;
            if (i != 0) {
                hmVar3.k(Integer.valueOf(i));
            } else {
                hmVar3.k(Integer.valueOf(wa8.z0(gh7Var.c(o))));
            }
            hmVar2.k(Integer.valueOf(qo2.f(0.25f, gh7Var.m(svb.I.o()), -1)));
            hmVar.k(Integer.valueOf(qo2.f(0.25f, gh7Var.m(svb.I.o()), -1)));
            int f = qo2.f(0.5f, gh7Var.m(o), gh7Var.n(o));
            int i2 = svb.s8;
            if (!svb.e1(svb.w0(i2, nvbVar))) {
                ttaVar.setTextColor(f);
            } else {
                ttaVar.setTextColor(svb.C(o, svb.w0(i2, nvbVar), f, svb.w0(svb.h8, nvbVar), f));
            }
            tt1Var.setTextColor(-1);
        } else {
            int i3 = svb.s8;
            if (ul.B(svb.w0(i3, nvbVar)) > 0.8f) {
                hmVar3.k(Integer.valueOf(svb.w0(svb.n6, nvbVar)));
            } else if (ul.B(svb.w0(i3, nvbVar)) < 0.2f) {
                hmVar3.k(Integer.valueOf(svb.r1(0.5f, svb.w0(svb.A8, nvbVar))));
            } else {
                hmVar3.k(Integer.valueOf(wa8.z0(svb.w0(i3, nvbVar))));
            }
            int i4 = svb.oi;
            hmVar2.k(Integer.valueOf(svb.w0(i4, nvbVar)));
            hmVar.k(Integer.valueOf(svb.w0(i4, nvbVar)));
            ttaVar.setTextColor(svb.w0(svb.B8, nvbVar));
            tt1Var.setTextColor(svb.w0(svb.A8, nvbVar));
        }
        this.F = (byte) 0;
        this.x.c(gh7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        boolean o;
        int i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        hm hmVar = this.w;
        if (i2 == 0) {
            hmVar.g(null, z2);
        } else {
            hmVar.j(j, z2);
        }
        nvb nvbVar = this.a;
        if (nvbVar != null) {
            o = nvbVar.b();
        } else {
            o = svb.I.o();
        }
        gh7 gh7Var = this.E;
        if (gh7Var != null) {
            int i3 = gh7Var.a;
            if (i3 != 0) {
                hmVar.k(Integer.valueOf(i3));
            } else {
                hmVar.k(Integer.valueOf(wa8.z0(gh7Var.c(o))));
            }
        } else {
            int i4 = svb.s8;
            if (ul.B(svb.w0(i4, nvbVar)) > 0.8f) {
                hmVar.k(Integer.valueOf(svb.w0(svb.n6, nvbVar)));
            } else if (ul.B(svb.w0(i4, nvbVar)) < 0.2f) {
                hmVar.k(Integer.valueOf(svb.r1(0.5f, svb.x0(null, svb.A8, false))));
            } else {
                hmVar.k(Integer.valueOf(wa8.z0(svb.x0(null, i4, false))));
            }
        }
        gh7 gh7Var2 = this.E;
        hm hmVar2 = this.s;
        if (gh7Var2 != null) {
            int e = gh7Var2.e(1, nvbVar);
            boolean o2 = this.E.o(o);
            gh7 gh7Var3 = this.E;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            hmVar2.k(Integer.valueOf(qo2.f(0.5f, e, gh7Var3.e(i, nvbVar))));
        } else {
            hmVar2.k(Integer.valueOf(svb.w0(svb.oi, nvbVar)));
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
        rectF.set((getWidth() - ul.M(86.0f)) / 2.0f, getHeight() - ul.M(168.0f), (ul.M(86.0f) + width) / 2.0f, getHeight() - ul.M(82.0f));
        lya.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int M = ul.M(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width2 = (rectF.width() / 2.0f) + ul.M(4.0f);
        if (this.n) {
            f2 = 22.0f;
        } else {
            f2 = 58.0f;
        }
        float M2 = ul.M(f2);
        canvas.drawRoundRect(rectF.centerX() - width2, rectF.centerY() - width2, rectF.centerX() + width2, rectF.centerY() + width2, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        boolean o;
        int j2;
        int[] iArr;
        hm hmVar = this.s;
        hmVar.j(j, z2);
        hmVar.m(z, z2);
        nvb nvbVar = this.a;
        if (nvbVar != null) {
            o = nvbVar.b();
        } else {
            o = svb.I.o();
        }
        gh7 gh7Var = this.E;
        if (gh7Var != null) {
            int h = gh7Var.h(o);
            boolean o2 = this.E.o(o);
            gh7 gh7Var2 = this.E;
            if (o2) {
                if (o) {
                    iArr = gh7Var2.h;
                } else {
                    iArr = gh7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = gh7Var2.j(o);
            }
            hmVar.k(Integer.valueOf(qo2.f(0.5f, h, j2)));
        } else {
            hmVar.k(Integer.valueOf(svb.w0(svb.oi, nvbVar)));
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
        hm hmVar;
        hm hmVar2;
        tt1 tt1Var;
        tta ttaVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        hm hmVar3 = this.w;
        if (hmVar3 != null && (hmVar = this.s) != null && (hmVar2 = this.r) != null && (tt1Var = this.f) != null && (ttaVar = this.h) != null) {
            nvb nvbVar = this.a;
            try {
                if (nvbVar != null) {
                    o = nvbVar.b();
                } else {
                    o = svb.I.o();
                }
                gh7 gh7Var = this.E;
                if (gh7Var != null) {
                    int i = gh7Var.a;
                    if (i != 0) {
                        hmVar3.k(Integer.valueOf(i));
                    } else {
                        hmVar3.k(Integer.valueOf(wa8.z0(gh7Var.c(o))));
                    }
                    hmVar2.k(Integer.valueOf(qo2.f(0.25f, this.E.m(svb.I.o()), -1)));
                    byte b = this.F;
                    if (b == 1) {
                        int e2 = this.E.e(1, nvbVar);
                        boolean o2 = this.E.o(o);
                        gh7 gh7Var2 = this.E;
                        if (o2) {
                            e = gh7Var2.e(4, nvbVar);
                        } else {
                            e = gh7Var2.e(2, nvbVar);
                        }
                        hmVar.k(Integer.valueOf(qo2.f(0.5f, e2, e)));
                    } else {
                        gh7 gh7Var3 = this.E;
                        if (b == 2) {
                            int h = gh7Var3.h(o);
                            boolean o3 = this.E.o(o);
                            gh7 gh7Var4 = this.E;
                            if (o3) {
                                if (o) {
                                    iArr = gh7Var4.h;
                                } else {
                                    iArr = gh7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = gh7Var4.j(o);
                            }
                            hmVar.k(Integer.valueOf(qo2.f(0.5f, h, j)));
                        } else {
                            hmVar.k(Integer.valueOf(qo2.f(0.25f, gh7Var3.m(svb.I.o()), -1)));
                        }
                    }
                    int f = qo2.f(0.5f, this.E.m(o), this.E.n(o));
                    int i2 = svb.s8;
                    if (!svb.e1(svb.w0(i2, nvbVar))) {
                        ttaVar.setTextColor(f);
                    } else {
                        ttaVar.setTextColor(svb.C(o, svb.w0(i2, nvbVar), f, svb.w0(svb.h8, nvbVar), f));
                    }
                    tt1Var.setTextColor(-1);
                } else {
                    int i3 = svb.s8;
                    if (ul.B(svb.w0(i3, nvbVar)) > 0.8f) {
                        hmVar3.k(Integer.valueOf(svb.w0(svb.n6, nvbVar)));
                    } else if (ul.B(svb.w0(i3, nvbVar)) < 0.2f) {
                        hmVar3.k(Integer.valueOf(svb.r1(0.5f, svb.w0(svb.A8, nvbVar))));
                    } else {
                        hmVar3.k(Integer.valueOf(wa8.z0(svb.w0(i3, nvbVar))));
                    }
                    int i4 = svb.oi;
                    hmVar.k(Integer.valueOf(svb.w0(i4, nvbVar)));
                    hmVar2.k(Integer.valueOf(svb.w0(i4, nvbVar)));
                    ttaVar.setTextColor(svb.w0(svb.B8, nvbVar));
                    tt1Var.setTextColor(svb.w0(svb.A8, nvbVar));
                }
                invalidate();
            } catch (Exception e3) {
                if4.g(e3, true);
            }
        }
    }
}
