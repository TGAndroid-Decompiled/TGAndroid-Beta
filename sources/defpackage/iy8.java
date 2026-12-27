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
public final class iy8 extends Drawable implements ax3, rga {
    public final boolean H;
    public String I;
    public String J;
    public boolean K;
    public vh7 L;
    public double M;
    public int N;
    public final sga O;
    public float P;
    public float Q;
    public j0c R;
    public rn2 S;
    public Drawable T;
    public ll4 U;
    public boolean V;
    public boolean W;
    public TLRPC.MessageMedia X;
    public int Y;
    public int Z;
    public final bp0 a;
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
    public eod n;
    public eod r;
    public eod s;
    public eod w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int d0 = 0;
    public int g0 = 255;

    public iy8(int i, ViewGroup viewGroup, krd krdVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.p0(an.M(6.0f));
        this.c = i;
        this.H = z;
        this.y = new RadialProgress2(viewGroup, krdVar);
        this.d = viewGroup;
        sga sgaVar = new sga(viewGroup);
        this.O = sgaVar;
        sgaVar.h = this;
        this.a = new bp0(180L, viewGroup, up.a);
        this.h0 = cx3.q(i).k();
    }

    @Override
    public final void F(boolean z) {
        c();
    }

    @Override
    public final void H0(float f) {
        if (g()) {
            vh7 vh7Var = MediaController.x().y0;
            vh7Var.b0 = f;
            vh7Var.i0 = (int) (vh7Var.P0() * f);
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
        eod eodVar = this.n;
        if (eodVar != null) {
            if (z) {
                i2 = ord.qc;
            } else {
                i2 = ord.oe;
            }
            eodVar.m(ord.v0(null, i2, false));
        }
        this.x.setColor(1711276032);
        eod eodVar2 = this.w;
        if (eodVar2 != null) {
            eodVar2.m(-1);
        }
        j0c j0cVar = this.R;
        if (j0cVar != null) {
            if (z) {
                i = ord.Ac;
            } else {
                i = ord.bf;
            }
            j0cVar.l = i;
        }
        boolean z2 = this.b0;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.a0) {
            radialProgress2.f(ord.We, ord.Xe, ord.Ye, ord.Ze);
            return;
        }
        sga sgaVar = this.O;
        if (z) {
            int v0 = ord.v0(null, ord.hc, false);
            int v02 = ord.v0(null, ord.ic, false);
            int i3 = ord.kc;
            sgaVar.f(v0, v02, ord.v0(null, i3, false), ord.v0(null, i3, false), ord.v0(null, ord.jc, false));
            radialProgress2.f(ord.yc, ord.zc, ord.Ab, ord.Bb);
            return;
        }
        radialProgress2.f(ord.Te, ord.Ue, ord.fd, ord.gd);
        int v03 = ord.v0(null, ord.fe, false);
        int v04 = ord.v0(null, ord.ge, false);
        int i4 = ord.ie;
        sgaVar.f(v03, v04, ord.v0(null, i4, false), ord.v0(null, i4, false), ord.v0(null, ord.he, false));
    }

