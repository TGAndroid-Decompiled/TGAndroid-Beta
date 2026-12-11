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
public final class dp8 extends Drawable implements ss3, h6a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public ca7 I;
    public double J;
    public int K;
    public final i6a L;
    public float M;
    public float N;
    public pob O;
    public hl2 P;
    public Drawable Q;
    public ig4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final on0 a;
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
    public ysb n;
    public ysb r;
    public ysb s;
    public ysb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = 255;

    public dp8(int i, ViewGroup viewGroup, ewb ewbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(am.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, ewbVar);
        this.d = viewGroup;
        i6a i6aVar = new i6a(viewGroup);
        this.L = i6aVar;
        i6aVar.h = this;
        this.a = new on0(180L, viewGroup, uo.a);
        this.e0 = us3.q(i).k();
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
        ysb ysbVar = this.n;
        if (ysbVar != null) {
            if (z) {
                i2 = jwb.wc;
            } else {
                i2 = jwb.ue;
            }
            ysbVar.m(jwb.x0(null, i2, false));
        }
        this.x.setColor(1711276032);
        ysb ysbVar2 = this.w;
        if (ysbVar2 != null) {
            ysbVar2.m(-1);
        }
        pob pobVar = this.O;
        if (pobVar != null) {
            if (z) {
                i = jwb.Gc;
            } else {
                i = jwb.hf;
            }
            pobVar.m = i;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(jwb.cf, jwb.df, jwb.ef, jwb.ff);
            return;
        }
        i6a i6aVar = this.L;
        if (z) {
            int x0 = jwb.x0(null, jwb.nc, false);
            int x02 = jwb.x0(null, jwb.oc, false);
            int i3 = jwb.qc;
            i6aVar.f(x0, x02, jwb.x0(null, i3, false), jwb.x0(null, i3, false), jwb.x0(null, jwb.pc, false));
            radialProgress2.g(jwb.Ec, jwb.Fc, jwb.Gb, jwb.Hb);
            return;
        }
        radialProgress2.g(jwb.Ze, jwb.af, jwb.ld, jwb.md);
        int x03 = jwb.x0(null, jwb.le, false);
        int x04 = jwb.x0(null, jwb.me, false);
        int i4 = jwb.oe;
        i6aVar.f(x03, x04, jwb.x0(null, i4, false), jwb.x0(null, i4, false), jwb.x0(null, jwb.ne, false));
    }

    public final void c() {
        ig4 ig4Var = this.R;
        if (ig4Var != null) {
            ig4Var.a();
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
        int M = width - am.M(f);
        if (this.a0 != M || z) {
            this.a0 = M;
            String str = this.e;
            if (str != null) {
                ysb ysbVar = this.n;
                if (ysbVar == null) {
                    ysbVar = new ysb(str, 15.0f, am.o());
                    this.n = ysbVar;
                }
                ysbVar.p(TextUtils.ellipsize(this.e, ysbVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                ysb ysbVar2 = this.r;
                if (ysbVar2 == null) {
                    ysbVar2 = new ysb(str2, 14.0f, null);
                    this.r = ysbVar2;
                }
                ysbVar2.p(TextUtils.ellipsize(this.f, ysbVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                ysb ysbVar3 = this.s;
                if (ysbVar3 == null) {
                    ysbVar3 = new ysb(str3, 12.0f, null);
                    this.s = ysbVar3;
                }
                ysbVar3.p(TextUtils.ellipsize(this.h, ysbVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new ysb(am.h0(this.K, true, false), 12.0f, null);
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
                    int y = (int) kq1.y(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                    int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - r63.k.getInterpolation(imageReceiver.i1)) * am.M(16.0f)));
                    this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                    this.Q.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
                    this.Q.draw(canvas);
                }
                radialProgress2.p(bounds.centerX() - am.M(22.0f), bounds.centerY() - am.M(22.0f), am.M(22.0f) + bounds.centerX(), am.M(22.0f) + bounds.centerY());
                if (this.H && this.w != null) {
                    canvas.drawRoundRect(am.M(6.0f) + bounds.left, am.M(6.0f) + bounds.top, bounds.left + this.w.c + am.M(18.0f), am.M(23.0f) + bounds.top, am.M(8.5f), am.M(8.5f), this.x);
                    this.w.e(canvas, am.M(12.0f) + bounds.left, am.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z2 = this.E;
                if (z2) {
                    M = 0;
                } else {
                    M = am.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z2) {
                    M2 = 0;
                } else {
                    M2 = am.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.Y) {
                    i2 = am.M(3.0f);
                }
                ysb ysbVar = this.n;
                if (ysbVar != null) {
                    ysbVar.e(canvas, am.M(56.0f) + i5, am.M(15.0f) + i7 + i2);
                }
                if (this.Y) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, am.M(56.0f) + i5, am.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, am.M(56.0f) + i5, am.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        i6a i6aVar = this.L;
                        i6aVar.t = f;
                        i6aVar.h(zr8.D(56.0f, i5, bounds.right), am.M(30.0f));
                        canvas.save();
                        float M3 = am.M(45.0f) + i5;
                        this.M = M3;
                        float M4 = am.M(21.0f) + i7 + i2;
                        this.N = M4;
                        canvas.translate(M3, M4);
                        i6aVar.b(canvas);
                        canvas.restore();
                    }
                }
                ysb ysbVar2 = this.s;
                if (ysbVar2 != null) {
                    float M5 = am.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.Y) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    ysbVar2.e(canvas, M5, am.M(i + 34) + i9);
                }
                int M6 = am.M(2.0f) + i5;
                this.b0 = M6;
                int M7 = am.M(5.0f) + i7;
                this.c0 = M7;
                radialProgress2.p(M6, M7, am.M(44.0f) + am.M(2.0f) + i5, am.M(44.0f) + am.M(5.0f) + i7);
            }
            if (!this.Z) {
                ca7 ca7Var = this.I;
                if (ca7Var != null && ca7Var.o4()) {
                    if (us5.z().t(this.G) == null) {
                        radialProgress2.o(true, 1.0f);
                        if (this.Y) {
                            n(6, true);
                        } else {
                            l(6);
                        }
                    }
                } else {
                    ig4 ig4Var = this.R;
                    if (ig4Var != null && ig4Var.g) {
                        if (this.Y) {
                            n(3, true);
                        } else {
                            l(3);
                        }
                    } else if (this.Y) {
                        if (ig4Var != null && ig4Var.f) {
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
            return !MediaController.y().H();
        }
        if (!this.H && !z) {
            if (this.X) {
                ig4 ig4Var = this.R;
                if (ig4Var != null && ig4Var.f) {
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
            MediaController.y().g0(MediaController.y().v0, f);
            p(true);
        }
    }

    @Override
    public final void g(float f) {
        if (j()) {
            ca7 ca7Var = MediaController.y().v0;
            ca7Var.b0 = f;
            ca7Var.i0 = (int) (ca7Var.M0() * f);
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
        ig4 ig4Var = this.R;
        if (ig4Var != null) {
            ig4Var.a();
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
            return am.M(63.0f);
        }
        if (this.X) {
            return am.M(56.0f);
        }
        int i3 = this.V;
        if (i3 == 0) {
            return am.M(100.0f);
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
        if (this.Y && MediaController.y().I(this.I) && MediaController.y().v0 != null && MediaController.y().v0.m0 == this.E) {
            return true;
        }
        return false;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.Y || this.g0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = am.M(36.0f);
            int M2 = am.M(27.0f);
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
                ig4 ig4Var = this.R;
                if (ig4Var != null) {
                    TLRPC.Document document = ig4Var.b;
                    int i4 = ig4Var.a;
                    if (ig4Var.g) {
                        gf4.H(i4).g(document);
                        ig4Var.a();
                    } else if (!ig4Var.f) {
                        gf4.H(i4).Z(document, ig4Var.d, 2, 0);
                        ig4Var.a();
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
        ig4 ig4Var = this.R;
        if (ig4Var != null) {
            ig4Var.a();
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

    public final void o(defpackage.ca7 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, defpackage.ca7 r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dp8.o(ca7, org.telegram.tgnet.TLRPC$MessageMedia, ca7, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.Y && this.I != null) {
            ca7 ca7Var = MediaController.y().v0;
            boolean j = j();
            this.a.a(j, z);
            if (ca7Var != null && j) {
                i = ca7Var.i0;
                i6a i6aVar = this.L;
                if (!i6aVar.e) {
                    i6aVar.g(ca7Var.b0);
                    i6aVar.q = ca7Var.g0;
                }
                i6aVar.i(ca7Var);
            } else {
                i = 0;
            }
            if (this.h0 != i) {
                this.h0 = i;
                this.h = am.l0(i, (int) this.J);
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
