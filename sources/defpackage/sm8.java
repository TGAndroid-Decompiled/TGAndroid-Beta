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
public final class sm8 extends Drawable implements ls3, b4a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public u87 I;
    public double J;
    public int K;
    public final c4a L;
    public float M;
    public float N;
    public cmb O;
    public zk2 P;
    public Drawable Q;
    public sf4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final dn0 a;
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
    public nqb n;
    public nqb r;
    public nqb s;
    public nqb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = 255;

    public sm8(int i, ViewGroup viewGroup, stb stbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(pl.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, stbVar);
        this.d = viewGroup;
        c4a c4aVar = new c4a(viewGroup);
        this.L = c4aVar;
        c4aVar.h = this;
        this.a = new dn0(180L, viewGroup, io.a);
        this.e0 = ns3.q(i).k();
    }

    @Override
    public final void B(boolean z) {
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
        nqb nqbVar = this.n;
        if (nqbVar != null) {
            if (z) {
                i2 = wtb.wc;
            } else {
                i2 = wtb.ue;
            }
            nqbVar.m(wtb.w0(null, i2, false));
        }
        this.x.setColor(1711276032);
        nqb nqbVar2 = this.w;
        if (nqbVar2 != null) {
            nqbVar2.m(-1);
        }
        cmb cmbVar = this.O;
        if (cmbVar != null) {
            if (z) {
                i = wtb.Gc;
            } else {
                i = wtb.hf;
            }
            cmbVar.m = i;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(wtb.cf, wtb.df, wtb.ef, wtb.ff);
            return;
        }
        c4a c4aVar = this.L;
        if (z) {
            int w0 = wtb.w0(null, wtb.nc, false);
            int w02 = wtb.w0(null, wtb.oc, false);
            int i3 = wtb.qc;
            c4aVar.f(w0, w02, wtb.w0(null, i3, false), wtb.w0(null, i3, false), wtb.w0(null, wtb.pc, false));
            radialProgress2.g(wtb.Ec, wtb.Fc, wtb.Gb, wtb.Hb);
            return;
        }
        radialProgress2.g(wtb.Ze, wtb.af, wtb.ld, wtb.md);
        int w03 = wtb.w0(null, wtb.le, false);
        int w04 = wtb.w0(null, wtb.me, false);
        int i4 = wtb.oe;
        c4aVar.f(w03, w04, wtb.w0(null, i4, false), wtb.w0(null, i4, false), wtb.w0(null, wtb.ne, false));
    }

    public final void c() {
        sf4 sf4Var = this.R;
        if (sf4Var != null) {
            sf4Var.a();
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
        int M = width - pl.M(f);
        if (this.a0 != M || z) {
            this.a0 = M;
            String str = this.e;
            if (str != null) {
                nqb nqbVar = this.n;
                if (nqbVar == null) {
                    nqbVar = new nqb(str, 15.0f, pl.o());
                    this.n = nqbVar;
                }
                nqbVar.p(TextUtils.ellipsize(this.e, nqbVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                nqb nqbVar2 = this.r;
                if (nqbVar2 == null) {
                    nqbVar2 = new nqb(str2, 14.0f, null);
                    this.r = nqbVar2;
                }
                nqbVar2.p(TextUtils.ellipsize(this.f, nqbVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                nqb nqbVar3 = this.s;
                if (nqbVar3 == null) {
                    nqbVar3 = new nqb(str3, 12.0f, null);
                    this.s = nqbVar3;
                }
                nqbVar3.p(TextUtils.ellipsize(this.h, nqbVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new nqb(pl.h0(this.K, true, false), 12.0f, null);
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
                    int z2 = (int) dq1.z(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                    int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - k63.k.getInterpolation(imageReceiver.i1)) * pl.M(16.0f)));
                    this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                    this.Q.setBounds(z2, interpolation, intrinsicWidth + z2, intrinsicHeight + interpolation);
                    this.Q.draw(canvas);
                }
                radialProgress2.p(bounds.centerX() - pl.M(22.0f), bounds.centerY() - pl.M(22.0f), pl.M(22.0f) + bounds.centerX(), pl.M(22.0f) + bounds.centerY());
                if (this.H && this.w != null) {
                    canvas.drawRoundRect(pl.M(6.0f) + bounds.left, pl.M(6.0f) + bounds.top, bounds.left + this.w.c + pl.M(18.0f), pl.M(23.0f) + bounds.top, pl.M(8.5f), pl.M(8.5f), this.x);
                    this.w.e(canvas, pl.M(12.0f) + bounds.left, pl.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z3 = this.E;
                if (z3) {
                    M = 0;
                } else {
                    M = pl.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z3) {
                    M2 = 0;
                } else {
                    M2 = pl.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.Y) {
                    i2 = pl.M(3.0f);
                }
                nqb nqbVar = this.n;
                if (nqbVar != null) {
                    nqbVar.e(canvas, pl.M(56.0f) + i5, pl.M(15.0f) + i7 + i2);
                }
                if (this.Y) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, pl.M(56.0f) + i5, pl.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, pl.M(56.0f) + i5, pl.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        c4a c4aVar = this.L;
                        c4aVar.t = f;
                        c4aVar.h(op8.B(56.0f, i5, bounds.right), pl.M(30.0f));
                        canvas.save();
                        float M3 = pl.M(45.0f) + i5;
                        this.M = M3;
                        float M4 = pl.M(21.0f) + i7 + i2;
                        this.N = M4;
                        canvas.translate(M3, M4);
                        c4aVar.b(canvas);
                        canvas.restore();
                    }
                }
                nqb nqbVar2 = this.s;
                if (nqbVar2 != null) {
                    float M5 = pl.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.Y) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    nqbVar2.e(canvas, M5, pl.M(i + 34) + i9);
                }
                int M6 = pl.M(2.0f) + i5;
                this.b0 = M6;
                int M7 = pl.M(5.0f) + i7;
                this.c0 = M7;
                radialProgress2.p(M6, M7, pl.M(44.0f) + pl.M(2.0f) + i5, pl.M(44.0f) + pl.M(5.0f) + i7);
            }
            if (!this.Z) {
                u87 u87Var = this.I;
                if (u87Var != null && u87Var.o4()) {
                    if (dr5.z().t(this.G) == null) {
                        radialProgress2.o(true, 1.0f);
                        if (this.Y) {
                            n(6, true);
                        } else {
                            l(6);
                        }
                    }
                } else {
                    sf4 sf4Var = this.R;
                    if (sf4Var != null && sf4Var.g) {
                        if (this.Y) {
                            n(3, true);
                        } else {
                            l(3);
                        }
                    } else if (this.Y) {
                        if (sf4Var != null && sf4Var.f) {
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
                sf4 sf4Var = this.R;
                if (sf4Var != null && sf4Var.f) {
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
        if (this.Y) {
            return pl.M(63.0f);
        }
        if (this.X) {
            return pl.M(56.0f);
        }
        int i3 = this.V;
        if (i3 == 0) {
            return pl.M(100.0f);
        }
        int round = Math.round((i / i3) * this.W);
        if (this.E) {
            i2 = (i << 2) / 5;
        } else {
            i2 = (i * 5) / 4;
        }
        return Math.min(round, i2);
    }

    @Override
    public final void g(float f) {
        if (j()) {
            MediaController.z().k0(MediaController.z().v0, f);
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
        sf4 sf4Var = this.R;
        if (sf4Var != null) {
            sf4Var.a();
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

    @Override
    public final void i(float f) {
        if (j()) {
            u87 u87Var = MediaController.z().v0;
            u87Var.b0 = f;
            u87Var.i0 = (int) (u87Var.M0() * f);
            p(true);
        }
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
            int M = pl.M(36.0f);
            int M2 = pl.M(27.0f);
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
                sf4 sf4Var = this.R;
                if (sf4Var != null) {
                    TLRPC.Document document = sf4Var.b;
                    int i4 = sf4Var.a;
                    if (sf4Var.g) {
                        qe4.H(i4).g(document);
                        sf4Var.a();
                    } else if (!sf4Var.f) {
                        qe4.H(i4).Z(document, sf4Var.d, 2, 0);
                        sf4Var.a();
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
        sf4 sf4Var = this.R;
        if (sf4Var != null) {
            sf4Var.a();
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

    public final void o(defpackage.u87 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, defpackage.u87 r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm8.o(u87, org.telegram.tgnet.TLRPC$MessageMedia, u87, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.Y && this.I != null) {
            u87 u87Var = MediaController.z().v0;
            boolean j = j();
            this.a.a(j, z);
            if (u87Var != null && j) {
                i = u87Var.i0;
                c4a c4aVar = this.L;
                if (!c4aVar.e) {
                    c4aVar.g(u87Var.b0);
                    c4aVar.q = u87Var.g0;
                }
                c4aVar.i(u87Var);
            } else {
                i = 0;
            }
            if (this.h0 != i) {
                this.h0 = i;
                this.h = pl.l0(i, (int) this.J);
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
