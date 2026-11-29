package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class n68 extends FrameLayout implements tqb {
    public oe7 E;
    public byte F;
    public final RectF G;
    public final wqb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final rc0 e;
    public final nt1 f;
    public final yoa h;
    public boolean n;
    public final um r;
    public final um s;
    public final um w;
    public final o9b x;
    public final mn y;

    public n68(int i, long j, wqb wqbVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        rc0 rc0Var = new rc0((wqb) null);
        this.e = rc0Var;
        this.w = new um(hm.L(20.0f), 13, this, false);
        this.x = new o9b(this);
        this.y = new mn(320L, this, r53.h);
        this.G = new RectF();
        this.b = i;
        this.a = wqbVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        nt1 nt1Var = new nt1((byte) 2, context, this);
        this.f = nt1Var;
        this.r = new um(hm.L(17.0f), nt1Var);
        this.s = new um(hm.L(24.0f), nt1Var);
        nt1Var.setLeftDrawableOutside(true);
        nt1Var.setRightDrawableOutside(true);
        nt1Var.setTextColor(-1);
        nt1Var.setTextSize(20);
        nt1Var.setTypeface(hm.o());
        nt1Var.setWidthWrapContent(true);
        addView(nt1Var, dve.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        yoa yoaVar = new yoa(context);
        this.h = yoaVar;
        yoaVar.setTextSize(14);
        yoaVar.setTextColor(-2130706433);
        yoaVar.setGravity(1);
        addView(yoaVar, dve.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(hm.L(96.0f));
        if (z) {
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
            if (N0 == null) {
                r = "";
            } else {
                r = N0.title;
            }
            rc0Var.p(N0);
            imageReceiver.U(N0, rc0Var, null);
            c = fh3.c(N0);
            if (N0 != null) {
                j2 = fh3.f(N0.emoji_status);
            }
        } else {
            TLRPC.User f = aec.h(i).f();
            r = nec.r(f);
            rc0Var.q(f);
            imageReceiver.U(f, rc0Var, null);
            c = fh3.c(f);
            if (f != null) {
                j2 = fh3.f(f.emoji_status);
            }
        }
        try {
            r = uw3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat N02 = ye7.t1(i).N0(Long.valueOf(j3));
            TLRPC.ChatFull O0 = ye7.t1(i).O0(j3);
            if (O0 != null && O0.participants_count > 0) {
                boolean V = de2.V(N02);
                yoa yoaVar2 = this.h;
                int i4 = O0.participants_count;
                if (V) {
                    yoaVar2.l(nd6.H(',', "Subscribers", i4), false);
                } else {
                    yoaVar2.l(nd6.H(',', "Members", i4), false);
                }
            } else if (N02 != null && N02.participants_count > 0) {
                boolean V2 = de2.V(N02);
                yoa yoaVar3 = this.h;
                int i5 = N02.participants_count;
                if (V2) {
                    yoaVar3.l(nd6.H(',', "Subscribers", i5), false);
                } else {
                    yoaVar3.l(nd6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = de2.t0(N02);
                boolean V3 = de2.V(N02);
                yoa yoaVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752256;
                    } else {
                        i3 = 2131752267;
                    }
                    yoaVar4.l(nd6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748360;
                    } else {
                        i2 = 2131748363;
                    }
                    yoaVar4.l(nd6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(nd6.M0(2131747521, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int v0;
        int v02;
        oe7 oe7Var;
        wqb wqbVar = this.a;
        if (i >= 14) {
            pe7 pe7Var = ye7.t1(aec.t0).F3;
            if (pe7Var != null) {
                oe7Var = pe7Var.d(i);
            } else {
                oe7Var = null;
            }
            if (oe7Var != null) {
                int f = oe7Var.f();
                v0 = brb.v0(brb.p8[rc0.e(f)], wqbVar);
                v02 = brb.v0(brb.q8[rc0.e(f)], wqbVar);
            } else {
                long j = i;
                v0 = brb.v0(brb.p8[rc0.d(j)], wqbVar);
                v02 = brb.v0(brb.q8[rc0.d(j)], wqbVar);
            }
        } else {
            long j2 = i;
            v0 = brb.v0(brb.p8[rc0.d(j2)], wqbVar);
            v02 = brb.v0(brb.q8[rc0.d(j2)], wqbVar);
        }
        this.e.h(v0, v02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.B8));
        hashSet.add(Integer.valueOf(brb.n6));
        hashSet.add(Integer.valueOf(brb.qi));
        hashSet.add(Integer.valueOf(brb.h8));
    }

    public void b(int i, boolean z) {
        oe7 d;
        pe7 pe7Var = ye7.t1(this.b).G3;
        if (pe7Var == null) {
            d = null;
        } else {
            d = pe7Var.d(i);
        }
        c(d, z);
    }

    public final void c(oe7 oe7Var, boolean z) {
        boolean o;
        this.E = oe7Var;
        wqb wqbVar = this.a;
        if (wqbVar != null) {
            o = wqbVar.a();
        } else {
            o = brb.I.o();
        }
        nt1 nt1Var = this.f;
        yoa yoaVar = this.h;
        um umVar = this.r;
        um umVar2 = this.s;
        um umVar3 = this.w;
        if (oe7Var != null) {
            int i = oe7Var.a;
            if (i != 0) {
                umVar3.k(Integer.valueOf(i));
            } else {
                umVar3.k(Integer.valueOf(p68.z0(oe7Var.c(o))));
            }
            umVar2.k(Integer.valueOf(co2.f(0.25f, oe7Var.m(brb.I.o()), -1)));
            umVar.k(Integer.valueOf(co2.f(0.25f, oe7Var.m(brb.I.o()), -1)));
            int f = co2.f(0.5f, oe7Var.m(o), oe7Var.n(o));
            int i2 = brb.s8;
            if (!brb.c1(brb.v0(i2, wqbVar))) {
                yoaVar.setTextColor(f);
            } else {
                yoaVar.setTextColor(brb.C(o, brb.v0(i2, wqbVar), f, brb.v0(brb.h8, wqbVar), f));
            }
            nt1Var.setTextColor(-1);
        } else {
            int i3 = brb.s8;
            if (hm.B(brb.v0(i3, wqbVar)) > 0.8f) {
                umVar3.k(Integer.valueOf(brb.v0(brb.n6, wqbVar)));
            } else if (hm.B(brb.v0(i3, wqbVar)) < 0.2f) {
                umVar3.k(Integer.valueOf(brb.p1(0.5f, brb.v0(brb.A8, wqbVar))));
            } else {
                umVar3.k(Integer.valueOf(p68.z0(brb.v0(i3, wqbVar))));
            }
            int i4 = brb.qi;
            umVar2.k(Integer.valueOf(brb.v0(i4, wqbVar)));
            umVar.k(Integer.valueOf(brb.v0(i4, wqbVar)));
            yoaVar.setTextColor(brb.v0(brb.B8, wqbVar));
            nt1Var.setTextColor(brb.v0(brb.A8, wqbVar));
        }
        this.F = (byte) 0;
        this.x.c(oe7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        boolean o;
        int i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        um umVar = this.w;
        if (i2 == 0) {
            umVar.g(null, z2);
        } else {
            umVar.j(j, z2);
        }
        wqb wqbVar = this.a;
        if (wqbVar != null) {
            o = wqbVar.a();
        } else {
            o = brb.I.o();
        }
        oe7 oe7Var = this.E;
        if (oe7Var != null) {
            int i3 = oe7Var.a;
            if (i3 != 0) {
                umVar.k(Integer.valueOf(i3));
            } else {
                umVar.k(Integer.valueOf(p68.z0(oe7Var.c(o))));
            }
        } else {
            int i4 = brb.s8;
            if (hm.B(brb.v0(i4, wqbVar)) > 0.8f) {
                umVar.k(Integer.valueOf(brb.v0(brb.n6, wqbVar)));
            } else if (hm.B(brb.v0(i4, wqbVar)) < 0.2f) {
                umVar.k(Integer.valueOf(brb.p1(0.5f, brb.w0(null, brb.A8, false))));
            } else {
                umVar.k(Integer.valueOf(p68.z0(brb.w0(null, i4, false))));
            }
        }
        oe7 oe7Var2 = this.E;
        um umVar2 = this.s;
        if (oe7Var2 != null) {
            int e = oe7Var2.e(1, wqbVar);
            boolean o2 = this.E.o(o);
            oe7 oe7Var3 = this.E;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            umVar2.k(Integer.valueOf(co2.f(0.5f, e, oe7Var3.e(i, wqbVar))));
        } else {
            umVar2.k(Integer.valueOf(brb.v0(brb.qi, wqbVar)));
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
        rectF.set((getWidth() - hm.L(86.0f)) / 2.0f, getHeight() - hm.L(168.0f), (hm.L(86.0f) + width) / 2.0f, getHeight() - hm.L(82.0f));
        sta.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int L = hm.L(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(L);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width2 = (rectF.width() / 2.0f) + hm.L(4.0f);
        if (this.n) {
            f2 = 22.0f;
        } else {
            f2 = 58.0f;
        }
        float L2 = hm.L(f2);
        canvas.drawRoundRect(rectF.centerX() - width2, rectF.centerY() - width2, rectF.centerX() + width2, rectF.centerY() + width2, L2, L2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        boolean o;
        int j2;
        int[] iArr;
        um umVar = this.s;
        umVar.j(j, z2);
        umVar.m(z, z2);
        wqb wqbVar = this.a;
        if (wqbVar != null) {
            o = wqbVar.a();
        } else {
            o = brb.I.o();
        }
        oe7 oe7Var = this.E;
        if (oe7Var != null) {
            int h = oe7Var.h(o);
            boolean o2 = this.E.o(o);
            oe7 oe7Var2 = this.E;
            if (o2) {
                if (o) {
                    iArr = oe7Var2.h;
                } else {
                    iArr = oe7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = oe7Var2.j(o);
            }
            umVar.k(Integer.valueOf(co2.f(0.5f, h, j2)));
        } else {
            umVar.k(Integer.valueOf(brb.v0(brb.qi, wqbVar)));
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
        um umVar;
        um umVar2;
        nt1 nt1Var;
        yoa yoaVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        um umVar3 = this.w;
        if (umVar3 != null && (umVar = this.s) != null && (umVar2 = this.r) != null && (nt1Var = this.f) != null && (yoaVar = this.h) != null) {
            wqb wqbVar = this.a;
            try {
                if (wqbVar != null) {
                    o = wqbVar.a();
                } else {
                    o = brb.I.o();
                }
                oe7 oe7Var = this.E;
                if (oe7Var != null) {
                    int i = oe7Var.a;
                    if (i != 0) {
                        umVar3.k(Integer.valueOf(i));
                    } else {
                        umVar3.k(Integer.valueOf(p68.z0(oe7Var.c(o))));
                    }
                    umVar2.k(Integer.valueOf(co2.f(0.25f, this.E.m(brb.I.o()), -1)));
                    byte b = this.F;
                    if (b == 1) {
                        int e2 = this.E.e(1, wqbVar);
                        boolean o2 = this.E.o(o);
                        oe7 oe7Var2 = this.E;
                        if (o2) {
                            e = oe7Var2.e(4, wqbVar);
                        } else {
                            e = oe7Var2.e(2, wqbVar);
                        }
                        umVar.k(Integer.valueOf(co2.f(0.5f, e2, e)));
                    } else {
                        oe7 oe7Var3 = this.E;
                        if (b == 2) {
                            int h = oe7Var3.h(o);
                            boolean o3 = this.E.o(o);
                            oe7 oe7Var4 = this.E;
                            if (o3) {
                                if (o) {
                                    iArr = oe7Var4.h;
                                } else {
                                    iArr = oe7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = oe7Var4.j(o);
                            }
                            umVar.k(Integer.valueOf(co2.f(0.5f, h, j)));
                        } else {
                            umVar.k(Integer.valueOf(co2.f(0.25f, oe7Var3.m(brb.I.o()), -1)));
                        }
                    }
                    int f = co2.f(0.5f, this.E.m(o), this.E.n(o));
                    int i2 = brb.s8;
                    if (!brb.c1(brb.v0(i2, wqbVar))) {
                        yoaVar.setTextColor(f);
                    } else {
                        yoaVar.setTextColor(brb.C(o, brb.v0(i2, wqbVar), f, brb.v0(brb.h8, wqbVar), f));
                    }
                    nt1Var.setTextColor(-1);
                } else {
                    int i3 = brb.s8;
                    if (hm.B(brb.v0(i3, wqbVar)) > 0.8f) {
                        umVar3.k(Integer.valueOf(brb.v0(brb.n6, wqbVar)));
                    } else if (hm.B(brb.v0(i3, wqbVar)) < 0.2f) {
                        umVar3.k(Integer.valueOf(brb.p1(0.5f, brb.v0(brb.A8, wqbVar))));
                    } else {
                        umVar3.k(Integer.valueOf(p68.z0(brb.v0(i3, wqbVar))));
                    }
                    int i4 = brb.qi;
                    umVar.k(Integer.valueOf(brb.v0(i4, wqbVar)));
                    umVar2.k(Integer.valueOf(brb.v0(i4, wqbVar)));
                    yoaVar.setTextColor(brb.v0(brb.B8, wqbVar));
                    nt1Var.setTextColor(brb.v0(brb.A8, wqbVar));
                }
                invalidate();
            } catch (Exception e3) {
                fd4.g(e3, true);
            }
        }
    }
}