    public final void c() {
        ll4 ll4Var = this.U;
        if (ll4Var != null) {
            ll4Var.a();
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
        int M = width - an.M(f);
        if (this.d0 != M || z) {
            this.d0 = M;
            String str = this.e;
            if (str != null) {
                eod eodVar = this.n;
                if (eodVar == null) {
                    eodVar = new eod(str, 15.0f, an.o());
                    this.n = eodVar;
                }
                eodVar.p(TextUtils.ellipsize(this.e, eodVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                eod eodVar2 = this.r;
                if (eodVar2 == null) {
                    eodVar2 = new eod(str2, 14.0f, null);
                    this.r = eodVar2;
                }
                eodVar2.p(TextUtils.ellipsize(this.f, eodVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                eod eodVar3 = this.s;
                if (eodVar3 == null) {
                    eodVar3 = new eod(str3, 12.0f, null);
                    this.s = eodVar3;
                }
                eodVar3.p(TextUtils.ellipsize(this.h, eodVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.K && this.w == null) {
                this.w = new eod(an.h0(this.N, true, false), 12.0f, null);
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
                    int x = (int) xr1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                    int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - d93.k.getInterpolation(imageReceiver.l1)) * an.M(16.0f)));
                    this.T.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                    this.T.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                    this.T.draw(canvas);
                }
                radialProgress2.o(bounds.centerX() - an.M(22.0f), bounds.centerY() - an.M(22.0f), an.M(22.0f) + bounds.centerX(), an.M(22.0f) + bounds.centerY());
                if (this.K && this.w != null) {
                    canvas.drawRoundRect(an.M(6.0f) + bounds.left, an.M(6.0f) + bounds.top, bounds.left + this.w.c + an.M(18.0f), an.M(23.0f) + bounds.top, an.M(8.5f), an.M(8.5f), this.x);
                    this.w.e(canvas, an.M(12.0f) + bounds.left, an.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z2 = this.H;
                if (z2) {
                    M = 0;
                } else {
                    M = an.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z2) {
                    M2 = 0;
                } else {
                    M2 = an.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.b0) {
                    i2 = an.M(3.0f);
                }
                eod eodVar = this.n;
                if (eodVar != null) {
                    eodVar.e(canvas, an.M(56.0f) + i5, an.M(15.0f) + i7 + i2);
                }
                if (this.b0) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, an.M(56.0f) + i5, an.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, an.M(56.0f) + i5, an.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        sga sgaVar = this.O;
                        sgaVar.t = f;
                        sgaVar.h(g19.C(56.0f, i5, bounds.right), an.M(30.0f));
                        canvas.save();
                        float M3 = an.M(45.0f) + i5;
                        this.P = M3;
                        float M4 = an.M(21.0f) + i7 + i2;
                        this.Q = M4;
                        canvas.translate(M3, M4);
                        sgaVar.b(canvas);
                        canvas.restore();
                    }
                }
                eod eodVar2 = this.s;
                if (eodVar2 != null) {
                    float M5 = an.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.b0) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    eodVar2.e(canvas, M5, an.M(i + 34) + i9);
                }
                int M6 = an.M(2.0f) + i5;
                this.e0 = M6;
                int M7 = an.M(5.0f) + i7;
                this.f0 = M7;
                radialProgress2.o(M6, M7, an.M(44.0f) + an.M(2.0f) + i5, an.M(44.0f) + an.M(5.0f) + i7);
            }
            if (!this.c0) {
                vh7 vh7Var = this.L;
                if (vh7Var != null && vh7Var.z4()) {
                    if (nz5.z().t(this.J) == null) {
                        radialProgress2.n(true, 1.0f);
                        if (this.b0) {
                            k(6, true);
                        } else {
                            j(6);
                        }
                    }
                } else {
                    ll4 ll4Var = this.U;
                    if (ll4Var != null && ll4Var.g) {
                        if (this.b0) {
                            k(3, true);
                        } else {
                            j(3);
                        }
                    } else if (this.b0) {
                        if (ll4Var != null && ll4Var.f) {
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
                ll4 ll4Var = this.U;
                if (ll4Var != null && ll4Var.f) {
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
            return an.M(63.0f);
        }
        if (this.a0) {
            return an.M(56.0f);
        }
        int i3 = this.Y;
        if (i3 == 0) {
            return an.M(100.0f);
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
            int M = an.M(36.0f);
            int M2 = an.M(27.0f);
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
                ll4 ll4Var = this.U;
                if (ll4Var != null) {
                    TLRPC.Document document = ll4Var.b;
                    int i4 = ll4Var.a;
                    if (ll4Var.g) {
                        hk4.I(i4).g(document);
                        ll4Var.a();
                    } else if (!ll4Var.f) {
                        hk4.I(i4).a0(document, ll4Var.d, 2, 0);
                        ll4Var.a();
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
        ll4 ll4Var = this.U;
        if (ll4Var != null) {
            ll4Var.a();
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

    public final void l(defpackage.vh7 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, java.lang.Object r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy8.l(vh7, org.telegram.tgnet.TLRPC$MessageMedia, java.lang.Object, int, java.lang.String, boolean):void");
    }

    public final void m(boolean z) {
        int i;
        if (this.b0 && this.L != null) {
            vh7 vh7Var = MediaController.x().y0;
            boolean g = g();
            this.a.a(g, z);
            if (vh7Var != null && g) {
                i = vh7Var.i0;
                sga sgaVar = this.O;
                if (!sgaVar.e) {
                    sgaVar.g(vh7Var.b0);
                    sgaVar.q = vh7Var.g0;
                }
                sgaVar.i(vh7Var);
            } else {
                i = 0;
            }
            if (this.k0 != i) {
                this.k0 = i;
                this.h = an.l0(i, (int) this.M);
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
        ll4 ll4Var = this.U;
        if (ll4Var != null) {
            ll4Var.a();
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
