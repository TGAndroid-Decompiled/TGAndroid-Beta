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
public final class bm8 extends Drawable implements rr3, k3a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public a87 I;
    public double J;
    public int K;
    public final l3a L;
    public float M;
    public float N;
    public ilb O;
    public lk2 P;
    public Drawable Q;
    public we4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final qm0 a;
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
    public spb n;
    public spb r;
    public spb s;
    public spb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = 255;

    public bm8(int i, ViewGroup viewGroup, ysb ysbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(gl.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, ysbVar);
        this.d = viewGroup;
        l3a l3aVar = new l3a(viewGroup);
        this.L = l3aVar;
        l3aVar.h = this;
        this.a = new qm0(180L, viewGroup, tn.a);
        this.e0 = tr3.q(i).k();
    }

    @Override
    public final void B(boolean z) {
        c();
    }

    @Override
    public final void N(String str) {
        c();
    }

    public final void a() {
        this.b.I();
        this.y.e();
    }

    public final void b(boolean z) {
        int i;
        int i2;
        spb spbVar = this.n;
        if (spbVar != null) {
            if (z) {
                i2 = ctb.wc;
            } else {
                i2 = ctb.ue;
            }
            spbVar.m(ctb.w0(null, i2, false));
        }
        this.x.setColor(1711276032);
        spb spbVar2 = this.w;
        if (spbVar2 != null) {
            spbVar2.m(-1);
        }
        ilb ilbVar = this.O;
        if (ilbVar != null) {
            if (z) {
                i = ctb.Gc;
            } else {
                i = ctb.hf;
            }
            ilbVar.m = i;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(ctb.cf, ctb.df, ctb.ef, ctb.ff);
            return;
        }
        l3a l3aVar = this.L;
        if (z) {
            int w0 = ctb.w0(null, ctb.nc, false);
            int w02 = ctb.w0(null, ctb.oc, false);
            int i3 = ctb.qc;
            l3aVar.f(w0, w02, ctb.w0(null, i3, false), ctb.w0(null, i3, false), ctb.w0(null, ctb.pc, false));
            radialProgress2.g(ctb.Ec, ctb.Fc, ctb.Gb, ctb.Hb);
            return;
        }
        radialProgress2.g(ctb.Ze, ctb.af, ctb.ld, ctb.md);
        int w03 = ctb.w0(null, ctb.le, false);
        int w04 = ctb.w0(null, ctb.me, false);
        int i4 = ctb.oe;
        l3aVar.f(w03, w04, ctb.w0(null, i4, false), ctb.w0(null, i4, false), ctb.w0(null, ctb.ne, false));
    }

    public final void c() {
        we4 we4Var = this.R;
        if (we4Var != null) {
            we4Var.a();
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
        int M = width - gl.M(f);
        if (this.a0 != M || z) {
            this.a0 = M;
            String str = this.e;
            if (str != null) {
                spb spbVar = this.n;
                if (spbVar == null) {
                    spbVar = new spb(str, 15.0f, gl.o());
                    this.n = spbVar;
                }
                spbVar.p(TextUtils.ellipsize(this.e, spbVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                spb spbVar2 = this.r;
                if (spbVar2 == null) {
                    spbVar2 = new spb(str2, 14.0f, null);
                    this.r = spbVar2;
                }
                spbVar2.p(TextUtils.ellipsize(this.f, spbVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                spb spbVar3 = this.s;
                if (spbVar3 == null) {
                    spbVar3 = new spb(str3, 12.0f, null);
                    this.s = spbVar3;
                }
                spbVar3.p(TextUtils.ellipsize(this.h, spbVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new spb(gl.h0(this.K, true, false), 12.0f, null);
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
                    int z2 = (int) pp1.z(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                    int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - q53.k.getInterpolation(imageReceiver.i1)) * gl.M(16.0f)));
                    this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                    this.Q.setBounds(z2, interpolation, intrinsicWidth + z2, intrinsicHeight + interpolation);
                    this.Q.draw(canvas);
                }
                radialProgress2.p(bounds.centerX() - gl.M(22.0f), bounds.centerY() - gl.M(22.0f), gl.M(22.0f) + bounds.centerX(), gl.M(22.0f) + bounds.centerY());
                if (this.H && this.w != null) {
                    canvas.drawRoundRect(gl.M(6.0f) + bounds.left, gl.M(6.0f) + bounds.top, bounds.left + this.w.c + gl.M(18.0f), gl.M(23.0f) + bounds.top, gl.M(8.5f), gl.M(8.5f), this.x);
                    this.w.e(canvas, gl.M(12.0f) + bounds.left, gl.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z3 = this.E;
                if (z3) {
                    M = 0;
                } else {
                    M = gl.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z3) {
                    M2 = 0;
                } else {
                    M2 = gl.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.Y) {
                    i2 = gl.M(3.0f);
                }
                spb spbVar = this.n;
                if (spbVar != null) {
                    spbVar.e(canvas, gl.M(56.0f) + i5, gl.M(15.0f) + i7 + i2);
                }
                if (this.Y) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, gl.M(56.0f) + i5, gl.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, gl.M(56.0f) + i5, gl.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        l3a l3aVar = this.L;
                        l3aVar.t = f;
                        l3aVar.h(yo8.B(56.0f, i5, bounds.right), gl.M(30.0f));
                        canvas.save();
                        float M3 = gl.M(45.0f) + i5;
                        this.M = M3;
                        float M4 = gl.M(21.0f) + i7 + i2;
                        this.N = M4;
                        canvas.translate(M3, M4);
                        l3aVar.b(canvas);
                        canvas.restore();
                    }
                }
                spb spbVar2 = this.s;
                if (spbVar2 != null) {
                    float M5 = gl.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.Y) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    spbVar2.e(canvas, M5, gl.M(i + 34) + i9);
                }
                int M6 = gl.M(2.0f) + i5;
                this.b0 = M6;
                int M7 = gl.M(5.0f) + i7;
                this.c0 = M7;
                radialProgress2.p(M6, M7, gl.M(44.0f) + gl.M(2.0f) + i5, gl.M(44.0f) + gl.M(5.0f) + i7);
            }
            if (!this.Z) {
                a87 a87Var = this.I;
                if (a87Var != null && a87Var.n4()) {
                    if (iq5.z().t(this.G) == null) {
                        radialProgress2.o(true, 1.0f);
                        if (this.Y) {
                            n(6, true);
                        } else {
                            m(6);
                        }
                    }
                } else {
                    we4 we4Var = this.R;
                    if (we4Var != null && we4Var.g) {
                        if (this.Y) {
                            n(3, true);
                        } else {
                            m(3);
                        }
                    } else if (this.Y) {
                        if (we4Var != null && we4Var.f) {
                            i3 = 4;
                        }
                        n(i3, true);
                    } else {
                        m(e());
                    }
                }
                if (this.Y) {
                    m(e());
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
                we4 we4Var = this.R;
                if (we4Var != null && we4Var.f) {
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
            return gl.M(63.0f);
        }
        if (this.X) {
            return gl.M(56.0f);
        }
        int i3 = this.V;
        if (i3 == 0) {
            return gl.M(100.0f);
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
        we4 we4Var = this.R;
        if (we4Var != null) {
            we4Var.a();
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
            m(i);
        }
        this.d.invalidate();
    }

    @Override
    public final void i(float f) {
        if (j()) {
            a87 a87Var = MediaController.z().v0;
            a87Var.b0 = f;
            a87Var.i0 = (int) (a87Var.L0() * f);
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
            int M = gl.M(36.0f);
            int M2 = gl.M(27.0f);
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
                we4 we4Var = this.R;
                if (we4Var != null) {
                    TLRPC.Document document = we4Var.b;
                    int i4 = we4Var.a;
                    if (we4Var.g) {
                        vd4.H(i4).g(document);
                        we4Var.a();
                    } else if (!we4Var.f) {
                        vd4.H(i4).Z(document, we4Var.d, 2, 0);
                        we4Var.a();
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

    @Override
    public final void l(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.y.o(true, min);
        we4 we4Var = this.R;
        if (we4Var != null) {
            we4Var.a();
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
            m(i);
        }
        this.d.invalidate();
    }

    public final void m(int i) {
        if (this.f0 != i) {
            this.f0 = i;
            this.y.setIcon(i, true, true);
        }
    }

    public final void n(int i, boolean z) {
        if (this.g0 != i) {
            this.g0 = i;
            this.y.k(i, true, z);
        }
    }

    public final void o(defpackage.a87 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, java.lang.Object r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm8.o(a87, org.telegram.tgnet.TLRPC$MessageMedia, java.lang.Object, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.Y && this.I != null) {
            a87 a87Var = MediaController.z().v0;
            boolean j = j();
            this.a.a(j, z);
            if (a87Var != null && j) {
                i = a87Var.i0;
                l3a l3aVar = this.L;
                if (!l3aVar.e) {
                    l3aVar.g(a87Var.b0);
                    l3aVar.q = a87Var.g0;
                }
                l3aVar.i(a87Var);
            } else {
                i = 0;
            }
            if (this.h0 != i) {
                this.h0 = i;
                this.h = gl.l0(i, (int) this.J);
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
