package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class ak8 extends FrameLayout implements w6c {
    public sp7 H;
    public byte I;
    public final RectF J;
    public final z6c a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final le0 e;
    public final iv1 f;
    public final q4b h;
    public boolean n;
    public final pn r;
    public final pn s;
    public final pn w;
    public final jpb x;
    public final io y;

    public ak8(int i, long j, z6c z6cVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        le0 le0Var = new le0((z6c) null);
        this.e = le0Var;
        this.w = new pn(cn.M(20.0f), 13, this, false);
        this.x = new jpb(this);
        this.y = new io(320L, this, k93.h);
        this.J = new RectF();
        this.b = i;
        this.a = z6cVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        iv1 iv1Var = new iv1((byte) 2, context, this);
        this.f = iv1Var;
        this.r = new pn(cn.M(17.0f), iv1Var);
        this.s = new pn(cn.M(24.0f), iv1Var);
        iv1Var.setLeftDrawableOutside(true);
        iv1Var.setRightDrawableOutside(true);
        iv1Var.setTextColor(-1);
        iv1Var.setTextSize(20);
        iv1Var.setTypeface(cn.o());
        iv1Var.setWidthWrapContent(true);
        addView(iv1Var, eff.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        q4b q4bVar = new q4b(context);
        this.h = q4bVar;
        q4bVar.setTextSize(14);
        q4bVar.setTextColor(-2130706433);
        q4bVar.setGravity(1);
        addView(q4bVar, eff.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.p0(cn.M(96.0f));
        if (z) {
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                r = "";
            } else {
                r = O0.title;
            }
            le0Var.p(O0);
            imageReceiver.T(O0, le0Var, null);
            c = im3.c(O0);
            if (O0 != null) {
                j2 = im3.f(O0.emoji_status);
            }
        } else {
            TLRPC.User f = yuc.h(i).f();
            r = lvc.r(f);
            le0Var.q(f);
            imageReceiver.T(f, le0Var, null);
            c = im3.c(f);
            if (f != null) {
                j2 = im3.f(f.emoji_status);
            }
        }
        try {
            r = s24.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat O02 = cq7.w1(i).O0(Long.valueOf(j3));
            TLRPC.ChatFull P0 = cq7.w1(i).P0(j3);
            if (P0 != null && P0.participants_count > 0) {
                boolean V = fh2.V(O02);
                q4b q4bVar2 = this.h;
                int i4 = P0.participants_count;
                if (V) {
                    q4bVar2.l(uo6.H(',', "Subscribers", i4), false);
                } else {
                    q4bVar2.l(uo6.H(',', "Members", i4), false);
                }
            } else if (O02 != null && O02.participants_count > 0) {
                boolean V2 = fh2.V(O02);
                q4b q4bVar3 = this.h;
                int i5 = O02.participants_count;
                if (V2) {
                    q4bVar3.l(uo6.H(',', "Subscribers", i5), false);
                } else {
                    q4bVar3.l(uo6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = fh2.t0(O02);
                boolean V3 = fh2.V(O02);
                q4b q4bVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752247;
                    } else {
                        i3 = 2131752258;
                    }
                    q4bVar4.l(uo6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748277;
                    } else {
                        i2 = 2131748280;
                    }
                    q4bVar4.l(uo6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(uo6.M0(2131747391, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        sp7 sp7Var;
        z6c z6cVar = this.a;
        if (i >= 14) {
            tp7 tp7Var = cq7.w1(yuc.w0).K3;
            if (tp7Var != null) {
                sp7Var = tp7Var.d(i);
            } else {
                sp7Var = null;
            }
            if (sp7Var != null) {
                int f = sp7Var.f();
                u0 = d7c.u0(d7c.j8[le0.e(f)], z6cVar);
                u02 = d7c.u0(d7c.k8[le0.e(f)], z6cVar);
            } else {
                long j = i;
                u0 = d7c.u0(d7c.j8[le0.d(j)], z6cVar);
                u02 = d7c.u0(d7c.k8[le0.d(j)], z6cVar);
            }
        } else {
            long j2 = i;
            u0 = d7c.u0(d7c.j8[le0.d(j2)], z6cVar);
            u02 = d7c.u0(d7c.k8[le0.d(j2)], z6cVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.v8));
        hashSet.add(Integer.valueOf(d7c.h6));
        hashSet.add(Integer.valueOf(d7c.ii));
        hashSet.add(Integer.valueOf(d7c.b8));
    }

    public void b(int i, boolean z) {
        sp7 d;
        tp7 tp7Var = cq7.w1(this.b).L3;
        if (tp7Var == null) {
            d = null;
        } else {
            d = tp7Var.d(i);
        }
        c(d, z);
    }

    public final void c(sp7 sp7Var, boolean z) {
        boolean o;
        this.H = sp7Var;
        z6c z6cVar = this.a;
        if (z6cVar != null) {
            o = z6cVar.a();
        } else {
            o = d7c.I.o();
        }
        iv1 iv1Var = this.f;
        q4b q4bVar = this.h;
        pn pnVar = this.r;
        pn pnVar2 = this.s;
        pn pnVar3 = this.w;
        if (sp7Var != null) {
            int i = sp7Var.a;
            if (i != 0) {
                pnVar3.k(Integer.valueOf(i));
            } else {
                pnVar3.k(Integer.valueOf(ck8.H0(sp7Var.c(o))));
            }
            pnVar2.k(Integer.valueOf(mr2.f(0.25f, sp7Var.m(d7c.I.o()), -1)));
            pnVar.k(Integer.valueOf(mr2.f(0.25f, sp7Var.m(d7c.I.o()), -1)));
            int f = mr2.f(0.5f, sp7Var.m(o), sp7Var.n(o));
            int i2 = d7c.m8;
            if (!d7c.d1(d7c.u0(i2, z6cVar))) {
                q4bVar.setTextColor(f);
            } else {
                q4bVar.setTextColor(d7c.z(o, d7c.u0(i2, z6cVar), f, d7c.u0(d7c.b8, z6cVar), f));
            }
            iv1Var.setTextColor(-1);
        } else {
            int i3 = d7c.m8;
            if (cn.B(d7c.u0(i3, z6cVar)) > 0.8f) {
                pnVar3.k(Integer.valueOf(d7c.u0(d7c.h6, z6cVar)));
            } else if (cn.B(d7c.u0(i3, z6cVar)) < 0.2f) {
                pnVar3.k(Integer.valueOf(d7c.q1(0.5f, d7c.u0(d7c.u8, z6cVar))));
            } else {
                pnVar3.k(Integer.valueOf(ck8.H0(d7c.u0(i3, z6cVar))));
            }
            int i4 = d7c.ii;
            pnVar2.k(Integer.valueOf(d7c.u0(i4, z6cVar)));
            pnVar.k(Integer.valueOf(d7c.u0(i4, z6cVar)));
            q4bVar.setTextColor(d7c.u0(d7c.v8, z6cVar));
            iv1Var.setTextColor(d7c.u0(d7c.u8, z6cVar));
        }
        this.I = (byte) 0;
        this.x.c(sp7Var, z);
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
        z6c z6cVar = this.a;
        if (z6cVar != null) {
            o = z6cVar.a();
        } else {
            o = d7c.I.o();
        }
        sp7 sp7Var = this.H;
        if (sp7Var != null) {
            int i3 = sp7Var.a;
            if (i3 != 0) {
                pnVar.k(Integer.valueOf(i3));
            } else {
                pnVar.k(Integer.valueOf(ck8.H0(sp7Var.c(o))));
            }
        } else {
            int i4 = d7c.m8;
            if (cn.B(d7c.u0(i4, z6cVar)) > 0.8f) {
                pnVar.k(Integer.valueOf(d7c.u0(d7c.h6, z6cVar)));
            } else if (cn.B(d7c.u0(i4, z6cVar)) < 0.2f) {
                pnVar.k(Integer.valueOf(d7c.q1(0.5f, d7c.v0(null, d7c.u8, false))));
            } else {
                pnVar.k(Integer.valueOf(ck8.H0(d7c.v0(null, i4, false))));
            }
        }
        sp7 sp7Var2 = this.H;
        pn pnVar2 = this.s;
        if (sp7Var2 != null) {
            int e = sp7Var2.e(1, z6cVar);
            boolean o2 = this.H.o(o);
            sp7 sp7Var3 = this.H;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            pnVar2.k(Integer.valueOf(mr2.f(0.5f, e, sp7Var3.e(i, z6cVar))));
        } else {
            pnVar2.k(Integer.valueOf(d7c.u0(d7c.ii, z6cVar)));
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
        h9b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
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
        z6c z6cVar = this.a;
        if (z6cVar != null) {
            o = z6cVar.a();
        } else {
            o = d7c.I.o();
        }
        sp7 sp7Var = this.H;
        if (sp7Var != null) {
            int h = sp7Var.h(o);
            boolean o2 = this.H.o(o);
            sp7 sp7Var2 = this.H;
            if (o2) {
                if (o) {
                    iArr = sp7Var2.h;
                } else {
                    iArr = sp7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = sp7Var2.j(o);
            }
            pnVar.k(Integer.valueOf(mr2.f(0.5f, h, j2)));
        } else {
            pnVar.k(Integer.valueOf(d7c.u0(d7c.ii, z6cVar)));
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
        iv1 iv1Var;
        q4b q4bVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        pn pnVar3 = this.w;
        if (pnVar3 != null && (pnVar = this.s) != null && (pnVar2 = this.r) != null && (iv1Var = this.f) != null && (q4bVar = this.h) != null) {
            z6c z6cVar = this.a;
            try {
                if (z6cVar != null) {
                    o = z6cVar.a();
                } else {
                    o = d7c.I.o();
                }
                sp7 sp7Var = this.H;
                if (sp7Var != null) {
                    int i = sp7Var.a;
                    if (i != 0) {
                        pnVar3.k(Integer.valueOf(i));
                    } else {
                        pnVar3.k(Integer.valueOf(ck8.H0(sp7Var.c(o))));
                    }
                    pnVar2.k(Integer.valueOf(mr2.f(0.25f, this.H.m(d7c.I.o()), -1)));
                    byte b = this.I;
                    if (b == 1) {
                        int e2 = this.H.e(1, z6cVar);
                        boolean o2 = this.H.o(o);
                        sp7 sp7Var2 = this.H;
                        if (o2) {
                            e = sp7Var2.e(4, z6cVar);
                        } else {
                            e = sp7Var2.e(2, z6cVar);
                        }
                        pnVar.k(Integer.valueOf(mr2.f(0.5f, e2, e)));
                    } else {
                        sp7 sp7Var3 = this.H;
                        if (b == 2) {
                            int h = sp7Var3.h(o);
                            boolean o3 = this.H.o(o);
                            sp7 sp7Var4 = this.H;
                            if (o3) {
                                if (o) {
                                    iArr = sp7Var4.h;
                                } else {
                                    iArr = sp7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = sp7Var4.j(o);
                            }
                            pnVar.k(Integer.valueOf(mr2.f(0.5f, h, j)));
                        } else {
                            pnVar.k(Integer.valueOf(mr2.f(0.25f, sp7Var3.m(d7c.I.o()), -1)));
                        }
                    }
                    int f = mr2.f(0.5f, this.H.m(o), this.H.n(o));
                    int i2 = d7c.m8;
                    if (!d7c.d1(d7c.u0(i2, z6cVar))) {
                        q4bVar.setTextColor(f);
                    } else {
                        q4bVar.setTextColor(d7c.z(o, d7c.u0(i2, z6cVar), f, d7c.u0(d7c.b8, z6cVar), f));
                    }
                    iv1Var.setTextColor(-1);
                } else {
                    int i3 = d7c.m8;
                    if (cn.B(d7c.u0(i3, z6cVar)) > 0.8f) {
                        pnVar3.k(Integer.valueOf(d7c.u0(d7c.h6, z6cVar)));
                    } else if (cn.B(d7c.u0(i3, z6cVar)) < 0.2f) {
                        pnVar3.k(Integer.valueOf(d7c.q1(0.5f, d7c.u0(d7c.u8, z6cVar))));
                    } else {
                        pnVar3.k(Integer.valueOf(ck8.H0(d7c.u0(i3, z6cVar))));
                    }
                    int i4 = d7c.ii;
                    pnVar.k(Integer.valueOf(d7c.u0(i4, z6cVar)));
                    pnVar2.k(Integer.valueOf(d7c.u0(i4, z6cVar)));
                    q4bVar.setTextColor(d7c.u0(d7c.v8, z6cVar));
                    iv1Var.setTextColor(d7c.u0(d7c.u8, z6cVar));
                }
                invalidate();
            } catch (Exception e3) {
                rk4.g(e3, true);
            }
        }
    }
}
