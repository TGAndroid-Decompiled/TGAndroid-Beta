package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class nx8 extends Drawable implements ex3, zfa {
    public final boolean H;
    public String I;
    public String J;
    public boolean K;
    public qh7 L;
    public double M;
    public int N;
    public final aga O;
    public float P;
    public float Q;
    public jzb R;
    public xn2 S;
    public Drawable T;
    public ql4 U;
    public boolean V;
    public boolean W;
    public TLRPC.MessageMedia X;
    public int Y;
    public int Z;
    public final ep0 a;
    public boolean a0;
    public final ImageReceiver b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public final ViewGroup d;
    public String e;
    public int e0;
    public String f;
    public int f0;
    public String h;
    public final int h0;
    public int i0;
    public byte j0;
    public int k0;
    public t3c n;
    public t3c r;
    public t3c s;
    public t3c w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int d0 = 0;
    public int g0 = 255;

    public nx8(int i, ViewGroup viewGroup, z6c z6cVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.p0(cn.M(6.0f));
        this.c = i;
        this.H = z;
        this.y = new RadialProgress2(viewGroup, z6cVar);
        this.d = viewGroup;
        aga agaVar = new aga(viewGroup);
        this.O = agaVar;
        agaVar.h = this;
        this.a = new ep0(180L, viewGroup, wp.a);
        this.h0 = gx3.q(i).k();
    }

    @Override
    public final void G(boolean z) {
        c();
    }

    @Override
    public final void G0(float f) {
        if (g()) {
            qh7 qh7Var = MediaController.x().y0;
            qh7Var.b0 = f;
            qh7Var.i0 = (int) (qh7Var.P0() * f);
            m(true);
        }
    }

    @Override
    public final void S(String str) {
        c();
    }

    @Override
    public final void Y(float f) {
        if (g()) {
            MediaController.x().f0(MediaController.x().y0, f);
            m(true);
        }
    }

    public final void a() {
        this.b.H();
        this.y.d();
    }

    public final void b(boolean z) {
        int i;
        int i2;
        t3c t3cVar = this.n;
        if (t3cVar != null) {
            if (z) {
                i2 = d7c.qc;
            } else {
                i2 = d7c.oe;
            }
            t3cVar.m(d7c.v0(null, i2, false));
        }
        this.x.setColor(1711276032);
        t3c t3cVar2 = this.w;
        if (t3cVar2 != null) {
            t3cVar2.m(-1);
        }
        jzb jzbVar = this.R;
        if (jzbVar != null) {
            if (z) {
                i = d7c.Ac;
            } else {
                i = d7c.bf;
            }
            jzbVar.l = i;
        }
        boolean z2 = this.b0;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.a0) {
            radialProgress2.f(d7c.We, d7c.Xe, d7c.Ye, d7c.Ze);
            return;
        }
        aga agaVar = this.O;
        if (z) {
            int v0 = d7c.v0(null, d7c.hc, false);
            int v02 = d7c.v0(null, d7c.ic, false);
            int i3 = d7c.kc;
            agaVar.f(v0, v02, d7c.v0(null, i3, false), d7c.v0(null, i3, false), d7c.v0(null, d7c.jc, false));
            radialProgress2.f(d7c.yc, d7c.zc, d7c.Ab, d7c.Bb);
            return;
        }
        radialProgress2.f(d7c.Te, d7c.Ue, d7c.fd, d7c.gd);
        int v03 = d7c.v0(null, d7c.fe, false);
        int v04 = d7c.v0(null, d7c.ge, false);
        int i4 = d7c.ie;
        agaVar.f(v03, v04, d7c.v0(null, i4, false), d7c.v0(null, i4, false), d7c.v0(null, d7c.he, false));
    }

    public final void c() {
        ql4 ql4Var = this.U;
        if (ql4Var != null) {
            ql4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        float f;
        int width = getBounds().width();
        if (this.H) {
            f = 64.0f;
        } else {
            f = 72.0f;
        }
        int M = width - cn.M(f);
        if (this.d0 != M || z) {
            this.d0 = M;
            String str = this.e;
            if (str != null) {
                t3c t3cVar = this.n;
                if (t3cVar == null) {
                    t3cVar = new t3c(str, 15.0f, cn.o());
                    this.n = t3cVar;
                }
                t3cVar.p(TextUtils.ellipsize(this.e, t3cVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                t3c t3cVar2 = this.r;
                if (t3cVar2 == null) {
                    t3cVar2 = new t3c(str2, 14.0f, null);
                    this.r = t3cVar2;
                }
                t3cVar2.p(TextUtils.ellipsize(this.f, t3cVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                t3c t3cVar3 = this.s;
                if (t3cVar3 == null) {
                    t3cVar3 = new t3c(str3, 12.0f, null);
                    this.s = t3cVar3;
                }
                t3cVar3.p(TextUtils.ellipsize(this.h, t3cVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.K && this.w == null) {
                this.w = new t3c(cn.h0(this.N, true, false), 12.0f, null);
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        int M;
        int M2;
        int i;
        Drawable drawable;
        Rect bounds = getBounds();
        if (this.g0 != 0 && !bounds.isEmpty()) {
            int i2 = 0;
            d(false);
            boolean z = this.a0;
            int i3 = 2;
            RadialProgress2 radialProgress2 = this.y;
            if (!z && !this.b0) {
                ImageReceiver imageReceiver = this.b;
                imageReceiver.setAlpha(this.g0 / 255.0f);
                imageReceiver.i0(bounds);
                imageReceiver.g(canvas);
                if (this.c0 && (drawable = this.T) != null) {
                    int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                    int intrinsicHeight = (int) (this.T.getIntrinsicHeight() * 0.8f);
                    int x = (int) bs1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                    int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - k93.k.getInterpolation(imageReceiver.l1)) * cn.M(16.0f)));
                    this.T.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                    this.T.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                    this.T.draw(canvas);
                }
                radialProgress2.o(bounds.centerX() - cn.M(22.0f), bounds.centerY() - cn.M(22.0f), cn.M(22.0f) + bounds.centerX(), cn.M(22.0f) + bounds.centerY());
                if (this.K && this.w != null) {
                    canvas.drawRoundRect(cn.M(6.0f) + bounds.left, cn.M(6.0f) + bounds.top, bounds.left + this.w.c + cn.M(18.0f), cn.M(23.0f) + bounds.top, cn.M(8.5f), cn.M(8.5f), this.x);
                    this.w.e(canvas, cn.M(12.0f) + bounds.left, cn.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z2 = this.H;
                if (z2) {
                    M = 0;
                } else {
                    M = cn.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z2) {
                    M2 = 0;
                } else {
                    M2 = cn.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.b0) {
                    i2 = cn.M(3.0f);
                }
                t3c t3cVar = this.n;
                if (t3cVar != null) {
                    t3cVar.e(canvas, cn.M(56.0f) + i5, cn.M(15.0f) + i7 + i2);
                }
                if (this.b0) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, cn.M(56.0f) + i5, cn.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, cn.M(56.0f) + i5, cn.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        aga agaVar = this.O;
                        agaVar.t = f;
                        agaVar.h(k09.C(56.0f, i5, bounds.right), cn.M(30.0f));
                        canvas.save();
                        float M3 = cn.M(45.0f) + i5;
                        this.P = M3;
                        float M4 = cn.M(21.0f) + i7 + i2;
                        this.Q = M4;
                        canvas.translate(M3, M4);
                        agaVar.b(canvas);
                        canvas.restore();
                    }
                }
                t3c t3cVar2 = this.s;
                if (t3cVar2 != null) {
                    float M5 = cn.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.b0) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    t3cVar2.e(canvas, M5, cn.M(i + 34) + i9);
                }
                int M6 = cn.M(2.0f) + i5;
                this.e0 = M6;
                int M7 = cn.M(5.0f) + i7;
                this.f0 = M7;
                radialProgress2.o(M6, M7, cn.M(44.0f) + cn.M(2.0f) + i5, cn.M(44.0f) + cn.M(5.0f) + i7);
            }
            if (!this.c0) {
                qh7 qh7Var = this.L;
                if (qh7Var != null && qh7Var.z4()) {
                    if (sz5.z().t(this.J) == null) {
                        radialProgress2.n(true, 1.0f);
                        if (this.b0) {
                            k(6, true);
                        } else {
                            j(6);
                        }
                    }
                } else {
                    ql4 ql4Var = this.U;
                    if (ql4Var != null && ql4Var.g) {
                        if (this.b0) {
                            k(3, true);
                        } else {
                            j(3);
                        }
                    } else if (this.b0) {
                        if (ql4Var != null && ql4Var.f) {
                            i3 = 4;
                        }
                        k(i3, true);
                    } else {
                        j(e());
                    }
                }
                if (this.b0) {
                    j(e());
                }
                radialProgress2.draw(canvas);
            }
        }
    }

    public final int e() {
        boolean z = this.b0;
        if (z && this.a.f) {
            return !MediaController.x().G();
        }
        if (!this.K && !z) {
            if (this.a0) {
                ql4 ql4Var = this.U;
                if (ql4Var != null && ql4Var.f) {
                    return 5;
                }
                return 2;
            }
            return 4;
        }
        return 0;
    }

    public final int f(int i) {
        int i2;
        if (this.b0) {
            return cn.M(63.0f);
        }
        if (this.a0) {
            return cn.M(56.0f);
        }
        int i3 = this.Y;
        if (i3 == 0) {
            return cn.M(100.0f);
        }
        int round = Math.round((i / i3) * this.Z);
        if (this.H) {
            i2 = (i << 2) / 5;
        } else {
            i2 = (i * 5) / 4;
        }
        return Math.min(round, i2);
    }

    public final boolean g() {
        if (this.b0 && MediaController.x().H(this.L) && MediaController.x().y0 != null && MediaController.x().y0.m0 == this.H) {
            return true;
        }
        return false;
    }

    @Override
    public final int getAlpha() {
        return this.g0;
    }

    @Override
    public final int getObserverTag() {
        return this.h0;
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    public final boolean h(float f, float f2, int i) {
        if (!this.b0 || this.j0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = cn.M(36.0f);
            int M2 = cn.M(27.0f);
            int i2 = this.e0 + M2;
            if (f >= i2 && f <= i2 + M) {
                int i3 = this.f0 + M2;
                if (f2 >= i3 && f2 <= i3 + M) {
                    this.V = true;
                    return true;
                }
            }
        }
        boolean z = this.V;
        if (z) {
            if (i == 1) {
                ql4 ql4Var = this.U;
                if (ql4Var != null) {
                    TLRPC.Document document = ql4Var.b;
                    int i4 = ql4Var.a;
                    if (ql4Var.g) {
                        mk4.I(i4).g(document);
                        ql4Var.a();
                    } else if (!ql4Var.f) {
                        mk4.I(i4).a0(document, ql4Var.d, 2, 0);
                        ql4Var.a();
                    }
                    c();
                }
                this.V = false;
                return true;
            } else if (i == 3) {
                this.V = false;
                return true;
            }
        }
        return z;
    }

    @Override
    public final void i(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.y.n(true, min);
        ql4 ql4Var = this.U;
        if (ql4Var != null) {
            ql4Var.a();
        }
        int i = 3;
        int i2 = (min > 1.0f ? 1 : (min == 1.0f ? 0 : -1));
        if (this.b0) {
            if (i2 >= 0) {
                i = 4;
            }
            k(i, true);
        } else {
            if (i2 >= 0) {
                i = e();
            }
            j(i);
        }
        this.d.invalidate();
    }

    public final void j(int i) {
        if (this.i0 != i) {
            this.i0 = i;
            this.y.setIcon(i, true, true);
        }
    }

    public final void k(int i, boolean z) {
        if (this.j0 != i) {
            this.j0 = i;
            this.y.j(i, true, z);
        }
    }

    public final void l(defpackage.qh7 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, defpackage.qh7 r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nx8.l(qh7, org.telegram.tgnet.TLRPC$MessageMedia, qh7, int, java.lang.String, boolean):void");
    }

    public final void m(boolean z) {
        int i;
        if (this.b0 && this.L != null) {
            qh7 qh7Var = MediaController.x().y0;
            boolean g = g();
            this.a.a(g, z);
            if (qh7Var != null && g) {
                i = qh7Var.i0;
                aga agaVar = this.O;
                if (!agaVar.e) {
                    agaVar.g(qh7Var.b0);
                    agaVar.q = qh7Var.g0;
                }
                agaVar.i(qh7Var);
            } else {
                i = 0;
            }
            if (this.k0 != i) {
                this.k0 = i;
                this.h = cn.l0(i, (int) this.M);
                d(true);
                this.d.invalidate();
            }
        }
    }

    @Override
    public final void n(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.y.n(true, min);
        ql4 ql4Var = this.U;
        if (ql4Var != null) {
            ql4Var.a();
        }
        int i = 3;
        int i2 = (min > 1.0f ? 1 : (min == 1.0f ? 0 : -1));
        if (this.b0) {
            if (i2 >= 0) {
                i = 4;
            }
            k(i, true);
        } else {
            if (i2 >= 0) {
                i = e();
            }
            j(i);
        }
        this.d.invalidate();
    }

    @Override
    public final void setAlpha(int i) {
        this.g0 = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
