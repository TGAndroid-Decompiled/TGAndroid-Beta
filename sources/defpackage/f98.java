package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class f98 extends FrameLayout implements ptb {
    public qg7 E;
    public byte F;
    public final RectF G;
    public final stb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final pc0 e;
    public final pt1 f;
    public final ura h;
    public boolean n;
    public final cm r;
    public final cm s;
    public final cm w;
    public final mcb x;
    public final um y;

    public f98(int i, long j, stb stbVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        pc0 pc0Var = new pc0((stb) null);
        this.e = pc0Var;
        this.w = new cm(pl.M(20.0f), 13, this, false);
        this.x = new mcb(this);
        this.y = new um(320L, this, k63.h);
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
        pt1 pt1Var = new pt1((byte) 2, context, this);
        this.f = pt1Var;
        this.r = new cm(pl.M(17.0f), pt1Var);
        this.s = new cm(pl.M(24.0f), pt1Var);
        pt1Var.setLeftDrawableOutside(true);
        pt1Var.setRightDrawableOutside(true);
        pt1Var.setTextColor(-1);
        pt1Var.setTextSize(20);
        pt1Var.setTypeface(pl.o());
        pt1Var.setWidthWrapContent(true);
        addView(pt1Var, sye.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        ura uraVar = new ura(context);
        this.h = uraVar;
        uraVar.setTextSize(14);
        uraVar.setTextColor(-2130706433);
        uraVar.setGravity(1);
        addView(uraVar, sye.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(pl.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                r = "";
            } else {
                r = M0.title;
            }
            pc0Var.p(M0);
            imageReceiver.U(M0, pc0Var, null);
            c = vh3.c(M0);
            if (M0 != null) {
                j2 = vh3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = ygc.h(i).f();
            r = mhc.r(f);
            pc0Var.q(f);
            imageReceiver.U(f, pc0Var, null);
            c = vh3.c(f);
            if (f != null) {
                j2 = vh3.f(f.emoji_status);
            }
        }
        try {
            r = tx3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = ah7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = ah7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = oe2.V(M02);
                ura uraVar2 = this.h;
                int i4 = N0.participants_count;
                if (V) {
                    uraVar2.l(qf6.H(',', "Subscribers", i4), false);
                } else {
                    uraVar2.l(qf6.H(',', "Members", i4), false);
                }
            } else if (M02 != null && M02.participants_count > 0) {
                boolean V2 = oe2.V(M02);
                ura uraVar3 = this.h;
                int i5 = M02.participants_count;
                if (V2) {
                    uraVar3.l(qf6.H(',', "Subscribers", i5), false);
                } else {
                    uraVar3.l(qf6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = oe2.t0(M02);
                boolean V3 = oe2.V(M02);
                ura uraVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752280;
                    } else {
                        i3 = 2131752291;
                    }
                    uraVar4.l(qf6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748381;
                    } else {
                        i2 = 2131748384;
                    }
                    uraVar4.l(qf6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(qf6.M0(2131747540, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int v0;
        int v02;
        qg7 qg7Var;
        stb stbVar = this.a;
        if (i >= 14) {
            rg7 rg7Var = ah7.s1(ygc.t0).H3;
            if (rg7Var != null) {
                qg7Var = rg7Var.d(i);
            } else {
                qg7Var = null;
            }
            if (qg7Var != null) {
                int f = qg7Var.f();
                v0 = wtb.v0(wtb.p8[pc0.e(f)], stbVar);
                v02 = wtb.v0(wtb.q8[pc0.e(f)], stbVar);
            } else {
                long j = i;
                v0 = wtb.v0(wtb.p8[pc0.d(j)], stbVar);
                v02 = wtb.v0(wtb.q8[pc0.d(j)], stbVar);
            }
        } else {
            long j2 = i;
            v0 = wtb.v0(wtb.p8[pc0.d(j2)], stbVar);
            v02 = wtb.v0(wtb.q8[pc0.d(j2)], stbVar);
        }
        this.e.h(v0, v02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.B8));
        hashSet.add(Integer.valueOf(wtb.n6));
        hashSet.add(Integer.valueOf(wtb.qi));
        hashSet.add(Integer.valueOf(wtb.h8));
    }

    public void b(int i, boolean z) {
        qg7 d;
        rg7 rg7Var = ah7.s1(this.b).I3;
        if (rg7Var == null) {
            d = null;
        } else {
            d = rg7Var.d(i);
        }
        c(d, z);
    }

    public final void c(qg7 qg7Var, boolean z) {
        boolean o;
        this.E = qg7Var;
        stb stbVar = this.a;
        if (stbVar != null) {
            o = stbVar.b();
        } else {
            o = wtb.I.o();
        }
        pt1 pt1Var = this.f;
        ura uraVar = this.h;
        cm cmVar = this.r;
        cm cmVar2 = this.s;
        cm cmVar3 = this.w;
        if (qg7Var != null) {
            int i = qg7Var.a;
            if (i != 0) {
                cmVar3.k(Integer.valueOf(i));
            } else {
                cmVar3.k(Integer.valueOf(h98.z0(qg7Var.c(o))));
            }
            cmVar2.k(Integer.valueOf(mo2.f(0.25f, qg7Var.m(wtb.I.o()), -1)));
            cmVar.k(Integer.valueOf(mo2.f(0.25f, qg7Var.m(wtb.I.o()), -1)));
            int f = mo2.f(0.5f, qg7Var.m(o), qg7Var.n(o));
            int i2 = wtb.s8;
            if (!wtb.c1(wtb.v0(i2, stbVar))) {
                uraVar.setTextColor(f);
            } else {
                uraVar.setTextColor(wtb.C(o, wtb.v0(i2, stbVar), f, wtb.v0(wtb.h8, stbVar), f));
            }
            pt1Var.setTextColor(-1);
        } else {
            int i3 = wtb.s8;
            if (pl.B(wtb.v0(i3, stbVar)) > 0.8f) {
                cmVar3.k(Integer.valueOf(wtb.v0(wtb.n6, stbVar)));
            } else if (pl.B(wtb.v0(i3, stbVar)) < 0.2f) {
                cmVar3.k(Integer.valueOf(wtb.p1(0.5f, wtb.v0(wtb.A8, stbVar))));
            } else {
                cmVar3.k(Integer.valueOf(h98.z0(wtb.v0(i3, stbVar))));
            }
            int i4 = wtb.qi;
            cmVar2.k(Integer.valueOf(wtb.v0(i4, stbVar)));
            cmVar.k(Integer.valueOf(wtb.v0(i4, stbVar)));
            uraVar.setTextColor(wtb.v0(wtb.B8, stbVar));
            pt1Var.setTextColor(wtb.v0(wtb.A8, stbVar));
        }
        this.F = (byte) 0;
        this.x.c(qg7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        boolean o;
        int i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        cm cmVar = this.w;
        if (i2 == 0) {
            cmVar.g(null, z2);
        } else {
            cmVar.j(j, z2);
        }
        stb stbVar = this.a;
        if (stbVar != null) {
            o = stbVar.b();
        } else {
            o = wtb.I.o();
        }
        qg7 qg7Var = this.E;
        if (qg7Var != null) {
            int i3 = qg7Var.a;
            if (i3 != 0) {
                cmVar.k(Integer.valueOf(i3));
            } else {
                cmVar.k(Integer.valueOf(h98.z0(qg7Var.c(o))));
            }
        } else {
            int i4 = wtb.s8;
            if (pl.B(wtb.v0(i4, stbVar)) > 0.8f) {
                cmVar.k(Integer.valueOf(wtb.v0(wtb.n6, stbVar)));
            } else if (pl.B(wtb.v0(i4, stbVar)) < 0.2f) {
                cmVar.k(Integer.valueOf(wtb.p1(0.5f, wtb.w0(null, wtb.A8, false))));
            } else {
                cmVar.k(Integer.valueOf(h98.z0(wtb.w0(null, i4, false))));
            }
        }
        qg7 qg7Var2 = this.E;
        cm cmVar2 = this.s;
        if (qg7Var2 != null) {
            int e = qg7Var2.e(1, stbVar);
            boolean o2 = this.E.o(o);
            qg7 qg7Var3 = this.E;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            cmVar2.k(Integer.valueOf(mo2.f(0.5f, e, qg7Var3.e(i, stbVar))));
        } else {
            cmVar2.k(Integer.valueOf(wtb.v0(wtb.qi, stbVar)));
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
        rectF.set((getWidth() - pl.M(86.0f)) / 2.0f, getHeight() - pl.M(168.0f), (pl.M(86.0f) + width) / 2.0f, getHeight() - pl.M(82.0f));
        pwa.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int M = pl.M(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width2 = (rectF.width() / 2.0f) + pl.M(4.0f);
        if (this.n) {
            f2 = 22.0f;
        } else {
            f2 = 58.0f;
        }
        float M2 = pl.M(f2);
        canvas.drawRoundRect(rectF.centerX() - width2, rectF.centerY() - width2, rectF.centerX() + width2, rectF.centerY() + width2, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        boolean o;
        int j2;
        int[] iArr;
        cm cmVar = this.s;
        cmVar.j(j, z2);
        cmVar.m(z, z2);
        stb stbVar = this.a;
        if (stbVar != null) {
            o = stbVar.b();
        } else {
            o = wtb.I.o();
        }
        qg7 qg7Var = this.E;
        if (qg7Var != null) {
            int h = qg7Var.h(o);
            boolean o2 = this.E.o(o);
            qg7 qg7Var2 = this.E;
            if (o2) {
                if (o) {
                    iArr = qg7Var2.h;
                } else {
                    iArr = qg7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = qg7Var2.j(o);
            }
            cmVar.k(Integer.valueOf(mo2.f(0.5f, h, j2)));
        } else {
            cmVar.k(Integer.valueOf(wtb.v0(wtb.qi, stbVar)));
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
        cm cmVar;
        cm cmVar2;
        pt1 pt1Var;
        ura uraVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        cm cmVar3 = this.w;
        if (cmVar3 != null && (cmVar = this.s) != null && (cmVar2 = this.r) != null && (pt1Var = this.f) != null && (uraVar = this.h) != null) {
            stb stbVar = this.a;
            try {
                if (stbVar != null) {
                    o = stbVar.b();
                } else {
                    o = wtb.I.o();
                }
                qg7 qg7Var = this.E;
                if (qg7Var != null) {
                    int i = qg7Var.a;
                    if (i != 0) {
                        cmVar3.k(Integer.valueOf(i));
                    } else {
                        cmVar3.k(Integer.valueOf(h98.z0(qg7Var.c(o))));
                    }
                    cmVar2.k(Integer.valueOf(mo2.f(0.25f, this.E.m(wtb.I.o()), -1)));
                    byte b = this.F;
                    if (b == 1) {
                        int e2 = this.E.e(1, stbVar);
                        boolean o2 = this.E.o(o);
                        qg7 qg7Var2 = this.E;
                        if (o2) {
                            e = qg7Var2.e(4, stbVar);
                        } else {
                            e = qg7Var2.e(2, stbVar);
                        }
                        cmVar.k(Integer.valueOf(mo2.f(0.5f, e2, e)));
                    } else {
                        qg7 qg7Var3 = this.E;
                        if (b == 2) {
                            int h = qg7Var3.h(o);
                            boolean o3 = this.E.o(o);
                            qg7 qg7Var4 = this.E;
                            if (o3) {
                                if (o) {
                                    iArr = qg7Var4.h;
                                } else {
                                    iArr = qg7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = qg7Var4.j(o);
                            }
                            cmVar.k(Integer.valueOf(mo2.f(0.5f, h, j)));
                        } else {
                            cmVar.k(Integer.valueOf(mo2.f(0.25f, qg7Var3.m(wtb.I.o()), -1)));
                        }
                    }
                    int f = mo2.f(0.5f, this.E.m(o), this.E.n(o));
                    int i2 = wtb.s8;
                    if (!wtb.c1(wtb.v0(i2, stbVar))) {
                        uraVar.setTextColor(f);
                    } else {
                        uraVar.setTextColor(wtb.C(o, wtb.v0(i2, stbVar), f, wtb.v0(wtb.h8, stbVar), f));
                    }
                    pt1Var.setTextColor(-1);
                } else {
                    int i3 = wtb.s8;
                    if (pl.B(wtb.v0(i3, stbVar)) > 0.8f) {
                        cmVar3.k(Integer.valueOf(wtb.v0(wtb.n6, stbVar)));
                    } else if (pl.B(wtb.v0(i3, stbVar)) < 0.2f) {
                        cmVar3.k(Integer.valueOf(wtb.p1(0.5f, wtb.v0(wtb.A8, stbVar))));
                    } else {
                        cmVar3.k(Integer.valueOf(h98.z0(wtb.v0(i3, stbVar))));
                    }
                    int i4 = wtb.qi;
                    cmVar.k(Integer.valueOf(wtb.v0(i4, stbVar)));
                    cmVar2.k(Integer.valueOf(wtb.v0(i4, stbVar)));
                    uraVar.setTextColor(wtb.v0(wtb.B8, stbVar));
                    pt1Var.setTextColor(wtb.v0(wtb.A8, stbVar));
                }
                invalidate();
            } catch (Exception e3) {
                ve4.g(e3, true);
            }
        }
    }
}
