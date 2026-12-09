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
public final class np8 extends Drawable implements us3, n6a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public pa7 I;
    public double J;
    public int K;
    public final o6a L;
    public float M;
    public float N;
    public tob O;
    public hl2 P;
    public Drawable Q;
    public jg4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final nn0 a;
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
    public dtb n;
    public dtb r;
    public dtb s;
    public dtb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = 255;

    public np8(int i, ViewGroup viewGroup, iwb iwbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(bm.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, iwbVar);
        this.d = viewGroup;
        o6a o6aVar = new o6a(viewGroup);
        this.L = o6aVar;
        o6aVar.h = this;
        this.a = new nn0(180L, viewGroup, uo.a);
        this.e0 = ws3.q(i).k();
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
        dtb dtbVar = this.n;
        if (dtbVar != null) {
            if (z) {
                i2 = nwb.wc;
            } else {
                i2 = nwb.ue;
            }
            dtbVar.m(nwb.x0(null, i2, false));
        }
        this.x.setColor(1711276032);
        dtb dtbVar2 = this.w;
        if (dtbVar2 != null) {
            dtbVar2.m(-1);
        }
        tob tobVar = this.O;
        if (tobVar != null) {
            if (z) {
                i = nwb.Gc;
            } else {
                i = nwb.hf;
            }
            tobVar.m = i;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(nwb.cf, nwb.df, nwb.ef, nwb.ff);
            return;
        }
        o6a o6aVar = this.L;
        if (z) {
            int x0 = nwb.x0(null, nwb.nc, false);
            int x02 = nwb.x0(null, nwb.oc, false);
            int i3 = nwb.qc;
            o6aVar.f(x0, x02, nwb.x0(null, i3, false), nwb.x0(null, i3, false), nwb.x0(null, nwb.pc, false));
            radialProgress2.g(nwb.Ec, nwb.Fc, nwb.Gb, nwb.Hb);
            return;
        }
        radialProgress2.g(nwb.Ze, nwb.af, nwb.ld, nwb.md);
        int x03 = nwb.x0(null, nwb.le, false);
        int x04 = nwb.x0(null, nwb.me, false);
        int i4 = nwb.oe;
        o6aVar.f(x03, x04, nwb.x0(null, i4, false), nwb.x0(null, i4, false), nwb.x0(null, nwb.ne, false));
    }

    public final void c() {
        jg4 jg4Var = this.R;
        if (jg4Var != null) {
            jg4Var.a();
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
        int M = width - bm.M(f);
        if (this.a0 != M || z) {
            this.a0 = M;
            String str = this.e;
            if (str != null) {
                dtb dtbVar = this.n;
                if (dtbVar == null) {
                    dtbVar = new dtb(str, 15.0f, bm.o());
                    this.n = dtbVar;
                }
                dtbVar.p(TextUtils.ellipsize(this.e, dtbVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                dtb dtbVar2 = this.r;
                if (dtbVar2 == null) {
                    dtbVar2 = new dtb(str2, 14.0f, null);
                    this.r = dtbVar2;
                }
                dtbVar2.p(TextUtils.ellipsize(this.f, dtbVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                dtb dtbVar3 = this.s;
                if (dtbVar3 == null) {
                    dtbVar3 = new dtb(str3, 12.0f, null);
                    this.s = dtbVar3;
                }
                dtbVar3.p(TextUtils.ellipsize(this.h, dtbVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new dtb(bm.h0(this.K, true, false), 12.0f, null);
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
                    int y = (int) nq1.y(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                    int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - t63.k.getInterpolation(imageReceiver.i1)) * bm.M(16.0f)));
                    this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                    this.Q.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
                    this.Q.draw(canvas);
                }
                radialProgress2.p(bounds.centerX() - bm.M(22.0f), bounds.centerY() - bm.M(22.0f), bm.M(22.0f) + bounds.centerX(), bm.M(22.0f) + bounds.centerY());
                if (this.H && this.w != null) {
                    canvas.drawRoundRect(bm.M(6.0f) + bounds.left, bm.M(6.0f) + bounds.top, bounds.left + this.w.c + bm.M(18.0f), bm.M(23.0f) + bounds.top, bm.M(8.5f), bm.M(8.5f), this.x);
                    this.w.e(canvas, bm.M(12.0f) + bounds.left, bm.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z2 = this.E;
                if (z2) {
                    M = 0;
                } else {
                    M = bm.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z2) {
                    M2 = 0;
                } else {
                    M2 = bm.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.Y) {
                    i2 = bm.M(3.0f);
                }
                dtb dtbVar = this.n;
                if (dtbVar != null) {
                    dtbVar.e(canvas, bm.M(56.0f) + i5, bm.M(15.0f) + i7 + i2);
                }
                if (this.Y) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, bm.M(56.0f) + i5, bm.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, bm.M(56.0f) + i5, bm.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        o6a o6aVar = this.L;
                        o6aVar.t = f;
                        o6aVar.h(js8.D(56.0f, i5, bounds.right), bm.M(30.0f));
                        canvas.save();
                        float M3 = bm.M(45.0f) + i5;
                        this.M = M3;
                        float M4 = bm.M(21.0f) + i7 + i2;
                        this.N = M4;
                        canvas.translate(M3, M4);
                        o6aVar.b(canvas);
                        canvas.restore();
                    }
                }
                dtb dtbVar2 = this.s;
                if (dtbVar2 != null) {
                    float M5 = bm.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.Y) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    dtbVar2.e(canvas, M5, bm.M(i + 34) + i9);
                }
                int M6 = bm.M(2.0f) + i5;
                this.b0 = M6;
                int M7 = bm.M(5.0f) + i7;
                this.c0 = M7;
                radialProgress2.p(M6, M7, bm.M(44.0f) + bm.M(2.0f) + i5, bm.M(44.0f) + bm.M(5.0f) + i7);
            }
            if (!this.Z) {
                pa7 pa7Var = this.I;
                if (pa7Var != null && pa7Var.o4()) {
                    if (vs5.z().t(this.G) == null) {
                        radialProgress2.o(true, 1.0f);
                        if (this.Y) {
                            n(6, true);
                        } else {
                            l(6);
                        }
                    }
                } else {
                    jg4 jg4Var = this.R;
                    if (jg4Var != null && jg4Var.g) {
                        if (this.Y) {
                            n(3, true);
                        } else {
                            l(3);
                        }
                    } else if (this.Y) {
                        if (jg4Var != null && jg4Var.f) {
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
                jg4 jg4Var = this.R;
                if (jg4Var != null && jg4Var.f) {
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
            pa7 pa7Var = MediaController.z().v0;
            pa7Var.b0 = f;
            pa7Var.i0 = (int) (pa7Var.M0() * f);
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
        jg4 jg4Var = this.R;
        if (jg4Var != null) {
            jg4Var.a();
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
            return bm.M(63.0f);
        }
        if (this.X) {
            return bm.M(56.0f);
        }
        int i3 = this.V;
        if (i3 == 0) {
            return bm.M(100.0f);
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
            int M = bm.M(36.0f);
            int M2 = bm.M(27.0f);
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
                jg4 jg4Var = this.R;
                if (jg4Var != null) {
                    TLRPC.Document document = jg4Var.b;
                    int i4 = jg4Var.a;
                    if (jg4Var.g) {
                        hf4.H(i4).g(document);
                        jg4Var.a();
                    } else if (!jg4Var.f) {
                        hf4.H(i4).Z(document, jg4Var.d, 2, 0);
                        jg4Var.a();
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
        jg4 jg4Var = this.R;
        if (jg4Var != null) {
            jg4Var.a();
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

    public final void o(defpackage.pa7 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, defpackage.pa7 r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np8.o(pa7, org.telegram.tgnet.TLRPC$MessageMedia, pa7, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.Y && this.I != null) {
            pa7 pa7Var = MediaController.z().v0;
            boolean j = j();
            this.a.a(j, z);
            if (pa7Var != null && j) {
                i = pa7Var.i0;
                o6a o6aVar = this.L;
                if (!o6aVar.e) {
                    o6aVar.g(pa7Var.b0);
                    o6aVar.q = pa7Var.g0;
                }
                o6aVar.i(pa7Var);
            } else {
                i = 0;
            }
            if (this.h0 != i) {
                this.h0 = i;
                this.h = bm.l0(i, (int) this.J);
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
