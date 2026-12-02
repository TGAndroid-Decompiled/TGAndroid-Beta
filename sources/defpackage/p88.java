package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class p88 extends FrameLayout implements xsb {
    public vf7 E;
    public byte F;
    public final RectF G;
    public final atb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final bc0 e;
    public final bt1 f;
    public final era h;
    public boolean n;
    public final tl r;
    public final tl s;
    public final tl w;
    public final tbb x;
    public final lm y;

    public p88(int i, long j, atb atbVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        bc0 bc0Var = new bc0((atb) null);
        this.e = bc0Var;
        this.w = new tl(gl.M(20.0f), 13, this, false);
        this.x = new tbb(this);
        this.y = new lm(320L, this, q53.h);
        this.G = new RectF();
        this.b = i;
        this.a = atbVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        bt1 bt1Var = new bt1((byte) 2, context, this);
        this.f = bt1Var;
        this.r = new tl(gl.M(17.0f), bt1Var);
        this.s = new tl(gl.M(24.0f), bt1Var);
        bt1Var.setLeftDrawableOutside(true);
        bt1Var.setRightDrawableOutside(true);
        bt1Var.setTextColor(-1);
        bt1Var.setTextSize(20);
        bt1Var.setTypeface(gl.o());
        bt1Var.setWidthWrapContent(true);
        addView(bt1Var, vxe.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        era eraVar = new era(context);
        this.h = eraVar;
        eraVar.setTextSize(14);
        eraVar.setTextColor(-2130706433);
        eraVar.setGravity(1);
        addView(eraVar, vxe.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(gl.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                r = "";
            } else {
                r = M0.title;
            }
            bc0Var.p(M0);
            imageReceiver.U(M0, bc0Var, null);
            c = bh3.c(M0);
            if (M0 != null) {
                j2 = bh3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = dgc.h(i).f();
            r = rgc.r(f);
            bc0Var.q(f);
            imageReceiver.U(f, bc0Var, null);
            c = bh3.c(f);
            if (f != null) {
                j2 = bh3.f(f.emoji_status);
            }
        }
        try {
            r = yw3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = fg7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = fg7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = ae2.V(M02);
                era eraVar2 = this.h;
                int i4 = N0.participants_count;
                if (V) {
                    eraVar2.l(ue6.H(',', "Subscribers", i4), false);
                } else {
                    eraVar2.l(ue6.H(',', "Members", i4), false);
                }
            } else if (M02 != null && M02.participants_count > 0) {
                boolean V2 = ae2.V(M02);
                era eraVar3 = this.h;
                int i5 = M02.participants_count;
                if (V2) {
                    eraVar3.l(ue6.H(',', "Subscribers", i5), false);
                } else {
                    eraVar3.l(ue6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = ae2.t0(M02);
                boolean V3 = ae2.V(M02);
                era eraVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752280;
                    } else {
                        i3 = 2131752291;
                    }
                    eraVar4.l(ue6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748381;
                    } else {
                        i2 = 2131748384;
                    }
                    eraVar4.l(ue6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(ue6.M0(2131747540, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int v0;
        int v02;
        vf7 vf7Var;
        atb atbVar = this.a;
        if (i >= 14) {
            wf7 wf7Var = fg7.s1(dgc.t0).F3;
            if (wf7Var != null) {
                vf7Var = wf7Var.d(i);
            } else {
                vf7Var = null;
            }
            if (vf7Var != null) {
                int f = vf7Var.f();
                v0 = etb.v0(etb.p8[bc0.e(f)], atbVar);
                v02 = etb.v0(etb.q8[bc0.e(f)], atbVar);
            } else {
                long j = i;
                v0 = etb.v0(etb.p8[bc0.d(j)], atbVar);
                v02 = etb.v0(etb.q8[bc0.d(j)], atbVar);
            }
        } else {
            long j2 = i;
            v0 = etb.v0(etb.p8[bc0.d(j2)], atbVar);
            v02 = etb.v0(etb.q8[bc0.d(j2)], atbVar);
        }
        this.e.h(v0, v02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.B8));
        hashSet.add(Integer.valueOf(etb.n6));
        hashSet.add(Integer.valueOf(etb.qi));
        hashSet.add(Integer.valueOf(etb.h8));
    }

    public void b(int i, boolean z) {
        vf7 d;
        wf7 wf7Var = fg7.s1(this.b).G3;
        if (wf7Var == null) {
            d = null;
        } else {
            d = wf7Var.d(i);
        }
        c(d, z);
    }

    public final void c(vf7 vf7Var, boolean z) {
        boolean o;
        this.E = vf7Var;
        atb atbVar = this.a;
        if (atbVar != null) {
            o = atbVar.b();
        } else {
            o = etb.I.o();
        }
        bt1 bt1Var = this.f;
        era eraVar = this.h;
        tl tlVar = this.r;
        tl tlVar2 = this.s;
        tl tlVar3 = this.w;
        if (vf7Var != null) {
            int i = vf7Var.a;
            if (i != 0) {
                tlVar3.k(Integer.valueOf(i));
            } else {
                tlVar3.k(Integer.valueOf(r88.z0(vf7Var.c(o))));
            }
            tlVar2.k(Integer.valueOf(yn2.f(0.25f, vf7Var.m(etb.I.o()), -1)));
            tlVar.k(Integer.valueOf(yn2.f(0.25f, vf7Var.m(etb.I.o()), -1)));
            int f = yn2.f(0.5f, vf7Var.m(o), vf7Var.n(o));
            int i2 = etb.s8;
            if (!etb.c1(etb.v0(i2, atbVar))) {
                eraVar.setTextColor(f);
            } else {
                eraVar.setTextColor(etb.C(o, etb.v0(i2, atbVar), f, etb.v0(etb.h8, atbVar), f));
            }
            bt1Var.setTextColor(-1);
        } else {
            int i3 = etb.s8;
            if (gl.B(etb.v0(i3, atbVar)) > 0.8f) {
                tlVar3.k(Integer.valueOf(etb.v0(etb.n6, atbVar)));
            } else if (gl.B(etb.v0(i3, atbVar)) < 0.2f) {
                tlVar3.k(Integer.valueOf(etb.p1(0.5f, etb.v0(etb.A8, atbVar))));
            } else {
                tlVar3.k(Integer.valueOf(r88.z0(etb.v0(i3, atbVar))));
            }
            int i4 = etb.qi;
            tlVar2.k(Integer.valueOf(etb.v0(i4, atbVar)));
            tlVar.k(Integer.valueOf(etb.v0(i4, atbVar)));
            eraVar.setTextColor(etb.v0(etb.B8, atbVar));
            bt1Var.setTextColor(etb.v0(etb.A8, atbVar));
        }
        this.F = (byte) 0;
        this.x.c(vf7Var, z);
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
        atb atbVar = this.a;
        if (atbVar != null) {
            o = atbVar.b();
        } else {
            o = etb.I.o();
        }
        vf7 vf7Var = this.E;
        if (vf7Var != null) {
            int i3 = vf7Var.a;
            if (i3 != 0) {
                tlVar.k(Integer.valueOf(i3));
            } else {
                tlVar.k(Integer.valueOf(r88.z0(vf7Var.c(o))));
            }
        } else {
            int i4 = etb.s8;
            if (gl.B(etb.v0(i4, atbVar)) > 0.8f) {
                tlVar.k(Integer.valueOf(etb.v0(etb.n6, atbVar)));
            } else if (gl.B(etb.v0(i4, atbVar)) < 0.2f) {
                tlVar.k(Integer.valueOf(etb.p1(0.5f, etb.w0(null, etb.A8, false))));
            } else {
                tlVar.k(Integer.valueOf(r88.z0(etb.w0(null, i4, false))));
            }
        }
        vf7 vf7Var2 = this.E;
        tl tlVar2 = this.s;
        if (vf7Var2 != null) {
            int e = vf7Var2.e(1, atbVar);
            boolean o2 = this.E.o(o);
            vf7 vf7Var3 = this.E;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            tlVar2.k(Integer.valueOf(yn2.f(0.5f, e, vf7Var3.e(i, atbVar))));
        } else {
            tlVar2.k(Integer.valueOf(etb.v0(etb.qi, atbVar)));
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
        wva.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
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
        atb atbVar = this.a;
        if (atbVar != null) {
            o = atbVar.b();
        } else {
            o = etb.I.o();
        }
        vf7 vf7Var = this.E;
        if (vf7Var != null) {
            int h = vf7Var.h(o);
            boolean o2 = this.E.o(o);
            vf7 vf7Var2 = this.E;
            if (o2) {
                if (o) {
                    iArr = vf7Var2.h;
                } else {
                    iArr = vf7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = vf7Var2.j(o);
            }
            tlVar.k(Integer.valueOf(yn2.f(0.5f, h, j2)));
        } else {
            tlVar.k(Integer.valueOf(etb.v0(etb.qi, atbVar)));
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
        bt1 bt1Var;
        era eraVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        tl tlVar3 = this.w;
        if (tlVar3 != null && (tlVar = this.s) != null && (tlVar2 = this.r) != null && (bt1Var = this.f) != null && (eraVar = this.h) != null) {
            atb atbVar = this.a;
            try {
                if (atbVar != null) {
                    o = atbVar.b();
                } else {
                    o = etb.I.o();
                }
                vf7 vf7Var = this.E;
                if (vf7Var != null) {
                    int i = vf7Var.a;
                    if (i != 0) {
                        tlVar3.k(Integer.valueOf(i));
                    } else {
                        tlVar3.k(Integer.valueOf(r88.z0(vf7Var.c(o))));
                    }
                    tlVar2.k(Integer.valueOf(yn2.f(0.25f, this.E.m(etb.I.o()), -1)));
                    byte b = this.F;
                    if (b == 1) {
                        int e2 = this.E.e(1, atbVar);
                        boolean o2 = this.E.o(o);
                        vf7 vf7Var2 = this.E;
                        if (o2) {
                            e = vf7Var2.e(4, atbVar);
                        } else {
                            e = vf7Var2.e(2, atbVar);
                        }
                        tlVar.k(Integer.valueOf(yn2.f(0.5f, e2, e)));
                    } else {
                        vf7 vf7Var3 = this.E;
                        if (b == 2) {
                            int h = vf7Var3.h(o);
                            boolean o3 = this.E.o(o);
                            vf7 vf7Var4 = this.E;
                            if (o3) {
                                if (o) {
                                    iArr = vf7Var4.h;
                                } else {
                                    iArr = vf7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = vf7Var4.j(o);
                            }
                            tlVar.k(Integer.valueOf(yn2.f(0.5f, h, j)));
                        } else {
                            tlVar.k(Integer.valueOf(yn2.f(0.25f, vf7Var3.m(etb.I.o()), -1)));
                        }
                    }
                    int f = yn2.f(0.5f, this.E.m(o), this.E.n(o));
                    int i2 = etb.s8;
                    if (!etb.c1(etb.v0(i2, atbVar))) {
                        eraVar.setTextColor(f);
                    } else {
                        eraVar.setTextColor(etb.C(o, etb.v0(i2, atbVar), f, etb.v0(etb.h8, atbVar), f));
                    }
                    bt1Var.setTextColor(-1);
                } else {
                    int i3 = etb.s8;
                    if (gl.B(etb.v0(i3, atbVar)) > 0.8f) {
                        tlVar3.k(Integer.valueOf(etb.v0(etb.n6, atbVar)));
                    } else if (gl.B(etb.v0(i3, atbVar)) < 0.2f) {
                        tlVar3.k(Integer.valueOf(etb.p1(0.5f, etb.v0(etb.A8, atbVar))));
                    } else {
                        tlVar3.k(Integer.valueOf(r88.z0(etb.v0(i3, atbVar))));
                    }
                    int i4 = etb.qi;
                    tlVar.k(Integer.valueOf(etb.v0(i4, atbVar)));
                    tlVar2.k(Integer.valueOf(etb.v0(i4, atbVar)));
                    eraVar.setTextColor(etb.v0(etb.B8, atbVar));
                    bt1Var.setTextColor(etb.v0(etb.A8, atbVar));
                }
                invalidate();
            } catch (Exception e3) {
                zd4.g(e3, true);
            }
        }
    }
}
