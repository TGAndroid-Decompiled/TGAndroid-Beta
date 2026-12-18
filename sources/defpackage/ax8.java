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
public final class ax8 extends Drawable implements zv3, ifa {
    public final boolean H;
    public String I;
    public String J;
    public boolean K;
    public ug7 L;
    public double M;
    public int N;
    public final jfa O;
    public float P;
    public float Q;
    public oyb R;
    public wm2 S;
    public Drawable T;
    public ok4 U;
    public boolean V;
    public boolean W;
    public TLRPC.MessageMedia X;
    public int Y;
    public int Z;
    public final fo0 a;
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
    public y2c n;
    public y2c r;
    public y2c s;
    public y2c w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int d0 = 0;
    public int g0 = 255;

    public ax8(int i, ViewGroup viewGroup, f6c f6cVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.p0(cm.M(6.0f));
        this.c = i;
        this.H = z;
        this.y = new RadialProgress2(viewGroup, f6cVar);
        this.d = viewGroup;
        jfa jfaVar = new jfa(viewGroup);
        this.O = jfaVar;
        jfaVar.h = this;
        this.a = new fo0(180L, viewGroup, wo.a);
        this.h0 = bw3.q(i).k();
    }

    @Override
    public final void F(boolean z) {
        c();
    }

    @Override
    public final void S(String str) {
        c();
    }

    public final void a() {
        this.b.H();
        this.y.d();
    }

