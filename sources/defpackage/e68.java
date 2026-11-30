package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class e68 extends FrameLayout implements hqb {
    public sd7 E;
    public byte F;
    public final RectF G;
    public final kqb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final rb0 e;
    public final ps1 f;
    public final qoa h;
    public boolean n;
    public final tl r;
    public final tl s;
    public final tl w;
    public final g9b x;
    public final lm y;

    public e68(int i, long j, kqb kqbVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        rb0 rb0Var = new rb0((kqb) null);
        this.e = rb0Var;
        this.w = new tl(gl.M(20.0f), 13, this, false);
        this.x = new g9b(this);
        this.y = new lm(320L, this, t43.h);
        this.G = new RectF();
        this.b = i;
        this.a = kqbVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        ps1 ps1Var = new ps1((byte) 2, context, this);
        this.f = ps1Var;
        this.r = new tl(gl.M(17.0f), ps1Var);
        this.s = new tl(gl.M(24.0f), ps1Var);
        ps1Var.setLeftDrawableOutside(true);
        ps1Var.setRightDrawableOutside(true);
        ps1Var.setTextColor(-1);
        ps1Var.setTextSize(20);
        ps1Var.setTypeface(gl.o());
        ps1Var.setWidthWrapContent(true);
        addView(ps1Var, que.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        qoa qoaVar = new qoa(context);
        this.h = qoaVar;
        qoaVar.setTextSize(14);
        qoaVar.setTextColor(-2130706433);
        qoaVar.setGravity(1);
        addView(qoaVar, que.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(gl.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                r = "";
            } else {
                r = M0.title;
            }
            rb0Var.p(M0);
            imageReceiver.U(M0, rb0Var, null);
            c = fg3.c(M0);
            if (M0 != null) {
                j2 = fg3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = pdc.h(i).f();
            r = cec.r(f);
            rb0Var.q(f);
            imageReceiver.U(f, rb0Var, null);
            c = fg3.c(f);
            if (f != null) {
                j2 = fg3.f(f.emoji_status);
            }
        }
        try {
            r = yv3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = ce7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = ce7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = fd2.V(M02);
                qoa qoaVar2 = this.h;
                int i4 = N0.participants_count;
                if (V) {
                    qoaVar2.l(sc6.H(',', "Subscribers", i4), false);
                } else {
                    qoaVar2.l(sc6.H(',', "Members", i4), false);
                }
            } else if (M02 != null && M02.participants_count > 0) {
                boolean V2 = fd2.V(M02);
                qoa qoaVar3 = this.h;
                int i5 = M02.participants_count;
                if (V2) {
                    qoaVar3.l(sc6.H(',', "Subscribers", i5), false);
                } else {
                    qoaVar3.l(sc6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = fd2.t0(M02);
                boolean V3 = fd2.V(M02);
                qoa qoaVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752280;
                    } else {
                        i3 = 2131752291;
                    }
                    qoaVar4.l(sc6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748384;
                    } else {
                        i2 = 2131748387;
                    }
                    qoaVar4.l(sc6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(sc6.M0(2131747545, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int v0;
        int v02;
        sd7 sd7Var;
        kqb kqbVar = this.a;
        if (i >= 14) {
            td7 td7Var = ce7.s1(pdc.t0).F3;
            if (td7Var != null) {
                sd7Var = td7Var.d(i);
            } else {
                sd7Var = null;
            }
            if (sd7Var != null) {
                int f = sd7Var.f();
                v0 = pqb.v0(pqb.p8[rb0.e(f)], kqbVar);
                v02 = pqb.v0(pqb.q8[rb0.e(f)], kqbVar);
            } else {
                long j = i;
                v0 = pqb.v0(pqb.p8[rb0.d(j)], kqbVar);
                v02 = pqb.v0(pqb.q8[rb0.d(j)], kqbVar);
            }
        } else {
            long j2 = i;
            v0 = pqb.v0(pqb.p8[rb0.d(j2)], kqbVar);
            v02 = pqb.v0(pqb.q8[rb0.d(j2)], kqbVar);
        }
        this.e.h(v0, v02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.B8));
        hashSet.add(Integer.valueOf(pqb.n6));
        hashSet.add(Integer.valueOf(pqb.qi));
        hashSet.add(Integer.valueOf(pqb.h8));
    }

    public void b(int i, boolean z) {
        sd7 d;
        td7 td7Var = ce7.s1(this.b).G3;
        if (td7Var == null) {
            d = null;
        } else {
            d = td7Var.d(i);
        }
        c(d, z);
    }

    public final void c(sd7 sd7Var, boolean z) {
        boolean o;
        this.E = sd7Var;
        kqb kqbVar = this.a;
        if (kqbVar != null) {
            o = kqbVar.a();
        } else {
            o = pqb.I.o();
        }
        ps1 ps1Var = this.f;
        qoa qoaVar = this.h;
        tl tlVar = this.r;
        tl tlVar2 = this.s;
        tl tlVar3 = this.w;
        if (sd7Var != null) {
            int i = sd7Var.a;
            if (i != 0) {
                tlVar3.k(Integer.valueOf(i));
            } else {
                tlVar3.k(Integer.valueOf(g68.y0(sd7Var.c(o))));
            }
            tlVar2.k(Integer.valueOf(en2.f(0.25f, sd7Var.m(pqb.I.o()), -1)));
            tlVar.k(Integer.valueOf(en2.f(0.25f, sd7Var.m(pqb.I.o()), -1)));
            int f = en2.f(0.5f, sd7Var.m(o), sd7Var.n(o));
            int i2 = pqb.s8;
            if (!pqb.c1(pqb.v0(i2, kqbVar))) {
                qoaVar.setTextColor(f);
            } else {
                qoaVar.setTextColor(pqb.C(o, pqb.v0(i2, kqbVar), f, pqb.v0(pqb.h8, kqbVar), f));
            }
            ps1Var.setTextColor(-1);
        } else {
            int i3 = pqb.s8;
            if (gl.B(pqb.v0(i3, kqbVar)) > 0.8f) {
                tlVar3.k(Integer.valueOf(pqb.v0(pqb.n6, kqbVar)));
            } else if (gl.B(pqb.v0(i3, kqbVar)) < 0.2f) {
                tlVar3.k(Integer.valueOf(pqb.p1(0.5f, pqb.v0(pqb.A8, kqbVar))));
            } else {
                tlVar3.k(Integer.valueOf(g68.y0(pqb.v0(i3, kqbVar))));
            }
            int i4 = pqb.qi;
            tlVar2.k(Integer.valueOf(pqb.v0(i4, kqbVar)));
            tlVar.k(Integer.valueOf(pqb.v0(i4, kqbVar)));
            qoaVar.setTextColor(pqb.v0(pqb.B8, kqbVar));
            ps1Var.setTextColor(pqb.v0(pqb.A8, kqbVar));
        }
        this.F = (byte) 0;
        this.x.c(sd7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        boolean o;
        int i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tl tlVar = this.w;
        if (i2 == 0) {
            tlVar.g(null, z2);
        } else {
            tlVar.j(j, z2);
        }
        kqb kqbVar = this.a;
        if (kqbVar != null) {
            o = kqbVar.a();
        } else {
            o = pqb.I.o();
        }
        sd7 sd7Var = this.E;
        if (sd7Var != null) {
            int i3 = sd7Var.a;
            if (i3 != 0) {
                tlVar.k(Integer.valueOf(i3));
            } else {
                tlVar.k(Integer.valueOf(g68.y0(sd7Var.c(o))));
            }
        } else {
            int i4 = pqb.s8;
            if (gl.B(pqb.v0(i4, kqbVar)) > 0.8f) {
                tlVar.k(Integer.valueOf(pqb.v0(pqb.n6, kqbVar)));
            } else if (gl.B(pqb.v0(i4, kqbVar)) < 0.2f) {
                tlVar.k(Integer.valueOf(pqb.p1(0.5f, pqb.w0(null, pqb.A8, false))));
            } else {
                tlVar.k(Integer.valueOf(g68.y0(pqb.w0(null, i4, false))));
            }
        }
        sd7 sd7Var2 = this.E;
        tl tlVar2 = this.s;
        if (sd7Var2 != null) {
            int e = sd7Var2.e(1, kqbVar);
            boolean o2 = this.E.o(o);
            sd7 sd7Var3 = this.E;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            tlVar2.k(Integer.valueOf(en2.f(0.5f, e, sd7Var3.e(i, kqbVar))));
        } else {
            tlVar2.k(Integer.valueOf(pqb.v0(pqb.qi, kqbVar)));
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
        rectF.set((getWidth() - gl.M(86.0f)) / 2.0f, getHeight() - gl.M(168.0f), (gl.M(86.0f) + width) / 2.0f, getHeight() - gl.M(82.0f));
        jta.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int M = gl.M(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width2 = (rectF.width() / 2.0f) + gl.M(4.0f);
        if (this.n) {
            f2 = 22.0f;
        } else {
            f2 = 58.0f;
        }
        float M2 = gl.M(f2);
        canvas.drawRoundRect(rectF.centerX() - width2, rectF.centerY() - width2, rectF.centerX() + width2, rectF.centerY() + width2, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        boolean o;
        int j2;
        int[] iArr;
        tl tlVar = this.s;
        tlVar.j(j, z2);
        tlVar.m(z, z2);
        kqb kqbVar = this.a;
        if (kqbVar != null) {
            o = kqbVar.a();
        } else {
            o = pqb.I.o();
        }
        sd7 sd7Var = this.E;
        if (sd7Var != null) {
            int h = sd7Var.h(o);
            boolean o2 = this.E.o(o);
            sd7 sd7Var2 = this.E;
            if (o2) {
                if (o) {
                    iArr = sd7Var2.h;
                } else {
                    iArr = sd7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = sd7Var2.j(o);
            }
            tlVar.k(Integer.valueOf(en2.f(0.5f, h, j2)));
        } else {
            tlVar.k(Integer.valueOf(pqb.v0(pqb.qi, kqbVar)));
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
        tl tlVar;
        tl tlVar2;
        ps1 ps1Var;
        qoa qoaVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        tl tlVar3 = this.w;
        if (tlVar3 != null && (tlVar = this.s) != null && (tlVar2 = this.r) != null && (ps1Var = this.f) != null && (qoaVar = this.h) != null) {
            kqb kqbVar = this.a;
            try {
                if (kqbVar != null) {
                    o = kqbVar.a();
                } else {
                    o = pqb.I.o();
                }
                sd7 sd7Var = this.E;
                if (sd7Var != null) {
                    int i = sd7Var.a;
                    if (i != 0) {
                        tlVar3.k(Integer.valueOf(i));
                    } else {
                        tlVar3.k(Integer.valueOf(g68.y0(sd7Var.c(o))));
                    }
                    tlVar2.k(Integer.valueOf(en2.f(0.25f, this.E.m(pqb.I.o()), -1)));
                    byte b = this.F;
                    if (b == 1) {
                        int e2 = this.E.e(1, kqbVar);
                        boolean o2 = this.E.o(o);
                        sd7 sd7Var2 = this.E;
                        if (o2) {
                            e = sd7Var2.e(4, kqbVar);
                        } else {
                            e = sd7Var2.e(2, kqbVar);
                        }
                        tlVar.k(Integer.valueOf(en2.f(0.5f, e2, e)));
                    } else {
                        sd7 sd7Var3 = this.E;
                        if (b == 2) {
                            int h = sd7Var3.h(o);
                            boolean o3 = this.E.o(o);
                            sd7 sd7Var4 = this.E;
                            if (o3) {
                                if (o) {
                                    iArr = sd7Var4.h;
                                } else {
                                    iArr = sd7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = sd7Var4.j(o);
                            }
                            tlVar.k(Integer.valueOf(en2.f(0.5f, h, j)));
                        } else {
                            tlVar.k(Integer.valueOf(en2.f(0.25f, sd7Var3.m(pqb.I.o()), -1)));
                        }
                    }
                    int f = en2.f(0.5f, this.E.m(o), this.E.n(o));
                    int i2 = pqb.s8;
                    if (!pqb.c1(pqb.v0(i2, kqbVar))) {
                        qoaVar.setTextColor(f);
                    } else {
                        qoaVar.setTextColor(pqb.C(o, pqb.v0(i2, kqbVar), f, pqb.v0(pqb.h8, kqbVar), f));
                    }
                    ps1Var.setTextColor(-1);
                } else {
                    int i3 = pqb.s8;
                    if (gl.B(pqb.v0(i3, kqbVar)) > 0.8f) {
                        tlVar3.k(Integer.valueOf(pqb.v0(pqb.n6, kqbVar)));
                    } else if (gl.B(pqb.v0(i3, kqbVar)) < 0.2f) {
                        tlVar3.k(Integer.valueOf(pqb.p1(0.5f, pqb.v0(pqb.A8, kqbVar))));
                    } else {
                        tlVar3.k(Integer.valueOf(g68.y0(pqb.v0(i3, kqbVar))));
                    }
                    int i4 = pqb.qi;
                    tlVar.k(Integer.valueOf(pqb.v0(i4, kqbVar)));
                    tlVar2.k(Integer.valueOf(pqb.v0(i4, kqbVar)));
                    qoaVar.setTextColor(pqb.v0(pqb.B8, kqbVar));
                    ps1Var.setTextColor(pqb.v0(pqb.A8, kqbVar));
                }
                invalidate();
            } catch (Exception e3) {
                yc4.g(e3, true);
            }
        }
    }
}
