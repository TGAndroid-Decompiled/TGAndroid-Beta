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
public final class go8 extends Drawable implements qs3, t5a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public k97 I;
    public double J;
    public int K;
    public final u5a L;
    public float M;
    public float N;
    public xnb O;
    public dl2 P;
    public Drawable Q;
    public fg4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final in0 a;
    public final ImageReceiver b;
    public int b0;
    public final int c;
    public int c0;
    public final ViewGroup d;
    public String e;
    public final int e0;
    public String f;
    public int f0;
    public byte g0;
    public String h;
    public int h0;
    public hsb n;
    public hsb r;
    public hsb s;
    public hsb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = 255;

    public go8(int i, ViewGroup viewGroup, nvb nvbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(ul.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, nvbVar);
        this.d = viewGroup;
        u5a u5aVar = new u5a(viewGroup);
        this.L = u5aVar;
        u5aVar.h = this;
        this.a = new in0(180L, viewGroup, no.a);
        this.e0 = ss3.q(i).k();
    }

    @Override
    public final void C(boolean z) {
        c();
    }

    @Override
    public final void O(String str) {
        c();
    }

    public final void a() {
        this.b.I();
        this.y.e();
    }

    public final void b(boolean z) {
        int i;
        int i2;
        hsb hsbVar = this.n;
        if (hsbVar != null) {
            if (z) {
                i2 = svb.wc;
            } else {
                i2 = svb.ue;
            }
            hsbVar.m(svb.x0(null, i2, false));
        }
        this.x.setColor(1711276032);
        hsb hsbVar2 = this.w;
        if (hsbVar2 != null) {
            hsbVar2.m(-1);
        }
        xnb xnbVar = this.O;
        if (xnbVar != null) {
            if (z) {
                i = svb.Gc;
            } else {
                i = svb.hf;
            }
            xnbVar.m = i;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(svb.cf, svb.df, svb.ef, svb.ff);
            return;
        }
        u5a u5aVar = this.L;
        if (z) {
            int x0 = svb.x0(null, svb.nc, false);
            int x02 = svb.x0(null, svb.oc, false);
            int i3 = svb.qc;
            u5aVar.f(x0, x02, svb.x0(null, i3, false), svb.x0(null, i3, false), svb.x0(null, svb.pc, false));
            radialProgress2.g(svb.Ec, svb.Fc, svb.Gb, svb.Hb);
            return;
        }
        radialProgress2.g(svb.Ze, svb.af, svb.ld, svb.md);
        int x03 = svb.x0(null, svb.le, false);
        int x04 = svb.x0(null, svb.me, false);
        int i4 = svb.oe;
        u5aVar.f(x03, x04, svb.x0(null, i4, false), svb.x0(null, i4, false), svb.x0(null, svb.ne, false));
    }

    public final void c() {
        fg4 fg4Var = this.R;
        if (fg4Var != null) {
            fg4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        float f;
        int width = getBounds().width();
        if (this.E) {
            f = 64.0f;
        } else {
            f = 72.0f;
        }
        int M = width - ul.M(f);
        if (this.a0 != M || z) {
            this.a0 = M;
            String str = this.e;
            if (str != null) {
                hsb hsbVar = this.n;
                if (hsbVar == null) {
                    hsbVar = new hsb(str, 15.0f, ul.o());
                    this.n = hsbVar;
                }
                hsbVar.p(TextUtils.ellipsize(this.e, hsbVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                hsb hsbVar2 = this.r;
                if (hsbVar2 == null) {
                    hsbVar2 = new hsb(str2, 14.0f, null);
                    this.r = hsbVar2;
                }
                hsbVar2.p(TextUtils.ellipsize(this.f, hsbVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                hsb hsbVar3 = this.s;
                if (hsbVar3 == null) {
                    hsbVar3 = new hsb(str3, 12.0f, null);
                    this.s = hsbVar3;
                }
                hsbVar3.p(TextUtils.ellipsize(this.h, hsbVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new hsb(ul.h0(this.K, true, false), 12.0f, null);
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
        if (this.d0 != 0 && !bounds.isEmpty()) {
            int i2 = 0;
            d(false);
            boolean z = this.X;
            int i3 = 2;
            RadialProgress2 radialProgress2 = this.y;
            if (!z && !this.Y) {
                ImageReceiver imageReceiver = this.b;
                imageReceiver.setAlpha(this.d0 / 255.0f);
                imageReceiver.j0(bounds);
                imageReceiver.h(canvas, null);
                if (this.Z && (drawable = this.Q) != null) {
                    int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                    int intrinsicHeight = (int) (this.Q.getIntrinsicHeight() * 0.8f);
                    int y = (int) iq1.y(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                    int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - n63.k.getInterpolation(imageReceiver.i1)) * ul.M(16.0f)));
                    this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                    this.Q.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
                    this.Q.draw(canvas);
                }
                radialProgress2.p(bounds.centerX() - ul.M(22.0f), bounds.centerY() - ul.M(22.0f), ul.M(22.0f) + bounds.centerX(), ul.M(22.0f) + bounds.centerY());
                if (this.H && this.w != null) {
                    canvas.drawRoundRect(ul.M(6.0f) + bounds.left, ul.M(6.0f) + bounds.top, bounds.left + this.w.c + ul.M(18.0f), ul.M(23.0f) + bounds.top, ul.M(8.5f), ul.M(8.5f), this.x);
                    this.w.e(canvas, ul.M(12.0f) + bounds.left, ul.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z2 = this.E;
                if (z2) {
                    M = 0;
                } else {
                    M = ul.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z2) {
                    M2 = 0;
                } else {
                    M2 = ul.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.Y) {
                    i2 = ul.M(3.0f);
                }
                hsb hsbVar = this.n;
                if (hsbVar != null) {
                    hsbVar.e(canvas, ul.M(56.0f) + i5, ul.M(15.0f) + i7 + i2);
                }
                if (this.Y) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, ul.M(56.0f) + i5, ul.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, ul.M(56.0f) + i5, ul.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        u5a u5aVar = this.L;
                        u5aVar.t = f;
                        u5aVar.h(er8.D(56.0f, i5, bounds.right), ul.M(30.0f));
                        canvas.save();
                        float M3 = ul.M(45.0f) + i5;
                        this.M = M3;
                        float M4 = ul.M(21.0f) + i7 + i2;
                        this.N = M4;
                        canvas.translate(M3, M4);
                        u5aVar.b(canvas);
                        canvas.restore();
                    }
                }
                hsb hsbVar2 = this.s;
                if (hsbVar2 != null) {
                    float M5 = ul.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.Y) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    hsbVar2.e(canvas, M5, ul.M(i + 34) + i9);
                }
                int M6 = ul.M(2.0f) + i5;
                this.b0 = M6;
                int M7 = ul.M(5.0f) + i7;
                this.c0 = M7;
                radialProgress2.p(M6, M7, ul.M(44.0f) + ul.M(2.0f) + i5, ul.M(44.0f) + ul.M(5.0f) + i7);
            }
            if (!this.Z) {
                k97 k97Var = this.I;
                if (k97Var != null && k97Var.o4()) {
                    if (rr5.z().t(this.G) == null) {
                        radialProgress2.o(true, 1.0f);
                        if (this.Y) {
                            n(6, true);
                        } else {
                            l(6);
                        }
                    }
                } else {
                    fg4 fg4Var = this.R;
                    if (fg4Var != null && fg4Var.g) {
                        if (this.Y) {
                            n(3, true);
                        } else {
                            l(3);
                        }
                    } else if (this.Y) {
                        if (fg4Var != null && fg4Var.f) {
                            i3 = 4;
                        }
                        n(i3, true);
                    } else {
                        l(e());
                    }
                }
                if (this.Y) {
                    l(e());
                }
                radialProgress2.draw(canvas);
            }
        }
    }

    public final int e() {
        boolean z = this.Y;
        if (z && this.a.f) {
            return !MediaController.z().G();
        }
        if (!this.H && !z) {
            if (this.X) {
                fg4 fg4Var = this.R;
                if (fg4Var != null && fg4Var.f) {
                    return 5;
                }
                return 2;
            }
            return 4;
        }
        return 0;
    }

    @Override
    public final void f(float f) {
        if (j()) {
            MediaController.z().k0(MediaController.z().v0, f);
            p(true);
        }
    }

    @Override
    public final void g(float f) {
        if (j()) {
            k97 k97Var = MediaController.z().v0;
            k97Var.b0 = f;
            k97Var.i0 = (int) (k97Var.M0() * f);
            p(true);
        }
    }

    @Override
    public final int getAlpha() {
        return this.d0;
    }

    @Override
    public final int getObserverTag() {
        return this.e0;
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void h(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.y.o(true, min);
        fg4 fg4Var = this.R;
        if (fg4Var != null) {
            fg4Var.a();
        }
        int i = 3;
        int i2 = (min > 1.0f ? 1 : (min == 1.0f ? 0 : -1));
        if (this.Y) {
            if (i2 >= 0) {
                i = 4;
            }
            n(i, true);
        } else {
            if (i2 >= 0) {
                i = e();
            }
            l(i);
        }
        this.d.invalidate();
    }

    public final int i(int i) {
        int i2;
        if (this.Y) {
            return ul.M(63.0f);
        }
        if (this.X) {
            return ul.M(56.0f);
        }
        int i3 = this.V;
        if (i3 == 0) {
            return ul.M(100.0f);
        }
        int round = Math.round((i / i3) * this.W);
        if (this.E) {
            i2 = (i << 2) / 5;
        } else {
            i2 = (i * 5) / 4;
        }
        return Math.min(round, i2);
    }

    public final boolean j() {
        if (this.Y && MediaController.z().H(this.I) && MediaController.z().v0 != null && MediaController.z().v0.m0 == this.E) {
            return true;
        }
        return false;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.Y || this.g0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = ul.M(36.0f);
            int M2 = ul.M(27.0f);
            int i2 = this.b0 + M2;
            if (f >= i2 && f <= i2 + M) {
                int i3 = this.c0 + M2;
                if (f2 >= i3 && f2 <= i3 + M) {
                    this.S = true;
                    return true;
                }
            }
        }
        boolean z = this.S;
        if (z) {
            if (i == 1) {
                fg4 fg4Var = this.R;
                if (fg4Var != null) {
                    TLRPC.Document document = fg4Var.b;
                    int i4 = fg4Var.a;
                    if (fg4Var.g) {
                        df4.H(i4).g(document);
                        fg4Var.a();
                    } else if (!fg4Var.f) {
                        df4.H(i4).Z(document, fg4Var.d, 2, 0);
                        fg4Var.a();
                    }
                    c();
                }
                this.S = false;
                return true;
            } else if (i == 3) {
                this.S = false;
                return true;
            }
        }
        return z;
    }

    public final void l(int i) {
        if (this.f0 != i) {
            this.f0 = i;
            this.y.setIcon(i, true, true);
        }
    }

    @Override
    public final void m(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.y.o(true, min);
        fg4 fg4Var = this.R;
        if (fg4Var != null) {
            fg4Var.a();
        }
        int i = 3;
        int i2 = (min > 1.0f ? 1 : (min == 1.0f ? 0 : -1));
        if (this.Y) {
            if (i2 >= 0) {
                i = 4;
            }
            n(i, true);
        } else {
            if (i2 >= 0) {
                i = e();
            }
            l(i);
        }
        this.d.invalidate();
    }

    public final void n(int i, boolean z) {
        if (this.g0 != i) {
            this.g0 = i;
            this.y.k(i, true, z);
        }
    }

    public final void o(defpackage.k97 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, defpackage.k97 r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go8.o(k97, org.telegram.tgnet.TLRPC$MessageMedia, k97, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.Y && this.I != null) {
            k97 k97Var = MediaController.z().v0;
            boolean j = j();
            this.a.a(j, z);
            if (k97Var != null && j) {
                i = k97Var.i0;
                u5a u5aVar = this.L;
                if (!u5aVar.e) {
                    u5aVar.g(k97Var.b0);
                    u5aVar.q = k97Var.g0;
                }
                u5aVar.i(k97Var);
            } else {
                i = 0;
            }
            if (this.h0 != i) {
                this.h0 = i;
                this.h = ul.l0(i, (int) this.J);
                d(true);
                this.d.invalidate();
            }
        }
    }

    @Override
    public final void setAlpha(int i) {
        this.d0 = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
