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
public class ei6 extends View {
    public final Drawable H;
    public final Paint I;
    public boolean J;
    public y2c K;
    public final Paint L;
    public boolean M;
    public y2c N;
    public boolean O;
    public y2c P;
    public boolean Q;
    public final TextPaint R;
    public StaticLayout S;
    public float T;
    public float U;
    public boolean V;
    public boolean W;
    public int a;
    public final ImageReceiver a0;
    public int b;
    public boolean b0;
    public boolean c;
    public int c0;
    public boolean d;
    public di6 d0;
    public final float e;
    public float e0;
    public final int f;
    public float f0;
    public float g0;
    public final int h;
    public float h0;
    public int i0;
    public final RectF j0;
    public final RectF k0;
    private final Path l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public final RectF o0;
    public final hn p0;
    public final hn q0;
    public final TextPaint r;
    public final hn r0;
    public StaticLayout s;
    public final hn s0;
    public final hn t0;
    public final hn u0;
    public final hn v0;
    public float w;
    public final hn w0;
    public float x;
    public final RectF y;

    public ei6(Context context, float f) {
        super(context);
        this.c = true;
        this.n = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        this.y = new RectF(4.0f, 4.33f, 7.66f, 3.0f);
        this.I = new Paint(1);
        this.L = new Paint(1);
        this.R = new TextPaint(1);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a0 = imageReceiver;
        this.j0 = new RectF();
        this.k0 = new RectF();
        this.l0 = new Path();
        this.m0 = new Path();
        this.n0 = new RectF();
        this.o0 = new RectF();
        i83 i83Var = i83.h;
        this.p0 = new hn(this, 0L, 350L, i83Var);
        this.q0 = new hn(this, 0L, 350L, i83Var);
        this.r0 = new hn(this, 0L, 350L, i83Var);
        this.s0 = new hn(this, 0L, 350L, i83Var);
        this.t0 = new hn(this, 0L, 350L, i83Var);
        this.u0 = new hn(this, 0L, 350L, i83Var);
        this.v0 = new hn(this, 0L, 350L, i83Var);
        this.w0 = new hn(this, 0L, 350L, i83Var);
        this.e = f;
        imageReceiver.N0 = true;
        this.f = (int) (f * 3.0f);
        this.h = (int) (f * 1.0f);
        this.H = y40.e(context, 2131232804);
        textPaint.setTextSize(24.0f * f);
        textPaint.setTypeface(cm.q1("fonts/rcondensedbold.ttf"));
    }

    public final void a(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei6.a(android.graphics.Canvas):void");
    }

    public final void b(int i, di6 di6Var, boolean z) {
        this.a = i;
        if (this.d0 == di6Var && !z) {
            return;
        }
        this.d0 = di6Var;
        this.c = true;
        this.d = z;
        requestLayout();
    }

