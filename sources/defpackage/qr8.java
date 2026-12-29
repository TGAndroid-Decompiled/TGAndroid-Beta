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
public final class qr8 extends Drawable implements zt3, r8a {
    public final boolean H;
    public String I;
    public String J;
    public boolean K;
    public dc7 L;
    public double M;
    public int N;
    public final s8a O;
    public float P;
    public float Q;
    public tqb R;
    public dl2 S;
    public Drawable T;
    public th4 U;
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
    public mie n;
    public mie r;
    public mie s;
    public mie w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int d0 = 0;
    public int g0 = 255;

    public qr8(int i, ViewGroup viewGroup, ule uleVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.o0(nm.M(6.0f));
        this.c = i;
        this.H = z;
        this.y = new RadialProgress2(viewGroup, uleVar);
        this.d = viewGroup;
        s8a s8aVar = new s8a(viewGroup);
        this.O = s8aVar;
        s8aVar.h = this;
        this.a = new fo0(180L, viewGroup, hp.a);
        this.h0 = bu3.q(i).k();
    }

    @Override
    public final void H(boolean z) {
        c();
    }

    @Override
    public final void T(String str) {
        c();
    }

    public final void a() {
        this.b.H();
        this.y.d();
    }

    public final void b(boolean z) {
        int i;
        int i2;
        mie mieVar = this.n;
        if (mieVar != null) {
            if (z) {
                i2 = yle.qc;
            } else {
                i2 = yle.oe;
            }
            mieVar.m(yle.v0(null, i2, false));
        }
        this.x.setColor(1711276032);
        mie mieVar2 = this.w;
        if (mieVar2 != null) {
            mieVar2.m(-1);
        }
        tqb tqbVar = this.R;
        if (tqbVar != null) {
            if (z) {
                i = yle.Ac;
            } else {
                i = yle.bf;
            }
            tqbVar.l = i;
        }
        boolean z2 = this.b0;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.a0) {
            radialProgress2.f(yle.We, yle.Xe, yle.Ye, yle.Ze);
            return;
        }
        s8a s8aVar = this.O;
        if (z) {
            int v0 = yle.v0(null, yle.hc, false);
            int v02 = yle.v0(null, yle.ic, false);
            int i3 = yle.kc;
            s8aVar.f(v0, v02, yle.v0(null, i3, false), yle.v0(null, i3, false), yle.v0(null, yle.jc, false));
            radialProgress2.f(yle.yc, yle.zc, yle.Ab, yle.Bb);
            return;
        }
        radialProgress2.f(yle.Te, yle.Ue, yle.fd, yle.gd);
        int v03 = yle.v0(null, yle.fe, false);
        int v04 = yle.v0(null, yle.ge, false);
        int i4 = yle.ie;
        s8aVar.f(v03, v04, yle.v0(null, i4, false), yle.v0(null, i4, false), yle.v0(null, yle.he, false));
    }

    public final void c() {
        th4 th4Var = this.U;
        if (th4Var != null) {
            th4Var.a();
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
        int M = width - nm.M(f);
        if (this.d0 != M || z) {
            this.d0 = M;
            String str = this.e;
            if (str != null) {
                mie mieVar = this.n;
                if (mieVar == null) {
                    mieVar = new mie(str, 15.0f, nm.o());
                    this.n = mieVar;
                }
                mieVar.p(TextUtils.ellipsize(this.e, mieVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                mie mieVar2 = this.r;
                if (mieVar2 == null) {
                    mieVar2 = new mie(str2, 14.0f, null);
                    this.r = mieVar2;
                }
                mieVar2.p(TextUtils.ellipsize(this.f, mieVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                mie mieVar3 = this.s;
                if (mieVar3 == null) {
                    mieVar3 = new mie(str3, 12.0f, null);
                    this.s = mieVar3;
                }
                mieVar3.p(TextUtils.ellipsize(this.h, mieVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.K && this.w == null) {
                this.w = new mie(nm.h0(this.N, true, false), 12.0f, null);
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
                imageReceiver.h0(bounds);
                imageReceiver.g(canvas);
                if (this.c0 && (drawable = this.T) != null) {
                    int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                    int intrinsicHeight = (int) (this.T.getIntrinsicHeight() * 0.8f);
                    int x = (int) oq1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                    int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - i63.k.getInterpolation(imageReceiver.l1)) * nm.M(16.0f)));
                    this.T.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                    this.T.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                    this.T.draw(canvas);
                }
                radialProgress2.o(bounds.centerX() - nm.M(22.0f), bounds.centerY() - nm.M(22.0f), nm.M(22.0f) + bounds.centerX(), nm.M(22.0f) + bounds.centerY());
                if (this.K && this.w != null) {
                    canvas.drawRoundRect(nm.M(6.0f) + bounds.left, nm.M(6.0f) + bounds.top, bounds.left + this.w.c + nm.M(18.0f), nm.M(23.0f) + bounds.top, nm.M(8.5f), nm.M(8.5f), this.x);
                    this.w.e(canvas, nm.M(12.0f) + bounds.left, nm.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z2 = this.H;
                if (z2) {
                    M = 0;
                } else {
                    M = nm.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z2) {
                    M2 = 0;
                } else {
                    M2 = nm.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.b0) {
                    i2 = nm.M(3.0f);
                }
                mie mieVar = this.n;
                if (mieVar != null) {
                    mieVar.e(canvas, nm.M(56.0f) + i5, nm.M(15.0f) + i7 + i2);
                }
                if (this.b0) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, nm.M(56.0f) + i5, nm.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, nm.M(56.0f) + i5, nm.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        s8a s8aVar = this.O;
                        s8aVar.t = f;
                        s8aVar.h(nu8.C(56.0f, i5, bounds.right), nm.M(30.0f));
                        canvas.save();
                        float M3 = nm.M(45.0f) + i5;
                        this.P = M3;
                        float M4 = nm.M(21.0f) + i7 + i2;
                        this.Q = M4;
                        canvas.translate(M3, M4);
                        s8aVar.b(canvas);
                        canvas.restore();
                    }
                }
                mie mieVar2 = this.s;
                if (mieVar2 != null) {
                    float M5 = nm.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.b0) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    mieVar2.e(canvas, M5, nm.M(i + 34) + i9);
                }
                int M6 = nm.M(2.0f) + i5;
                this.e0 = M6;
                int M7 = nm.M(5.0f) + i7;
                this.f0 = M7;
                radialProgress2.o(M6, M7, nm.M(44.0f) + nm.M(2.0f) + i5, nm.M(44.0f) + nm.M(5.0f) + i7);
            }
            if (!this.c0) {
                dc7 dc7Var = this.L;
                if (dc7Var != null && dc7Var.B4()) {
                    if (zt5.z().t(this.J) == null) {
                        radialProgress2.n(true, 1.0f);
                        if (this.b0) {
                            m(6, true);
                        } else {
                            l(6);
                        }
                    }
                } else {
                    th4 th4Var = this.U;
                    if (th4Var != null && th4Var.g) {
                        if (this.b0) {
                            m(3, true);
                        } else {
                            l(3);
                        }
                    } else if (this.b0) {
                        if (th4Var != null && th4Var.f) {
                            i3 = 4;
                        }
                        m(i3, true);
                    } else {
                        l(e());
                    }
                }
                if (this.b0) {
                    l(e());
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
                th4 th4Var = this.U;
                if (th4Var != null && th4Var.f) {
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
            return nm.M(63.0f);
        }
        if (this.a0) {
            return nm.M(56.0f);
        }
        int i3 = this.Y;
        if (i3 == 0) {
            return nm.M(100.0f);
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
    public final void g(float f) {
        if (h()) {
            MediaController.x().f0(MediaController.x().y0, f);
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

    public final boolean h() {
        if (this.b0 && MediaController.x().H(this.L) && MediaController.x().y0 != null && MediaController.x().y0.m0 == this.H) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(float f) {
        if (h()) {
            dc7 dc7Var = MediaController.x().y0;
            dc7Var.b0 = f;
            dc7Var.i0 = (int) (dc7Var.P0() * f);
            p(true);
        }
    }

    @Override
    public final void j(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.y.n(true, min);
        th4 th4Var = this.U;
        if (th4Var != null) {
            th4Var.a();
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
                i = e();
            }
            l(i);
        }
        this.d.invalidate();
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.b0 || this.j0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = nm.M(36.0f);
            int M2 = nm.M(27.0f);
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
                th4 th4Var = this.U;
                if (th4Var != null) {
                    TLRPC.Document document = th4Var.b;
                    int i4 = th4Var.a;
                    if (th4Var.g) {
                        pg4.I(i4).g(document);
                        th4Var.a();
                    } else if (!th4Var.f) {
                        pg4.I(i4).a0(document, th4Var.d, 2, 0);
                        th4Var.a();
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
        th4 th4Var = this.U;
        if (th4Var != null) {
            th4Var.a();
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
                i = e();
            }
            l(i);
        }
        this.d.invalidate();
    }

    public final void o(defpackage.dc7 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, defpackage.dc7 r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr8.o(dc7, org.telegram.tgnet.TLRPC$MessageMedia, dc7, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.b0 && this.L != null) {
            dc7 dc7Var = MediaController.x().y0;
            boolean h = h();
            this.a.a(h, z);
            if (dc7Var != null && h) {
                i = dc7Var.i0;
                s8a s8aVar = this.O;
                if (!s8aVar.e) {
                    s8aVar.g(dc7Var.b0);
                    s8aVar.q = dc7Var.g0;
                }
                s8aVar.i(dc7Var);
            } else {
                i = 0;
            }
            if (this.k0 != i) {
                this.k0 = i;
                this.h = nm.l0(i, (int) this.M);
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
