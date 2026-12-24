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
public final class ny8 extends Drawable implements gx3, yga {
    public final boolean H;
    public String I;
    public String J;
    public boolean K;
    public fi7 L;
    public double M;
    public int N;
    public final zga O;
    public float P;
    public float Q;
    public q0c R;
    public zn2 S;
    public Drawable T;
    public sl4 U;
    public boolean V;
    public boolean W;
    public TLRPC.MessageMedia X;
    public int Y;
    public int Z;
    public final fp0 a;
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
    public z4c n;
    public z4c r;
    public z4c s;
    public z4c w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int d0 = 0;
    public int g0 = 255;

    public ny8(int i, ViewGroup viewGroup, h8c h8cVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.p0(cn.M(6.0f));
        this.c = i;
        this.H = z;
        this.y = new RadialProgress2(viewGroup, h8cVar);
        this.d = viewGroup;
        zga zgaVar = new zga(viewGroup);
        this.O = zgaVar;
        zgaVar.h = this;
        this.a = new fp0(180L, viewGroup, wp.a);
        this.h0 = ix3.q(i).k();
    }

    @Override
    public final void G(boolean z) {
        c();
    }

    @Override
    public final void H0(float f) {
        if (g()) {
            fi7 fi7Var = MediaController.x().y0;
            fi7Var.b0 = f;
            fi7Var.i0 = (int) (fi7Var.P0() * f);
            m(true);
        }
    }

    @Override
    public final void S(String str) {
        c();
    }

    @Override
    public final void Z(float f) {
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
        z4c z4cVar = this.n;
        if (z4cVar != null) {
            if (z) {
                i2 = l8c.qc;
            } else {
                i2 = l8c.oe;
            }
            z4cVar.m(l8c.v0(null, i2, false));
        }
        this.x.setColor(1711276032);
        z4c z4cVar2 = this.w;
        if (z4cVar2 != null) {
            z4cVar2.m(-1);
        }
        q0c q0cVar = this.R;
        if (q0cVar != null) {
            if (z) {
                i = l8c.Ac;
            } else {
                i = l8c.bf;
            }
            q0cVar.l = i;
        }
        boolean z2 = this.b0;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.a0) {
            radialProgress2.f(l8c.We, l8c.Xe, l8c.Ye, l8c.Ze);
            return;
        }
        zga zgaVar = this.O;
        if (z) {
            int v0 = l8c.v0(null, l8c.hc, false);
            int v02 = l8c.v0(null, l8c.ic, false);
            int i3 = l8c.kc;
            zgaVar.f(v0, v02, l8c.v0(null, i3, false), l8c.v0(null, i3, false), l8c.v0(null, l8c.jc, false));
            radialProgress2.f(l8c.yc, l8c.zc, l8c.Ab, l8c.Bb);
            return;
        }
        radialProgress2.f(l8c.Te, l8c.Ue, l8c.fd, l8c.gd);
        int v03 = l8c.v0(null, l8c.fe, false);
        int v04 = l8c.v0(null, l8c.ge, false);
        int i4 = l8c.ie;
        zgaVar.f(v03, v04, l8c.v0(null, i4, false), l8c.v0(null, i4, false), l8c.v0(null, l8c.he, false));
    }

    public final void c() {
        sl4 sl4Var = this.U;
        if (sl4Var != null) {
            sl4Var.a();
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
                z4c z4cVar = this.n;
                if (z4cVar == null) {
                    z4cVar = new z4c(str, 15.0f, cn.o());
                    this.n = z4cVar;
                }
                z4cVar.p(TextUtils.ellipsize(this.e, z4cVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                z4c z4cVar2 = this.r;
                if (z4cVar2 == null) {
                    z4cVar2 = new z4c(str2, 14.0f, null);
                    this.r = z4cVar2;
                }
                z4cVar2.p(TextUtils.ellipsize(this.f, z4cVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                z4c z4cVar3 = this.s;
                if (z4cVar3 == null) {
                    z4cVar3 = new z4c(str3, 12.0f, null);
                    this.s = z4cVar3;
                }
                z4cVar3.p(TextUtils.ellipsize(this.h, z4cVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.K && this.w == null) {
                this.w = new z4c(cn.h0(this.N, true, false), 12.0f, null);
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
                    int x = (int) ds1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                    int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - m93.k.getInterpolation(imageReceiver.l1)) * cn.M(16.0f)));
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
                z4c z4cVar = this.n;
                if (z4cVar != null) {
                    z4cVar.e(canvas, cn.M(56.0f) + i5, cn.M(15.0f) + i7 + i2);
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
                        zga zgaVar = this.O;
                        zgaVar.t = f;
                        zgaVar.h(j19.C(56.0f, i5, bounds.right), cn.M(30.0f));
                        canvas.save();
                        float M3 = cn.M(45.0f) + i5;
                        this.P = M3;
                        float M4 = cn.M(21.0f) + i7 + i2;
                        this.Q = M4;
                        canvas.translate(M3, M4);
                        zgaVar.b(canvas);
                        canvas.restore();
                    }
                }
                z4c z4cVar2 = this.s;
                if (z4cVar2 != null) {
                    float M5 = cn.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.b0) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    z4cVar2.e(canvas, M5, cn.M(i + 34) + i9);
                }
                int M6 = cn.M(2.0f) + i5;
                this.e0 = M6;
                int M7 = cn.M(5.0f) + i7;
                this.f0 = M7;
                radialProgress2.o(M6, M7, cn.M(44.0f) + cn.M(2.0f) + i5, cn.M(44.0f) + cn.M(5.0f) + i7);
            }
            if (!this.c0) {
                fi7 fi7Var = this.L;
                if (fi7Var != null && fi7Var.z4()) {
                    if (wz5.z().t(this.J) == null) {
                        radialProgress2.n(true, 1.0f);
                        if (this.b0) {
                            k(6, true);
                        } else {
                            j(6);
                        }
                    }
                } else {
                    sl4 sl4Var = this.U;
                    if (sl4Var != null && sl4Var.g) {
                        if (this.b0) {
                            k(3, true);
                        } else {
                            j(3);
                        }
                    } else if (this.b0) {
                        if (sl4Var != null && sl4Var.f) {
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
                sl4 sl4Var = this.U;
                if (sl4Var != null && sl4Var.f) {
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
                sl4 sl4Var = this.U;
                if (sl4Var != null) {
                    TLRPC.Document document = sl4Var.b;
                    int i4 = sl4Var.a;
                    if (sl4Var.g) {
                        ok4.I(i4).g(document);
                        sl4Var.a();
                    } else if (!sl4Var.f) {
                        ok4.I(i4).a0(document, sl4Var.d, 2, 0);
                        sl4Var.a();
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
        sl4 sl4Var = this.U;
        if (sl4Var != null) {
            sl4Var.a();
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

    public final void l(defpackage.fi7 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, defpackage.fi7 r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny8.l(fi7, org.telegram.tgnet.TLRPC$MessageMedia, fi7, int, java.lang.String, boolean):void");
    }

    public final void m(boolean z) {
        int i;
        if (this.b0 && this.L != null) {
            fi7 fi7Var = MediaController.x().y0;
            boolean g = g();
            this.a.a(g, z);
            if (fi7Var != null && g) {
                i = fi7Var.i0;
                zga zgaVar = this.O;
                if (!zgaVar.e) {
                    zgaVar.g(fi7Var.b0);
                    zgaVar.q = fi7Var.g0;
                }
                zgaVar.i(fi7Var);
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
        sl4 sl4Var = this.U;
        if (sl4Var != null) {
            sl4Var.a();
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
