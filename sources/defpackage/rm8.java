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
public final class rm8 extends Drawable implements ks3, a4a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public s87 I;
    public double J;
    public int K;
    public final b4a L;
    public float M;
    public float N;
    public bmb O;
    public yk2 P;
    public Drawable Q;
    public qf4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final cn0 a;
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
    public mqb n;
    public mqb r;
    public mqb s;
    public mqb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = 255;

    public rm8(int i, ViewGroup viewGroup, rtb rtbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(ol.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, rtbVar);
        this.d = viewGroup;
        b4a b4aVar = new b4a(viewGroup);
        this.L = b4aVar;
        b4aVar.h = this;
        this.a = new cn0(180L, viewGroup, ho.a);
        this.e0 = ms3.q(i).k();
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
        mqb mqbVar = this.n;
        if (mqbVar != null) {
            if (z) {
                i2 = wtb.wc;
            } else {
                i2 = wtb.ue;
            }
            mqbVar.m(wtb.w0(null, i2, false));
        }
        this.x.setColor(1711276032);
        mqb mqbVar2 = this.w;
        if (mqbVar2 != null) {
            mqbVar2.m(-1);
        }
        bmb bmbVar = this.O;
        if (bmbVar != null) {
            if (z) {
                i = wtb.Gc;
            } else {
                i = wtb.hf;
            }
            bmbVar.m = i;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(wtb.cf, wtb.df, wtb.ef, wtb.ff);
            return;
        }
        b4a b4aVar = this.L;
        if (z) {
            int w0 = wtb.w0(null, wtb.nc, false);
            int w02 = wtb.w0(null, wtb.oc, false);
            int i3 = wtb.qc;
            b4aVar.f(w0, w02, wtb.w0(null, i3, false), wtb.w0(null, i3, false), wtb.w0(null, wtb.pc, false));
            radialProgress2.g(wtb.Ec, wtb.Fc, wtb.Gb, wtb.Hb);
            return;
        }
        radialProgress2.g(wtb.Ze, wtb.af, wtb.ld, wtb.md);
        int w03 = wtb.w0(null, wtb.le, false);
        int w04 = wtb.w0(null, wtb.me, false);
        int i4 = wtb.oe;
        b4aVar.f(w03, w04, wtb.w0(null, i4, false), wtb.w0(null, i4, false), wtb.w0(null, wtb.ne, false));
    }

    public final void c() {
        qf4 qf4Var = this.R;
        if (qf4Var != null) {
            qf4Var.a();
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
        int M = width - ol.M(f);
        if (this.a0 != M || z) {
            this.a0 = M;
            String str = this.e;
            if (str != null) {
                mqb mqbVar = this.n;
                if (mqbVar == null) {
                    mqbVar = new mqb(str, 15.0f, ol.o());
                    this.n = mqbVar;
                }
                mqbVar.p(TextUtils.ellipsize(this.e, mqbVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                mqb mqbVar2 = this.r;
                if (mqbVar2 == null) {
                    mqbVar2 = new mqb(str2, 14.0f, null);
                    this.r = mqbVar2;
                }
                mqbVar2.p(TextUtils.ellipsize(this.f, mqbVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                mqb mqbVar3 = this.s;
                if (mqbVar3 == null) {
                    mqbVar3 = new mqb(str3, 12.0f, null);
                    this.s = mqbVar3;
                }
                mqbVar3.p(TextUtils.ellipsize(this.h, mqbVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new mqb(ol.h0(this.K, true, false), 12.0f, null);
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
                    int z2 = (int) cq1.z(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                    int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - j63.k.getInterpolation(imageReceiver.i1)) * ol.M(16.0f)));
                    this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                    this.Q.setBounds(z2, interpolation, intrinsicWidth + z2, intrinsicHeight + interpolation);
                    this.Q.draw(canvas);
                }
                radialProgress2.p(bounds.centerX() - ol.M(22.0f), bounds.centerY() - ol.M(22.0f), ol.M(22.0f) + bounds.centerX(), ol.M(22.0f) + bounds.centerY());
                if (this.H && this.w != null) {
                    canvas.drawRoundRect(ol.M(6.0f) + bounds.left, ol.M(6.0f) + bounds.top, bounds.left + this.w.c + ol.M(18.0f), ol.M(23.0f) + bounds.top, ol.M(8.5f), ol.M(8.5f), this.x);
                    this.w.e(canvas, ol.M(12.0f) + bounds.left, ol.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z3 = this.E;
                if (z3) {
                    M = 0;
                } else {
                    M = ol.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z3) {
                    M2 = 0;
                } else {
                    M2 = ol.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.Y) {
                    i2 = ol.M(3.0f);
                }
                mqb mqbVar = this.n;
                if (mqbVar != null) {
                    mqbVar.e(canvas, ol.M(56.0f) + i5, ol.M(15.0f) + i7 + i2);
                }
                if (this.Y) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, ol.M(56.0f) + i5, ol.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, ol.M(56.0f) + i5, ol.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        b4a b4aVar = this.L;
                        b4aVar.t = f;
                        b4aVar.h(np8.B(56.0f, i5, bounds.right), ol.M(30.0f));
                        canvas.save();
                        float M3 = ol.M(45.0f) + i5;
                        this.M = M3;
                        float M4 = ol.M(21.0f) + i7 + i2;
                        this.N = M4;
                        canvas.translate(M3, M4);
                        b4aVar.b(canvas);
                        canvas.restore();
                    }
                }
                mqb mqbVar2 = this.s;
                if (mqbVar2 != null) {
                    float M5 = ol.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.Y) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    mqbVar2.e(canvas, M5, ol.M(i + 34) + i9);
                }
                int M6 = ol.M(2.0f) + i5;
                this.b0 = M6;
                int M7 = ol.M(5.0f) + i7;
                this.c0 = M7;
                radialProgress2.p(M6, M7, ol.M(44.0f) + ol.M(2.0f) + i5, ol.M(44.0f) + ol.M(5.0f) + i7);
            }
            if (!this.Z) {
                s87 s87Var = this.I;
                if (s87Var != null && s87Var.n4()) {
                    if (br5.z().t(this.G) == null) {
                        radialProgress2.o(true, 1.0f);
                        if (this.Y) {
                            n(6, true);
                        } else {
                            l(6);
                        }
                    }
                } else {
                    qf4 qf4Var = this.R;
                    if (qf4Var != null && qf4Var.g) {
                        if (this.Y) {
                            n(3, true);
                        } else {
                            l(3);
                        }
                    } else if (this.Y) {
                        if (qf4Var != null && qf4Var.f) {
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
            return !MediaController.y().F();
        }
        if (!this.H && !z) {
            if (this.X) {
                qf4 qf4Var = this.R;
                if (qf4Var != null && qf4Var.f) {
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
            return ol.M(63.0f);
        }
        if (this.X) {
            return ol.M(56.0f);
        }
        int i3 = this.V;
        if (i3 == 0) {
            return ol.M(100.0f);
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
            MediaController.y().j0(MediaController.y().v0, f);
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
        qf4 qf4Var = this.R;
        if (qf4Var != null) {
            qf4Var.a();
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
            s87 s87Var = MediaController.y().v0;
            s87Var.b0 = f;
            s87Var.i0 = (int) (s87Var.L0() * f);
            p(true);
        }
    }

    public final boolean j() {
        if (this.Y && MediaController.y().G(this.I) && MediaController.y().v0 != null && MediaController.y().v0.m0 == this.E) {
            return true;
        }
        return false;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.Y || this.g0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = ol.M(36.0f);
            int M2 = ol.M(27.0f);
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
                qf4 qf4Var = this.R;
                if (qf4Var != null) {
                    TLRPC.Document document = qf4Var.b;
                    int i4 = qf4Var.a;
                    if (qf4Var.g) {
                        pe4.H(i4).g(document);
                        qf4Var.a();
                    } else if (!qf4Var.f) {
                        pe4.H(i4).Z(document, qf4Var.d, 2, 0);
                        qf4Var.a();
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
        qf4 qf4Var = this.R;
        if (qf4Var != null) {
            qf4Var.a();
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

    public final void o(defpackage.s87 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, defpackage.s87 r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm8.o(s87, org.telegram.tgnet.TLRPC$MessageMedia, s87, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.Y && this.I != null) {
            s87 s87Var = MediaController.y().v0;
            boolean j = j();
            this.a.a(j, z);
            if (s87Var != null && j) {
                i = s87Var.i0;
                b4a b4aVar = this.L;
                if (!b4aVar.e) {
                    b4aVar.g(s87Var.b0);
                    b4aVar.q = s87Var.g0;
                }
                b4aVar.i(s87Var);
            } else {
                i = 0;
            }
            if (this.h0 != i) {
                this.h0 = i;
                this.h = ol.l0(i, (int) this.J);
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
