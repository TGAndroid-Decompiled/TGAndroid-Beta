package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class k76 extends View {
    public final Drawable E;
    public final Paint F;
    public boolean G;
    public enb H;
    public final Paint I;
    public boolean J;
    public enb K;
    public boolean L;
    public enb M;
    public boolean N;
    public final TextPaint O;
    public StaticLayout P;
    public float Q;
    public float R;
    public boolean S;
    public boolean T;
    public final ImageReceiver U;
    public boolean V;
    public int W;
    public int a;
    public j76 a0;
    public int b;
    public float b0;
    public boolean c;
    public float c0;
    public boolean d;
    public float d0;
    public final float e;
    public float e0;
    public final int f;
    public int f0;
    public final RectF g0;
    public final int h;
    public final RectF h0;
    private final Path i0;
    private final Path j0;
    public final RectF k0;
    public final RectF l0;
    public final lm m0;
    public float n;
    public final lm n0;
    public final lm o0;
    public final lm p0;
    public final lm q0;
    public final TextPaint r;
    public final lm r0;
    public StaticLayout s;
    public final lm s0;
    public final lm t0;
    public float w;
    public float x;
    public final RectF y;

    public k76(Context context, float f) {
        super(context);
        this.c = true;
        this.n = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        this.y = new RectF(4.0f, 4.33f, 7.66f, 3.0f);
        this.F = new Paint(1);
        this.I = new Paint(1);
        this.O = new TextPaint(1);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.U = imageReceiver;
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = new Path();
        this.k0 = new RectF();
        this.l0 = new RectF();
        t43 t43Var = t43.h;
        this.m0 = new lm(this, 0L, 350L, t43Var);
        this.n0 = new lm(this, 0L, 350L, t43Var);
        this.o0 = new lm(this, 0L, 350L, t43Var);
        this.p0 = new lm(this, 0L, 350L, t43Var);
        this.q0 = new lm(this, 0L, 350L, t43Var);
        this.r0 = new lm(this, 0L, 350L, t43Var);
        this.s0 = new lm(this, 0L, 350L, t43Var);
        this.t0 = new lm(this, 0L, 350L, t43Var);
        this.e = f;
        imageReceiver.K0 = true;
        this.f = (int) (f * 3.0f);
        this.h = (int) (f * 1.0f);
        this.E = b00.e(context, 2131232792);
        textPaint.setTextSize(24.0f * f);
        textPaint.setTypeface(gl.o1("fonts/rcondensedbold.ttf"));
    }

    public final void a(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k76.a(android.graphics.Canvas):void");
    }

    public final void b(int i, j76 j76Var, boolean z) {
        this.a = i;
        if (this.a0 == j76Var && !z) {
            return;
        }
        this.a0 = j76Var;
        this.c = true;
        this.d = z;
        requestLayout();
    }

    public final void c(int i, int i2) {
        int i3 = -16777216;
        Drawable drawable = this.E;
        TextPaint textPaint = this.r;
        if (i == 0) {
            this.f0 = i2;
            if (gl.B(i2) < 0.721f) {
                i3 = -1;
            }
            textPaint.setColor(i3);
            drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
        } else if (i == 1) {
            this.f0 = -16777216;
            textPaint.setColor(-1);
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (i == 2) {
            this.f0 = 1275068416;
            textPaint.setColor(-1);
            drawable.setColorFilter(null);
        } else {
            this.f0 = -1;
            textPaint.setColor(-13397548);
            drawable.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }

    public final void d() {
        String str;
        double d;
        float min;
        String str2;
        sd7 sd7Var;
        int f;
        boolean z;
        float f2;
        int i;
        float f3;
        int i2;
        int i3;
        io5 c;
        int i4;
        float f4;
        float f5;
        float f6;
        int i5;
        boolean z2;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        io5 i6;
        if (this.c && this.a0 != null) {
            boolean e = e();
            j76 j76Var = this.a0;
            int i7 = this.f;
            float f12 = this.e;
            if (e) {
                boolean isEmpty = TextUtils.isEmpty(j76Var.b);
                j76 j76Var2 = this.a0;
                if (isEmpty) {
                    str2 = j76Var2.c;
                } else {
                    str2 = j76Var2.b;
                }
                TLRPC.WebPage webPage = j76Var2.d;
                float f13 = (this.b - i7) - i7;
                this.c0 = 0.0f;
                this.b0 = 0.0f;
                this.d0 = 0.0f;
                int f14 = cec.f(pdc.h(this.a).f());
                td7 td7Var = ce7.s1(this.a).F3;
                String str3 = null;
                if (td7Var != null && f14 >= 7) {
                    sd7Var = td7Var.d(f14);
                } else {
                    sd7Var = null;
                }
                if (sd7Var == null) {
                    int[] iArr = pqb.r8;
                    f = pqb.w0(null, iArr[f14 % iArr.length], false);
                } else {
                    f = sd7Var.f();
                }
                this.I.setColor(f);
                this.c0 = (7.33f * f12) + this.c0;
                this.G = this.a0.f;
                enb enbVar = new enb(str2, 16.0f, null);
                enbVar.a.setTextSize(16.0f * f12);
                float f15 = 20.0f * f12;
                enbVar.o(f13 - f15);
                this.H = enbVar;
                this.b0 = Math.max(this.b0, Math.min(f15 + enbVar.c, f13));
                float f16 = 7.0f * f12;
                this.c0 = this.H.h() + this.c0 + f16;
                if (webPage.photo == null && !y57.J4(webPage.document)) {
                    z = false;
                } else {
                    z = true;
                }
                this.S = z;
                j76 j76Var3 = this.a0;
                boolean z3 = j76Var3.e;
                this.T = !z3;
                if (this.V && (j76Var3.a & 4) != 0) {
                    i = j76Var3.i;
                } else {
                    if (!z3) {
                        f2 = 48.0f;
                    } else {
                        f2 = (f13 / f12) - 40.0f;
                    }
                    i = ((int) f2) << 1;
                }
                ImageReceiver imageReceiver = this.U;
                imageReceiver.q0((int) (4.0f * f12));
                TLRPC.Photo photo = webPage.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x = tc4.x(photo.sizes, 1, false, null, false);
                    f3 = 40.0f;
                    TLRPC.PhotoSize x2 = tc4.x(webPage.photo.sizes, (int) (i * f12), false, x, false);
                    if (x2 != null) {
                        i3 = x2.w;
                        i2 = x2.h;
                    } else {
                        i2 = 0;
                        i3 = 0;
                    }
                    io5 i8 = io5.i(x2, webPage.photo);
                    String m = me4.m(i, i, "_");
                    if (this.V) {
                        i6 = null;
                    } else {
                        i6 = io5.i(x, webPage.photo);
                    }
                    if (!this.V) {
                        str3 = me4.m(i, i, "_");
                    }
                    imageReceiver.Z(i8, m, i6, str3, null, 0L, null, null, 0);
                } else {
                    f3 = 40.0f;
                    TLRPC.Document document = webPage.document;
                    if (document != null) {
                        TLRPC.PhotoSize x3 = tc4.x(document.thumbs, 1, false, null, false);
                        TLRPC.PhotoSize x4 = tc4.x(webPage.document.thumbs, (int) (i * f12), false, x3, false);
                        if (x4 != null) {
                            i3 = x4.w;
                            i2 = x4.h;
                        } else {
                            i2 = 0;
                            i3 = 0;
                        }
                        io5 c2 = io5.c(x4, webPage.document);
                        String m2 = me4.m(i, i, "_");
                        if (this.V) {
                            c = null;
                        } else {
                            c = io5.c(x3, webPage.document);
                        }
                        if (!this.V) {
                            str3 = me4.m(i, i, "_");
                        }
                        imageReceiver.Z(c2, m2, c, str3, null, 0L, null, null, 0);
                    } else {
                        i2 = 0;
                        i3 = 0;
                    }
                }
                this.d0 = (5.66f * f12) + this.d0;
                boolean isEmpty2 = TextUtils.isEmpty(webPage.site_name);
                this.L = !isEmpty2;
                if (!isEmpty2) {
                    enb enbVar2 = new enb(webPage.site_name, 14.0f, gl.o());
                    enbVar2.a.setTextSize(f12 * 14.0f);
                    float f17 = f12 * f3;
                    float f18 = f13 - f17;
                    if (this.S && this.T) {
                        f10 = f12 * 60.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    enbVar2.o((int) Math.ceil(f18 - f10));
                    this.M = enbVar2;
                    float f19 = this.b0;
                    float f20 = f17 + enbVar2.c;
                    if (this.S && this.T) {
                        f11 = f12 * 60.0f;
                    } else {
                        f11 = 0.0f;
                    }
                    this.b0 = Math.max(f19, Math.min(f20 + f11, f13));
                    this.d0 = (f12 * 2.66f) + this.M.h() + this.d0;
                    i4 = this.M.b.getLineCount();
                } else {
                    i4 = 0;
                }
                boolean isEmpty3 = TextUtils.isEmpty(webPage.title);
                this.J = !isEmpty3;
                if (!isEmpty3) {
                    enb enbVar3 = new enb(webPage.title, 14.0f, gl.o());
                    enbVar3.a.setTextSize(f12 * 14.0f);
                    float f21 = f12 * f3;
                    float f22 = f13 - f21;
                    f4 = 2.66f;
                    if (this.S && this.T) {
                        f8 = f12 * 60.0f;
                    } else {
                        f8 = 0.0f;
                    }
                    f5 = 14.0f;
                    enbVar3.o((int) Math.ceil(f22 - f8));
                    this.K = enbVar3;
                    float f23 = this.b0;
                    float f24 = f21 + enbVar3.c;
                    if (this.S && this.T) {
                        f9 = 60.0f * f12;
                    } else {
                        f9 = 0.0f;
                    }
                    this.b0 = Math.max(f23, Math.min(f24 + f9, f13));
                    this.d0 = (f12 * 2.66f) + this.K.h() + this.d0;
                    i4 += this.K.b.getLineCount();
                } else {
                    f4 = 2.66f;
                    f5 = 14.0f;
                }
                boolean isEmpty4 = TextUtils.isEmpty(webPage.description);
                this.N = !isEmpty4;
                if (!isEmpty4) {
                    TextPaint textPaint = this.O;
                    textPaint.setTextSize(f12 * f5);
                    String str4 = webPage.description;
                    float f25 = f12 * f3;
                    int ceil = (int) Math.ceil(Math.max(1.0f, f13 - f25));
                    if (this.S && this.T) {
                        i5 = 60;
                    } else {
                        i5 = 0;
                    }
                    int i9 = 3 - i4;
                    this.P = ec2.K1(str4, textPaint, ceil, (int) Math.ceil(Math.max(1.0f, f13 - ((40 + i5) * f12))), i9, 4);
                    this.Q = 0.0f;
                    this.R = Float.MAX_VALUE;
                    for (int i10 = 0; i10 < this.P.getLineCount(); i10++) {
                        if (this.S && this.T && i10 < i9) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f26 = this.Q;
                        float lineWidth = this.P.getLineWidth(i10);
                        if (z2) {
                            f7 = f12 * 48.0f;
                        } else {
                            f7 = 0.0f;
                        }
                        this.Q = Math.max(f26, lineWidth + f7);
                        this.R = Math.min(this.R, this.P.getLineLeft(i10));
                    }
                    this.b0 = Math.max(this.b0, Math.min(f25 + this.Q, f13));
                    this.d0 = (f12 * f4) + this.d0 + this.P.getHeight();
                }
                if (this.S && !this.T) {
                    if (i3 > 0 && i2 > 0) {
                        f6 = Math.min((Math.max(0.0f, this.b0 - (f12 * f3)) / i3) * i2, 200.0f * f12);
                        this.e0 = f6;
                    } else {
                        f6 = 120.0f * f12;
                        this.e0 = f6;
                    }
                    this.d0 = (f12 * f4) + this.d0 + f6;
                }
                float f27 = f16 + this.d0;
                this.d0 = f27;
                this.c0 = (f12 * 11.0f) + this.c0 + f27;
            } else {
                boolean isEmpty5 = TextUtils.isEmpty(j76Var.b);
                j76 j76Var4 = this.a0;
                if (isEmpty5) {
                    String str5 = j76Var4.c;
                    if (str5.startsWith("https://")) {
                        str5 = str5.substring(8);
                    }
                    str = str5.toUpperCase();
                } else {
                    str = j76Var4.b;
                }
                RectF rectF = this.y;
                float f28 = ((this.b - i7) - i7) - ((((rectF.left + 30.0f) + 3.25f) + rectF.right) * f12);
                this.n = 1.0f;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                TextPaint textPaint2 = this.r;
                this.s = new StaticLayout(TextUtils.ellipsize(str, textPaint2, (int) Math.ceil(d), truncateAt), textPaint2, (int) Math.ceil(f28), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.w = 0.0f;
                this.x = Float.MAX_VALUE;
                for (int i11 = 0; i11 < this.s.getLineCount(); i11++) {
                    this.w = Math.max(this.w, this.s.getLineWidth(i11));
                    this.x = Math.min(this.x, this.s.getLineLeft(i11));
                }
                if (this.s.getLineCount() > 2) {
                    min = 0.3f;
                    this.n = 0.3f;
                } else {
                    min = Math.min(1.0f, f28 / this.w);
                    this.n = min;
                }
                this.b0 = (this.w * min) + ((rectF.left + 30.0f + 3.25f + rectF.right) * f12);
                this.c0 = Math.max(f12 * 30.0f, this.s.getHeight() * this.n) + ((rectF.top + rectF.bottom) * f12);
            }
            if (!this.d) {
                this.m0.f(this.G, true);
                this.o0.f(this.T, true);
                this.n0.f(this.S, true);
                this.r0.e(true, this.d0);
            } else {
                invalidate();
            }
            this.c = false;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a(canvas);
    }

    public final boolean e() {
        j76 j76Var = this.a0;
        if (j76Var != null && j76Var.d != null) {
            return true;
        }
        return false;
    }

    public int getPhotoSide() {
        float f;
        if (this.T) {
            f = 48.0f;
        } else {
            int i = this.b;
            int i2 = this.f;
            f = (((i - i2) - i2) / this.e) - 40.0f;
        }
        return ((int) f) << 1;
    }

    public int getPreviewType() {
        return this.W;
    }

    public float getRadius() {
        float f;
        float f2;
        if (e()) {
            f = 16.66f;
            f2 = this.e;
        } else {
            f = 0.2f;
            f2 = this.c0;
        }
        return f2 * f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U.K();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        d();
        int i3 = this.f;
        int ceil = ((int) Math.ceil(this.b0)) + i3 + i3;
        int ceil2 = (int) Math.ceil(this.c0);
        int i4 = this.h;
        setMeasuredDimension(ceil, ceil2 + i4 + i4);
    }

    public void setMaxWidth(int i) {
        this.b = i;
        this.c = true;
    }

    public void setPreviewType(int i) {
        this.W = i;
        invalidate();
    }
}
