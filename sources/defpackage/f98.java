package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class f98 extends FrameLayout implements ptb {
    public pg7 E;
    public byte F;
    public final RectF G;
    public final stb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final oc0 e;
    public final ot1 f;
    public final ura h;
    public boolean n;
    public final bm r;
    public final bm s;
    public final bm w;
    public final lcb x;
    public final tm y;

    public f98(int i, long j, stb stbVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        oc0 oc0Var = new oc0((stb) null);
        this.e = oc0Var;
        this.w = new bm(ol.M(20.0f), 13, this, false);
        this.x = new lcb(this);
        this.y = new tm(320L, this, j63.h);
        this.G = new RectF();
        this.b = i;
        this.a = stbVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        ot1 ot1Var = new ot1((byte) 2, context, this);
        this.f = ot1Var;
        this.r = new bm(ol.M(17.0f), ot1Var);
        this.s = new bm(ol.M(24.0f), ot1Var);
        ot1Var.setLeftDrawableOutside(true);
        ot1Var.setRightDrawableOutside(true);
        ot1Var.setTextColor(-1);
        ot1Var.setTextSize(20);
        ot1Var.setTypeface(ol.o());
        ot1Var.setWidthWrapContent(true);
        addView(ot1Var, tye.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        ura uraVar = new ura(context);
        this.h = uraVar;
        uraVar.setTextSize(14);
        uraVar.setTextColor(-2130706433);
        uraVar.setGravity(1);
        addView(uraVar, tye.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(ol.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                r = "";
            } else {
                r = M0.title;
            }
            oc0Var.p(M0);
            imageReceiver.U(M0, oc0Var, null);
            c = uh3.c(M0);
            if (M0 != null) {
                j2 = uh3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = ygc.h(i).f();
            r = mhc.r(f);
            oc0Var.q(f);
            imageReceiver.U(f, oc0Var, null);
            c = uh3.c(f);
            if (f != null) {
                j2 = uh3.f(f.emoji_status);
            }
        }
        try {
            r = sx3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = zg7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = zg7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = ne2.V(M02);
                ura uraVar2 = this.h;
                int i4 = N0.participants_count;
                if (V) {
                    uraVar2.l(pf6.H(',', "Subscribers", i4), false);
                } else {
                    uraVar2.l(pf6.H(',', "Members", i4), false);
                }
            } else if (M02 != null && M02.participants_count > 0) {
                boolean V2 = ne2.V(M02);
                ura uraVar3 = this.h;
                int i5 = M02.participants_count;
                if (V2) {
                    uraVar3.l(pf6.H(',', "Subscribers", i5), false);
                } else {
                    uraVar3.l(pf6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = ne2.t0(M02);
                boolean V3 = ne2.V(M02);
                ura uraVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752280;
                    } else {
                        i3 = 2131752291;
                    }
                    uraVar4.l(pf6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748381;
                    } else {
                        i2 = 2131748384;
                    }
                    uraVar4.l(pf6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(pf6.M0(2131747540, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int v0;
        int v02;
        pg7 pg7Var;
        stb stbVar = this.a;
        if (i >= 14) {
            qg7 qg7Var = zg7.s1(ygc.t0).F3;
            if (qg7Var != null) {
                pg7Var = qg7Var.d(i);
            } else {
                pg7Var = null;
            }
            if (pg7Var != null) {
                int f = pg7Var.f();
                v0 = xtb.v0(xtb.p8[oc0.e(f)], stbVar);
                v02 = xtb.v0(xtb.q8[oc0.e(f)], stbVar);
            } else {
                long j = i;
                v0 = xtb.v0(xtb.p8[oc0.d(j)], stbVar);
                v02 = xtb.v0(xtb.q8[oc0.d(j)], stbVar);
            }
        } else {
            long j2 = i;
            v0 = xtb.v0(xtb.p8[oc0.d(j2)], stbVar);
            v02 = xtb.v0(xtb.q8[oc0.d(j2)], stbVar);
        }
        this.e.h(v0, v02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.s8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.B8));
        hashSet.add(Integer.valueOf(xtb.n6));
        hashSet.add(Integer.valueOf(xtb.qi));
        hashSet.add(Integer.valueOf(xtb.h8));
    }

    public void b(int i, boolean z) {
        pg7 d;
        qg7 qg7Var = zg7.s1(this.b).G3;
        if (qg7Var == null) {
            d = null;
        } else {
            d = qg7Var.d(i);
        }
        c(d, z);
    }

    public final void c(pg7 pg7Var, boolean z) {
        boolean o;
        this.E = pg7Var;
        stb stbVar = this.a;
        if (stbVar != null) {
            o = stbVar.b();
        } else {
            o = xtb.I.o();
        }
        ot1 ot1Var = this.f;
        ura uraVar = this.h;
        bm bmVar = this.r;
        bm bmVar2 = this.s;
        bm bmVar3 = this.w;
        if (pg7Var != null) {
            int i = pg7Var.a;
            if (i != 0) {
                bmVar3.k(Integer.valueOf(i));
            } else {
                bmVar3.k(Integer.valueOf(h98.z0(pg7Var.c(o))));
            }
            bmVar2.k(Integer.valueOf(lo2.f(0.25f, pg7Var.m(xtb.I.o()), -1)));
            bmVar.k(Integer.valueOf(lo2.f(0.25f, pg7Var.m(xtb.I.o()), -1)));
            int f = lo2.f(0.5f, pg7Var.m(o), pg7Var.n(o));
            int i2 = xtb.s8;
            if (!xtb.c1(xtb.v0(i2, stbVar))) {
                uraVar.setTextColor(f);
            } else {
                uraVar.setTextColor(xtb.C(o, xtb.v0(i2, stbVar), f, xtb.v0(xtb.h8, stbVar), f));
            }
            ot1Var.setTextColor(-1);
        } else {
            int i3 = xtb.s8;
            if (ol.B(xtb.v0(i3, stbVar)) > 0.8f) {
                bmVar3.k(Integer.valueOf(xtb.v0(xtb.n6, stbVar)));
            } else if (ol.B(xtb.v0(i3, stbVar)) < 0.2f) {
                bmVar3.k(Integer.valueOf(xtb.p1(0.5f, xtb.v0(xtb.A8, stbVar))));
            } else {
                bmVar3.k(Integer.valueOf(h98.z0(xtb.v0(i3, stbVar))));
            }
            int i4 = xtb.qi;
            bmVar2.k(Integer.valueOf(xtb.v0(i4, stbVar)));
            bmVar.k(Integer.valueOf(xtb.v0(i4, stbVar)));
            uraVar.setTextColor(xtb.v0(xtb.B8, stbVar));
            ot1Var.setTextColor(xtb.v0(xtb.A8, stbVar));
        }
        this.F = (byte) 0;
        this.x.c(pg7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        boolean o;
        int i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        bm bmVar = this.w;
        if (i2 == 0) {
            bmVar.g(null, z2);
        } else {
            bmVar.j(j, z2);
        }
        stb stbVar = this.a;
        if (stbVar != null) {
            o = stbVar.b();
        } else {
            o = xtb.I.o();
        }
        pg7 pg7Var = this.E;
        if (pg7Var != null) {
            int i3 = pg7Var.a;
            if (i3 != 0) {
                bmVar.k(Integer.valueOf(i3));
            } else {
                bmVar.k(Integer.valueOf(h98.z0(pg7Var.c(o))));
            }
        } else {
            int i4 = xtb.s8;
            if (ol.B(xtb.v0(i4, stbVar)) > 0.8f) {
                bmVar.k(Integer.valueOf(xtb.v0(xtb.n6, stbVar)));
            } else if (ol.B(xtb.v0(i4, stbVar)) < 0.2f) {
                bmVar.k(Integer.valueOf(xtb.p1(0.5f, xtb.w0(null, xtb.A8, false))));
            } else {
                bmVar.k(Integer.valueOf(h98.z0(xtb.w0(null, i4, false))));
            }
        }
        pg7 pg7Var2 = this.E;
        bm bmVar2 = this.s;
        if (pg7Var2 != null) {
            int e = pg7Var2.e(1, stbVar);
            boolean o2 = this.E.o(o);
            pg7 pg7Var3 = this.E;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            bmVar2.k(Integer.valueOf(lo2.f(0.5f, e, pg7Var3.e(i, stbVar))));
        } else {
            bmVar2.k(Integer.valueOf(xtb.v0(xtb.qi, stbVar)));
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
        rectF.set((getWidth() - ol.M(86.0f)) / 2.0f, getHeight() - ol.M(168.0f), (ol.M(86.0f) + width) / 2.0f, getHeight() - ol.M(82.0f));
        pwa.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int M = ol.M(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width2 = (rectF.width() / 2.0f) + ol.M(4.0f);
        if (this.n) {
            f2 = 22.0f;
        } else {
            f2 = 58.0f;
        }
        float M2 = ol.M(f2);
        canvas.drawRoundRect(rectF.centerX() - width2, rectF.centerY() - width2, rectF.centerX() + width2, rectF.centerY() + width2, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        boolean o;
        int j2;
        int[] iArr;
        bm bmVar = this.s;
        bmVar.j(j, z2);
        bmVar.m(z, z2);
        stb stbVar = this.a;
        if (stbVar != null) {
            o = stbVar.b();
        } else {
            o = xtb.I.o();
        }
        pg7 pg7Var = this.E;
        if (pg7Var != null) {
            int h = pg7Var.h(o);
            boolean o2 = this.E.o(o);
            pg7 pg7Var2 = this.E;
            if (o2) {
                if (o) {
                    iArr = pg7Var2.h;
                } else {
                    iArr = pg7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = pg7Var2.j(o);
            }
            bmVar.k(Integer.valueOf(lo2.f(0.5f, h, j2)));
        } else {
            bmVar.k(Integer.valueOf(xtb.v0(xtb.qi, stbVar)));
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
        bm bmVar;
        bm bmVar2;
        ot1 ot1Var;
        ura uraVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        bm bmVar3 = this.w;
        if (bmVar3 != null && (bmVar = this.s) != null && (bmVar2 = this.r) != null && (ot1Var = this.f) != null && (uraVar = this.h) != null) {
            stb stbVar = this.a;
            try {
                if (stbVar != null) {
                    o = stbVar.b();
                } else {
                    o = xtb.I.o();
                }
                pg7 pg7Var = this.E;
                if (pg7Var != null) {
                    int i = pg7Var.a;
                    if (i != 0) {
                        bmVar3.k(Integer.valueOf(i));
                    } else {
                        bmVar3.k(Integer.valueOf(h98.z0(pg7Var.c(o))));
                    }
                    bmVar2.k(Integer.valueOf(lo2.f(0.25f, this.E.m(xtb.I.o()), -1)));
                    byte b = this.F;
                    if (b == 1) {
                        int e2 = this.E.e(1, stbVar);
                        boolean o2 = this.E.o(o);
                        pg7 pg7Var2 = this.E;
                        if (o2) {
                            e = pg7Var2.e(4, stbVar);
                        } else {
                            e = pg7Var2.e(2, stbVar);
                        }
                        bmVar.k(Integer.valueOf(lo2.f(0.5f, e2, e)));
                    } else {
                        pg7 pg7Var3 = this.E;
                        if (b == 2) {
                            int h = pg7Var3.h(o);
                            boolean o3 = this.E.o(o);
                            pg7 pg7Var4 = this.E;
                            if (o3) {
                                if (o) {
                                    iArr = pg7Var4.h;
                                } else {
                                    iArr = pg7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = pg7Var4.j(o);
                            }
                            bmVar.k(Integer.valueOf(lo2.f(0.5f, h, j)));
                        } else {
                            bmVar.k(Integer.valueOf(lo2.f(0.25f, pg7Var3.m(xtb.I.o()), -1)));
                        }
                    }
                    int f = lo2.f(0.5f, this.E.m(o), this.E.n(o));
                    int i2 = xtb.s8;
                    if (!xtb.c1(xtb.v0(i2, stbVar))) {
                        uraVar.setTextColor(f);
                    } else {
                        uraVar.setTextColor(xtb.C(o, xtb.v0(i2, stbVar), f, xtb.v0(xtb.h8, stbVar), f));
                    }
                    ot1Var.setTextColor(-1);
                } else {
                    int i3 = xtb.s8;
                    if (ol.B(xtb.v0(i3, stbVar)) > 0.8f) {
                        bmVar3.k(Integer.valueOf(xtb.v0(xtb.n6, stbVar)));
                    } else if (ol.B(xtb.v0(i3, stbVar)) < 0.2f) {
                        bmVar3.k(Integer.valueOf(xtb.p1(0.5f, xtb.v0(xtb.A8, stbVar))));
                    } else {
                        bmVar3.k(Integer.valueOf(h98.z0(xtb.v0(i3, stbVar))));
                    }
                    int i4 = xtb.qi;
                    bmVar.k(Integer.valueOf(xtb.v0(i4, stbVar)));
                    bmVar2.k(Integer.valueOf(xtb.v0(i4, stbVar)));
                    uraVar.setTextColor(xtb.v0(xtb.B8, stbVar));
                    ot1Var.setTextColor(xtb.v0(xtb.A8, stbVar));
                }
                invalidate();
            } catch (Exception e3) {
                ve4.g(e3, true);
            }
        }
    }
}
