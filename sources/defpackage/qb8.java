package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class qb8 extends FrameLayout implements bwb {
    public ai7 E;
    public byte F;
    public final RectF G;
    public final ewb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final zc0 e;
    public final ut1 f;
    public final kua h;
    public boolean n;
    public final nm r;
    public final nm s;
    public final nm w;
    public final afb x;
    public final fn y;

    public qb8(int i, long j, ewb ewbVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        zc0 zc0Var = new zc0((ewb) null);
        this.e = zc0Var;
        this.w = new nm(am.M(20.0f), 13, this, false);
        this.x = new afb(this);
        this.y = new fn(320L, this, r63.h);
        this.G = new RectF();
        this.b = i;
        this.a = ewbVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        ut1 ut1Var = new ut1((byte) 2, context, this);
        this.f = ut1Var;
        this.r = new nm(am.M(17.0f), ut1Var);
        this.s = new nm(am.M(24.0f), ut1Var);
        ut1Var.setLeftDrawableOutside(true);
        ut1Var.setRightDrawableOutside(true);
        ut1Var.setTextColor(-1);
        ut1Var.setTextSize(20);
        ut1Var.setTypeface(am.o());
        ut1Var.setWidthWrapContent(true);
        addView(ut1Var, b1f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        kua kuaVar = new kua(context);
        this.h = kuaVar;
        kuaVar.setTextSize(14);
        kuaVar.setTextColor(-2130706433);
        kuaVar.setGravity(1);
        addView(kuaVar, b1f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(am.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                r = "";
            } else {
                r = M0.title;
            }
            zc0Var.p(M0);
            imageReceiver.U(M0, zc0Var, null);
            c = fi3.c(M0);
            if (M0 != null) {
                j2 = fi3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = djc.h(i).f();
            r = rjc.r(f);
            zc0Var.q(f);
            imageReceiver.U(f, zc0Var, null);
            c = fi3.c(f);
            if (f != null) {
                j2 = fi3.f(f.emoji_status);
            }
        }
        try {
            r = ay3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = li7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = li7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = ve2.V(M02);
                kua kuaVar2 = this.h;
                int i4 = N0.participants_count;
                if (V) {
                    kuaVar2.l(jh6.H(',', "Subscribers", i4), false);
                } else {
                    kuaVar2.l(jh6.H(',', "Members", i4), false);
                }
            } else if (M02 != null && M02.participants_count > 0) {
                boolean V2 = ve2.V(M02);
                kua kuaVar3 = this.h;
                int i5 = M02.participants_count;
                if (V2) {
                    kuaVar3.l(jh6.H(',', "Subscribers", i5), false);
                } else {
                    kuaVar3.l(jh6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = ve2.t0(M02);
                boolean V3 = ve2.V(M02);
                kua kuaVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752282;
                    } else {
                        i3 = 2131752293;
                    }
                    kuaVar4.l(jh6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748365;
                    } else {
                        i2 = 2131748368;
                    }
                    kuaVar4.l(jh6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(jh6.M0(2131747484, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int w0;
        int w02;
        ai7 ai7Var;
        ewb ewbVar = this.a;
        if (i >= 14) {
            bi7 bi7Var = li7.s1(djc.t0).H3;
            if (bi7Var != null) {
                ai7Var = bi7Var.d(i);
            } else {
                ai7Var = null;
            }
            if (ai7Var != null) {
                int f = ai7Var.f();
                w0 = jwb.w0(jwb.p8[zc0.e(f)], ewbVar);
                w02 = jwb.w0(jwb.q8[zc0.e(f)], ewbVar);
            } else {
                long j = i;
                w0 = jwb.w0(jwb.p8[zc0.d(j)], ewbVar);
                w02 = jwb.w0(jwb.q8[zc0.d(j)], ewbVar);
            }
        } else {
            long j2 = i;
            w0 = jwb.w0(jwb.p8[zc0.d(j2)], ewbVar);
            w02 = jwb.w0(jwb.q8[zc0.d(j2)], ewbVar);
        }
        this.e.h(w0, w02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.B8));
        hashSet.add(Integer.valueOf(jwb.n6));
        hashSet.add(Integer.valueOf(jwb.oi));
        hashSet.add(Integer.valueOf(jwb.h8));
    }

    public void b(int i, boolean z) {
        ai7 d;
        bi7 bi7Var = li7.s1(this.b).I3;
        if (bi7Var == null) {
            d = null;
        } else {
            d = bi7Var.d(i);
        }
        c(d, z);
    }

    public final void c(ai7 ai7Var, boolean z) {
        boolean o;
        this.E = ai7Var;
        ewb ewbVar = this.a;
        if (ewbVar != null) {
            o = ewbVar.b();
        } else {
            o = jwb.I.o();
        }
        ut1 ut1Var = this.f;
        kua kuaVar = this.h;
        nm nmVar = this.r;
        nm nmVar2 = this.s;
        nm nmVar3 = this.w;
        if (ai7Var != null) {
            int i = ai7Var.a;
            if (i != 0) {
                nmVar3.k(Integer.valueOf(i));
            } else {
                nmVar3.k(Integer.valueOf(sb8.A0(ai7Var.c(o))));
            }
            nmVar2.k(Integer.valueOf(vo2.f(0.25f, ai7Var.m(jwb.I.o()), -1)));
            nmVar.k(Integer.valueOf(vo2.f(0.25f, ai7Var.m(jwb.I.o()), -1)));
            int f = vo2.f(0.5f, ai7Var.m(o), ai7Var.n(o));
            int i2 = jwb.s8;
            if (!jwb.e1(jwb.w0(i2, ewbVar))) {
                kuaVar.setTextColor(f);
            } else {
                kuaVar.setTextColor(jwb.C(o, jwb.w0(i2, ewbVar), f, jwb.w0(jwb.h8, ewbVar), f));
            }
            ut1Var.setTextColor(-1);
        } else {
            int i3 = jwb.s8;
            if (am.B(jwb.w0(i3, ewbVar)) > 0.8f) {
                nmVar3.k(Integer.valueOf(jwb.w0(jwb.n6, ewbVar)));
            } else if (am.B(jwb.w0(i3, ewbVar)) < 0.2f) {
                nmVar3.k(Integer.valueOf(jwb.r1(0.5f, jwb.w0(jwb.A8, ewbVar))));
            } else {
                nmVar3.k(Integer.valueOf(sb8.A0(jwb.w0(i3, ewbVar))));
            }
            int i4 = jwb.oi;
            nmVar2.k(Integer.valueOf(jwb.w0(i4, ewbVar)));
            nmVar.k(Integer.valueOf(jwb.w0(i4, ewbVar)));
            kuaVar.setTextColor(jwb.w0(jwb.B8, ewbVar));
            ut1Var.setTextColor(jwb.w0(jwb.A8, ewbVar));
        }
        this.F = (byte) 0;
        this.x.c(ai7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        boolean o;
        int i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        nm nmVar = this.w;
        if (i2 == 0) {
            nmVar.g(null, z2);
        } else {
            nmVar.j(j, z2);
        }
        ewb ewbVar = this.a;
        if (ewbVar != null) {
            o = ewbVar.b();
        } else {
            o = jwb.I.o();
        }
        ai7 ai7Var = this.E;
        if (ai7Var != null) {
            int i3 = ai7Var.a;
            if (i3 != 0) {
                nmVar.k(Integer.valueOf(i3));
            } else {
                nmVar.k(Integer.valueOf(sb8.A0(ai7Var.c(o))));
            }
        } else {
            int i4 = jwb.s8;
            if (am.B(jwb.w0(i4, ewbVar)) > 0.8f) {
                nmVar.k(Integer.valueOf(jwb.w0(jwb.n6, ewbVar)));
            } else if (am.B(jwb.w0(i4, ewbVar)) < 0.2f) {
                nmVar.k(Integer.valueOf(jwb.r1(0.5f, jwb.x0(null, jwb.A8, false))));
            } else {
                nmVar.k(Integer.valueOf(sb8.A0(jwb.x0(null, i4, false))));
            }
        }
        ai7 ai7Var2 = this.E;
        nm nmVar2 = this.s;
        if (ai7Var2 != null) {
            int e = ai7Var2.e(1, ewbVar);
            boolean o2 = this.E.o(o);
            ai7 ai7Var3 = this.E;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            nmVar2.k(Integer.valueOf(vo2.f(0.5f, e, ai7Var3.e(i, ewbVar))));
        } else {
            nmVar2.k(Integer.valueOf(jwb.w0(jwb.oi, ewbVar)));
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
        rectF.set((getWidth() - am.M(86.0f)) / 2.0f, getHeight() - am.M(168.0f), (am.M(86.0f) + width) / 2.0f, getHeight() - am.M(82.0f));
        bza.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int M = am.M(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width2 = (rectF.width() / 2.0f) + am.M(4.0f);
        if (this.n) {
            f2 = 22.0f;
        } else {
            f2 = 58.0f;
        }
        float M2 = am.M(f2);
        canvas.drawRoundRect(rectF.centerX() - width2, rectF.centerY() - width2, rectF.centerX() + width2, rectF.centerY() + width2, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        boolean o;
        int j2;
        int[] iArr;
        nm nmVar = this.s;
        nmVar.j(j, z2);
        nmVar.m(z, z2);
        ewb ewbVar = this.a;
        if (ewbVar != null) {
            o = ewbVar.b();
        } else {
            o = jwb.I.o();
        }
        ai7 ai7Var = this.E;
        if (ai7Var != null) {
            int h = ai7Var.h(o);
            boolean o2 = this.E.o(o);
            ai7 ai7Var2 = this.E;
            if (o2) {
                if (o) {
                    iArr = ai7Var2.h;
                } else {
                    iArr = ai7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = ai7Var2.j(o);
            }
            nmVar.k(Integer.valueOf(vo2.f(0.5f, h, j2)));
        } else {
            nmVar.k(Integer.valueOf(jwb.w0(jwb.oi, ewbVar)));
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
        nm nmVar;
        nm nmVar2;
        ut1 ut1Var;
        kua kuaVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        nm nmVar3 = this.w;
        if (nmVar3 != null && (nmVar = this.s) != null && (nmVar2 = this.r) != null && (ut1Var = this.f) != null && (kuaVar = this.h) != null) {
            ewb ewbVar = this.a;
            try {
                if (ewbVar != null) {
                    o = ewbVar.b();
                } else {
                    o = jwb.I.o();
                }
                ai7 ai7Var = this.E;
                if (ai7Var != null) {
                    int i = ai7Var.a;
                    if (i != 0) {
                        nmVar3.k(Integer.valueOf(i));
                    } else {
                        nmVar3.k(Integer.valueOf(sb8.A0(ai7Var.c(o))));
                    }
                    nmVar2.k(Integer.valueOf(vo2.f(0.25f, this.E.m(jwb.I.o()), -1)));
                    byte b = this.F;
                    if (b == 1) {
                        int e2 = this.E.e(1, ewbVar);
                        boolean o2 = this.E.o(o);
                        ai7 ai7Var2 = this.E;
                        if (o2) {
                            e = ai7Var2.e(4, ewbVar);
                        } else {
                            e = ai7Var2.e(2, ewbVar);
                        }
                        nmVar.k(Integer.valueOf(vo2.f(0.5f, e2, e)));
                    } else {
                        ai7 ai7Var3 = this.E;
                        if (b == 2) {
                            int h = ai7Var3.h(o);
                            boolean o3 = this.E.o(o);
                            ai7 ai7Var4 = this.E;
                            if (o3) {
                                if (o) {
                                    iArr = ai7Var4.h;
                                } else {
                                    iArr = ai7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = ai7Var4.j(o);
                            }
                            nmVar.k(Integer.valueOf(vo2.f(0.5f, h, j)));
                        } else {
                            nmVar.k(Integer.valueOf(vo2.f(0.25f, ai7Var3.m(jwb.I.o()), -1)));
                        }
                    }
                    int f = vo2.f(0.5f, this.E.m(o), this.E.n(o));
                    int i2 = jwb.s8;
                    if (!jwb.e1(jwb.w0(i2, ewbVar))) {
                        kuaVar.setTextColor(f);
                    } else {
                        kuaVar.setTextColor(jwb.C(o, jwb.w0(i2, ewbVar), f, jwb.w0(jwb.h8, ewbVar), f));
                    }
                    ut1Var.setTextColor(-1);
                } else {
                    int i3 = jwb.s8;
                    if (am.B(jwb.w0(i3, ewbVar)) > 0.8f) {
                        nmVar3.k(Integer.valueOf(jwb.w0(jwb.n6, ewbVar)));
                    } else if (am.B(jwb.w0(i3, ewbVar)) < 0.2f) {
                        nmVar3.k(Integer.valueOf(jwb.r1(0.5f, jwb.w0(jwb.A8, ewbVar))));
                    } else {
                        nmVar3.k(Integer.valueOf(sb8.A0(jwb.w0(i3, ewbVar))));
                    }
                    int i4 = jwb.oi;
                    nmVar.k(Integer.valueOf(jwb.w0(i4, ewbVar)));
                    nmVar2.k(Integer.valueOf(jwb.w0(i4, ewbVar)));
                    kuaVar.setTextColor(jwb.w0(jwb.B8, ewbVar));
                    ut1Var.setTextColor(jwb.w0(jwb.A8, ewbVar));
                }
                invalidate();
            } catch (Exception e3) {
                lf4.g(e3, true);
            }
        }
    }
}