    public final void b(boolean z) {
        int i;
        int i2;
        y2c y2cVar = this.n;
        if (y2cVar != null) {
            if (z) {
                i2 = j6c.qc;
            } else {
                i2 = j6c.oe;
            }
            y2cVar.m(j6c.v0(null, i2, false));
        }
        this.x.setColor(1711276032);
        y2c y2cVar2 = this.w;
        if (y2cVar2 != null) {
            y2cVar2.m(-1);
        }
        oyb oybVar = this.R;
        if (oybVar != null) {
            if (z) {
                i = j6c.Ac;
            } else {
                i = j6c.bf;
            }
            oybVar.l = i;
        }
        boolean z2 = this.b0;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.a0) {
            radialProgress2.f(j6c.We, j6c.Xe, j6c.Ye, j6c.Ze);
            return;
        }
        jfa jfaVar = this.O;
        if (z) {
            int v0 = j6c.v0(null, j6c.hc, false);
            int v02 = j6c.v0(null, j6c.ic, false);
            int i3 = j6c.kc;
            jfaVar.f(v0, v02, j6c.v0(null, i3, false), j6c.v0(null, i3, false), j6c.v0(null, j6c.jc, false));
            radialProgress2.f(j6c.yc, j6c.zc, j6c.Ab, j6c.Bb);
            return;
        }
        radialProgress2.f(j6c.Te, j6c.Ue, j6c.fd, j6c.gd);
        int v03 = j6c.v0(null, j6c.fe, false);
        int v04 = j6c.v0(null, j6c.ge, false);
        int i4 = j6c.ie;
        jfaVar.f(v03, v04, j6c.v0(null, i4, false), j6c.v0(null, i4, false), j6c.v0(null, j6c.he, false));
    }

    public final void c() {
        ok4 ok4Var = this.U;
        if (ok4Var != null) {
            ok4Var.a();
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
        int M = width - cm.M(f);
        if (this.d0 != M || z) {
            this.d0 = M;
            String str = this.e;
            if (str != null) {
                y2c y2cVar = this.n;
                if (y2cVar == null) {
                    y2cVar = new y2c(str, 15.0f, cm.o());
                    this.n = y2cVar;
                }
                y2cVar.p(TextUtils.ellipsize(this.e, y2cVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                y2c y2cVar2 = this.r;
                if (y2cVar2 == null) {
                    y2cVar2 = new y2c(str2, 14.0f, null);
                    this.r = y2cVar2;
                }
                y2cVar2.p(TextUtils.ellipsize(this.f, y2cVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                y2c y2cVar3 = this.s;
                if (y2cVar3 == null) {
                    y2cVar3 = new y2c(str3, 12.0f, null);
                    this.s = y2cVar3;
                }
                y2cVar3.p(TextUtils.ellipsize(this.h, y2cVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.K && this.w == null) {
                this.w = new y2c(cm.h0(this.N, true, false), 12.0f, null);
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
                    int x = (int) fr1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                    int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - i83.k.getInterpolation(imageReceiver.l1)) * cm.M(16.0f)));
                    this.T.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                    this.T.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                    this.T.draw(canvas);
                }
                radialProgress2.o(bounds.centerX() - cm.M(22.0f), bounds.centerY() - cm.M(22.0f), cm.M(22.0f) + bounds.centerX(), cm.M(22.0f) + bounds.centerY());
                if (this.K && this.w != null) {
                    canvas.drawRoundRect(cm.M(6.0f) + bounds.left, cm.M(6.0f) + bounds.top, bounds.left + this.w.c + cm.M(18.0f), cm.M(23.0f) + bounds.top, cm.M(8.5f), cm.M(8.5f), this.x);
                    this.w.e(canvas, cm.M(12.0f) + bounds.left, cm.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z2 = this.H;
                if (z2) {
                    M = 0;
                } else {
                    M = cm.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z2) {
                    M2 = 0;
                } else {
                    M2 = cm.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.b0) {
                    i2 = cm.M(3.0f);
                }
                y2c y2cVar = this.n;
                if (y2cVar != null) {
                    y2cVar.e(canvas, cm.M(56.0f) + i5, cm.M(15.0f) + i7 + i2);
                }
                if (this.b0) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, cm.M(56.0f) + i5, cm.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, cm.M(56.0f) + i5, cm.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        jfa jfaVar = this.O;
                        jfaVar.t = f;
                        jfaVar.h(wz8.C(56.0f, i5, bounds.right), cm.M(30.0f));
                        canvas.save();
                        float M3 = cm.M(45.0f) + i5;
                        this.P = M3;
                        float M4 = cm.M(21.0f) + i7 + i2;
                        this.Q = M4;
                        canvas.translate(M3, M4);
                        jfaVar.b(canvas);
                        canvas.restore();
                    }
                }
                y2c y2cVar2 = this.s;
                if (y2cVar2 != null) {
                    float M5 = cm.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.b0) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    y2cVar2.e(canvas, M5, cm.M(i + 34) + i9);
                }
                int M6 = cm.M(2.0f) + i5;
                this.e0 = M6;
                int M7 = cm.M(5.0f) + i7;
                this.f0 = M7;
                radialProgress2.o(M6, M7, cm.M(44.0f) + cm.M(2.0f) + i5, cm.M(44.0f) + cm.M(5.0f) + i7);
            }
            if (!this.c0) {
                ug7 ug7Var = this.L;
                if (ug7Var != null && ug7Var.s4()) {
                    if (py5.z().t(this.J) == null) {
                        radialProgress2.n(true, 1.0f);
                        if (this.b0) {
                            m(6, true);
                        } else {
                            l(6);
                        }
                    }
                } else {
                    ok4 ok4Var = this.U;
                    if (ok4Var != null && ok4Var.g) {
                        if (this.b0) {
                            m(3, true);
                        } else {
                            l(3);
                        }
                    } else if (this.b0) {
                        if (ok4Var != null && ok4Var.f) {
                            i3 = 4;
                        }
                        m(i3, true);
                    } else {
                        l(f());
                    }
                }
                if (this.b0) {
                    l(f());
                }
                radialProgress2.draw(canvas);
            }
        }
    }

    @Override
    public final void e(float f) {
        if (j()) {
            MediaController.x().f0(MediaController.x().y0, f);
            p(true);
        }
    }

    public final int f() {
        boolean z = this.b0;
        if (z && this.a.f) {
            return !MediaController.x().G();
        }
        if (!this.K && !z) {
            if (this.a0) {
                ok4 ok4Var = this.U;
                if (ok4Var != null && ok4Var.f) {
                    return 5;
                }
                return 2;
            }
            return 4;
        }
        return 0;
    }

    @Override
    public final void g(float f) {
        if (j()) {
            ug7 ug7Var = MediaController.x().y0;
            ug7Var.b0 = f;
            ug7Var.i0 = (int) (ug7Var.M0() * f);
            p(true);
        }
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

    public final int h(int i) {
        int i2;
        if (this.b0) {
            return cm.M(63.0f);
        }
        if (this.a0) {
            return cm.M(56.0f);
        }
        int i3 = this.Y;
        if (i3 == 0) {
            return cm.M(100.0f);
        }
        int round = Math.round((i / i3) * this.Z);
        if (this.H) {
            i2 = (i << 2) / 5;
        } else {
            i2 = (i * 5) / 4;
        }
        return Math.min(round, i2);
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
        ok4 ok4Var = this.U;
        if (ok4Var != null) {
            ok4Var.a();
        }
        int i = 3;
        int i2 = (min > 1.0f ? 1 : (min == 1.0f ? 0 : -1));
        if (this.b0) {
            if (i2 >= 0) {
                i = 4;
            }
            m(i, true);
        } else {
            if (i2 >= 0) {
                i = f();
            }
            l(i);
        }
        this.d.invalidate();
    }

    public final boolean j() {
        if (this.b0 && MediaController.x().H(this.L) && MediaController.x().y0 != null && MediaController.x().y0.m0 == this.H) {
            return true;
        }
        return false;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.b0 || this.j0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = cm.M(36.0f);
            int M2 = cm.M(27.0f);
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
                ok4 ok4Var = this.U;
                if (ok4Var != null) {
                    TLRPC.Document document = ok4Var.b;
                    int i4 = ok4Var.a;
                    if (ok4Var.g) {
                        kj4.H(i4).g(document);
                        ok4Var.a();
                    } else if (!ok4Var.f) {
                        kj4.H(i4).Z(document, ok4Var.d, 2, 0);
                        ok4Var.a();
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

    public final void l(int i) {
        if (this.i0 != i) {
            this.i0 = i;
            this.y.setIcon(i, true, true);
        }
    }

    public final void m(int i, boolean z) {
        if (this.j0 != i) {
            this.j0 = i;
            this.y.j(i, true, z);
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
        ok4 ok4Var = this.U;
        if (ok4Var != null) {
            ok4Var.a();
        }
        int i = 3;
        int i2 = (min > 1.0f ? 1 : (min == 1.0f ? 0 : -1));
        if (this.b0) {
            if (i2 >= 0) {
                i = 4;
            }
            m(i, true);
        } else {
            if (i2 >= 0) {
                i = f();
            }
            l(i);
        }
        this.d.invalidate();
    }

    public final void o(defpackage.ug7 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, defpackage.ug7 r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ax8.o(ug7, org.telegram.tgnet.TLRPC$MessageMedia, ug7, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.b0 && this.L != null) {
            ug7 ug7Var = MediaController.x().y0;
            boolean j = j();
            this.a.a(j, z);
            if (ug7Var != null && j) {
                i = ug7Var.i0;
                jfa jfaVar = this.O;
                if (!jfaVar.e) {
                    jfaVar.g(ug7Var.b0);
                    jfaVar.q = ug7Var.g0;
                }
                jfaVar.i(ug7Var);
            } else {
                i = 0;
            }
            if (this.k0 != i) {
                this.k0 = i;
                this.h = cm.l0(i, (int) this.M);
                d(true);
                this.d.invalidate();
            }
        }
    }

    @Override
    public final void setAlpha(int i) {
        this.g0 = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