    public final void c(int i, int i2) {
        int i3 = -16777216;
        Drawable drawable = this.H;
        TextPaint textPaint = this.r;
        if (i == 0) {
            this.i0 = i2;
            if (cm.B(i2) < 0.721f) {
                i3 = -1;
            }
            textPaint.setColor(i3);
            drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
        } else if (i == 1) {
            this.i0 = -16777216;
            textPaint.setColor(-1);
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (i == 2) {
            this.i0 = 1275068416;
            textPaint.setColor(-1);
            drawable.setColorFilter(null);
        } else {
            this.i0 = -1;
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
        uo7 uo7Var;
        int f;
        boolean z;
        float f2;
        int i;
        float f3;
        int i2;
        int i3;
        qy5 c;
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
        qy5 i6;
        if (this.c && this.d0 != null) {
            boolean e = e();
            di6 di6Var = this.d0;
            int i7 = this.f;
            float f12 = this.e;
            if (e) {
                boolean isEmpty = TextUtils.isEmpty(di6Var.b);
                di6 di6Var2 = this.d0;
                if (isEmpty) {
                    str2 = di6Var2.c;
                } else {
                    str2 = di6Var2.b;
                }
                TLRPC.WebPage webPage = di6Var2.d;
                float f13 = (this.b - i7) - i7;
                this.f0 = 0.0f;
                this.e0 = 0.0f;
                this.g0 = 0.0f;
                int f14 = muc.f(ztc.h(this.a).f());
                vo7 vo7Var = ep7.s1(this.a).K3;
                String str3 = null;
                if (vo7Var != null && f14 >= 7) {
                    uo7Var = vo7Var.d(f14);
                } else {
                    uo7Var = null;
                }
                if (uo7Var == null) {
                    int[] iArr = j6c.l8;
                    f = j6c.v0(null, iArr[f14 % iArr.length], false);
                } else {
                    f = uo7Var.f();
                }
                this.L.setColor(f);
                this.f0 = (7.33f * f12) + this.f0;
                this.J = this.d0.f;
                y2c y2cVar = new y2c(str2, 16.0f, null);
                y2cVar.a.setTextSize(16.0f * f12);
                float f15 = 20.0f * f12;
                y2cVar.o(f13 - f15);
                this.K = y2cVar;
                this.e0 = Math.max(this.e0, Math.min(f15 + y2cVar.c, f13));
                float f16 = 7.0f * f12;
                this.f0 = this.K.h() + this.f0 + f16;
                if (webPage.photo == null && !ug7.P4(webPage.document)) {
                    z = false;
                } else {
                    z = true;
                }
                this.V = z;
                di6 di6Var3 = this.d0;
                boolean z3 = di6Var3.e;
                this.W = !z3;
                if (this.b0 && (di6Var3.a & 4) != 0) {
                    i = di6Var3.i;
                } else {
                    if (!z3) {
                        f2 = 48.0f;
                    } else {
                        f2 = (f13 / f12) - 40.0f;
                    }
                    i = ((int) f2) << 1;
                }
                ImageReceiver imageReceiver = this.a0;
                imageReceiver.p0((int) (4.0f * f12));
                TLRPC.Photo photo = webPage.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x = kj4.x(photo.sizes, 1, false, null, false);
                    f3 = 40.0f;
                    TLRPC.PhotoSize x2 = kj4.x(webPage.photo.sizes, (int) (i * f12), false, x, false);
                    if (x2 != null) {
                        i3 = x2.w;
                        i2 = x2.h;
                    } else {
                        i2 = 0;
                        i3 = 0;
                    }
                    qy5 i8 = qy5.i(x2, webPage.photo);
                    String o = nk4.o(i, i, "_");
                    if (this.b0) {
                        i6 = null;
                    } else {
                        i6 = qy5.i(x, webPage.photo);
                    }
                    if (!this.b0) {
                        str3 = nk4.o(i, i, "_");
                    }
                    imageReceiver.Y(i8, o, i6, str3, null, 0L, null, null, 0);
                } else {
                    f3 = 40.0f;
                    TLRPC.Document document = webPage.document;
                    if (document != null) {
                        TLRPC.PhotoSize x3 = kj4.x(document.thumbs, 1, false, null, false);
                        TLRPC.PhotoSize x4 = kj4.x(webPage.document.thumbs, (int) (i * f12), false, x3, false);
                        if (x4 != null) {
                            i3 = x4.w;
                            i2 = x4.h;
                        } else {
                            i2 = 0;
                            i3 = 0;
                        }
                        qy5 c2 = qy5.c(x4, webPage.document);
                        String o2 = nk4.o(i, i, "_");
                        if (this.b0) {
                            c = null;
                        } else {
                            c = qy5.c(x3, webPage.document);
                        }
                        if (!this.b0) {
                            str3 = nk4.o(i, i, "_");
                        }
                        imageReceiver.Y(c2, o2, c, str3, null, 0L, null, null, 0);
                    } else {
                        i2 = 0;
                        i3 = 0;
                    }
                }
                this.g0 = (5.66f * f12) + this.g0;
                boolean isEmpty2 = TextUtils.isEmpty(webPage.site_name);
                this.O = !isEmpty2;
                if (!isEmpty2) {
                    y2c y2cVar2 = new y2c(webPage.site_name, 14.0f, cm.o());
                    y2cVar2.a.setTextSize(f12 * 14.0f);
                    float f17 = f12 * f3;
                    float f18 = f13 - f17;
                    if (this.V && this.W) {
                        f10 = f12 * 60.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    y2cVar2.o((int) Math.ceil(f18 - f10));
                    this.P = y2cVar2;
                    float f19 = this.e0;
                    float f20 = f17 + y2cVar2.c;
                    if (this.V && this.W) {
                        f11 = f12 * 60.0f;
                    } else {
                        f11 = 0.0f;
                    }
                    this.e0 = Math.max(f19, Math.min(f20 + f11, f13));
                    this.g0 = (f12 * 2.66f) + this.P.h() + this.g0;
                    i4 = this.P.b.getLineCount();
                } else {
                    i4 = 0;
                }
                boolean isEmpty3 = TextUtils.isEmpty(webPage.title);
                this.M = !isEmpty3;
                if (!isEmpty3) {
                    y2c y2cVar3 = new y2c(webPage.title, 14.0f, cm.o());
                    y2cVar3.a.setTextSize(f12 * 14.0f);
                    float f21 = f12 * f3;
                    float f22 = f13 - f21;
                    f4 = 2.66f;
                    if (this.V && this.W) {
                        f8 = f12 * 60.0f;
                    } else {
                        f8 = 0.0f;
                    }
                    f5 = 14.0f;
                    y2cVar3.o((int) Math.ceil(f22 - f8));
                    this.N = y2cVar3;
                    float f23 = this.e0;
                    float f24 = f21 + y2cVar3.c;
                    if (this.V && this.W) {
                        f9 = 60.0f * f12;
                    } else {
                        f9 = 0.0f;
                    }
                    this.e0 = Math.max(f23, Math.min(f24 + f9, f13));
                    this.g0 = (f12 * 2.66f) + this.N.h() + this.g0;
                    i4 += this.N.b.getLineCount();
                } else {
                    f4 = 2.66f;
                    f5 = 14.0f;
                }
                boolean isEmpty4 = TextUtils.isEmpty(webPage.description);
                this.Q = !isEmpty4;
                if (!isEmpty4) {
                    TextPaint textPaint = this.R;
                    textPaint.setTextSize(f12 * f5);
                    String str4 = webPage.description;
                    float f25 = f12 * f3;
                    int ceil = (int) Math.ceil(Math.max(1.0f, f13 - f25));
                    if (this.V && this.W) {
                        i5 = 60;
                    } else {
                        i5 = 0;
                    }
                    int i9 = 3 - i4;
                    this.S = bf2.K1(str4, textPaint, ceil, (int) Math.ceil(Math.max(1.0f, f13 - ((40 + i5) * f12))), i9, 4);
                    this.T = 0.0f;
                    this.U = Float.MAX_VALUE;
                    for (int i10 = 0; i10 < this.S.getLineCount(); i10++) {
                        if (this.V && this.W && i10 < i9) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f26 = this.T;
                        float lineWidth = this.S.getLineWidth(i10);
                        if (z2) {
                            f7 = f12 * 48.0f;
                        } else {
                            f7 = 0.0f;
                        }
                        this.T = Math.max(f26, lineWidth + f7);
                        this.U = Math.min(this.U, this.S.getLineLeft(i10));
                    }
                    this.e0 = Math.max(this.e0, Math.min(f25 + this.T, f13));
                    this.g0 = (f12 * f4) + this.g0 + this.S.getHeight();
                }
                if (this.V && !this.W) {
                    if (i3 > 0 && i2 > 0) {
                        f6 = Math.min((Math.max(0.0f, this.e0 - (f12 * f3)) / i3) * i2, 200.0f * f12);
                        this.h0 = f6;
                    } else {
                        f6 = 120.0f * f12;
                        this.h0 = f6;
                    }
                    this.g0 = (f12 * f4) + this.g0 + f6;
                }
                float f27 = f16 + this.g0;
                this.g0 = f27;
                this.f0 = (f12 * 11.0f) + this.f0 + f27;
            } else {
                boolean isEmpty5 = TextUtils.isEmpty(di6Var.b);
                di6 di6Var4 = this.d0;
                if (isEmpty5) {
                    String str5 = di6Var4.c;
                    if (str5.startsWith("https://")) {
                        str5 = str5.substring(8);
                    }
                    str = str5.toUpperCase();
                } else {
                    str = di6Var4.b;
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
                this.e0 = (this.w * min) + ((rectF.left + 30.0f + 3.25f + rectF.right) * f12);
                this.f0 = Math.max(f12 * 30.0f, this.s.getHeight() * this.n) + ((rectF.top + rectF.bottom) * f12);
            }
            if (!this.d) {
                this.p0.f(this.J, true);
                this.r0.f(this.W, true);
                this.q0.f(this.V, true);
                this.u0.e(true, this.g0);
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
        di6 di6Var = this.d0;
        if (di6Var != null && di6Var.d != null) {
            return true;
        }
        return false;
    }

    public int getPhotoSide() {
        float f;
        if (this.W) {
            f = 48.0f;
        } else {
            int i = this.b;
            int i2 = this.f;
            f = (((i - i2) - i2) / this.e) - 40.0f;
        }
        return ((int) f) << 1;
    }

    public int getPreviewType() {
        return this.c0;
    }

    public float getRadius() {
        float f;
        float f2;
        if (e()) {
            f = 16.66f;
            f2 = this.e;
        } else {
            f = 0.2f;
            f2 = this.f0;
        }
        return f2 * f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0.J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        d();
        int i3 = this.f;
        int ceil = ((int) Math.ceil(this.e0)) + i3 + i3;
        int ceil2 = (int) Math.ceil(this.f0);
        int i4 = this.h;
        setMeasuredDimension(ceil, ceil2 + i4 + i4);
    }

    public void setMaxWidth(int i) {
        this.b = i;
        this.c = true;
    }

    public void setPreviewType(int i) {
        this.c0 = i;
        invalidate();
    }
}
