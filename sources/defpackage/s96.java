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
public class s96 extends View {
    public final Drawable H;
    public final Paint I;
    public boolean J;
    public ore K;
    public final Paint L;
    public boolean M;
    public ore N;
    public boolean O;
    public ore P;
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
    public r96 d0;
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
    public final un p0;
    public final un q0;
    public final TextPaint r;
    public final un r0;
    public StaticLayout s;
    public final un s0;
    public final un t0;
    public final un u0;
    public final un v0;
    public float w;
    public final un w0;
    public float x;
    public final RectF y;

    public s96(Context context, float f) {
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
        t43 t43Var = t43.h;
        this.p0 = new un(this, 0L, 350L, t43Var);
        this.q0 = new un(this, 0L, 350L, t43Var);
        this.r0 = new un(this, 0L, 350L, t43Var);
        this.s0 = new un(this, 0L, 350L, t43Var);
        this.t0 = new un(this, 0L, 350L, t43Var);
        this.u0 = new un(this, 0L, 350L, t43Var);
        this.v0 = new un(this, 0L, 350L, t43Var);
        this.w0 = new un(this, 0L, 350L, t43Var);
        this.e = f;
        imageReceiver.N0 = true;
        this.f = (int) (f * 3.0f);
        this.h = (int) (f * 1.0f);
        this.H = c50.e(context, 2131232805);
        textPaint.setTextSize(24.0f * f);
        textPaint.setTypeface(pm.r1("fonts/rcondensedbold.ttf"));
    }

    public final void a(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s96.a(android.graphics.Canvas):void");
    }

    public final void b(int i, r96 r96Var, boolean z) {
        this.a = i;
        if (this.d0 == r96Var && !z) {
            return;
        }
        this.d0 = r96Var;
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
            if (pm.B(i2) < 0.721f) {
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
        wf7 wf7Var;
        int f;
        boolean z;
        float f2;
        int i;
        float f3;
        int i2;
        int i3;
        tq5 d2;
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
        tq5 j;
        if (this.c && this.d0 != null) {
            boolean e = e();
            r96 r96Var = this.d0;
            int i6 = this.f;
            float f12 = this.e;
            if (e) {
                boolean isEmpty = TextUtils.isEmpty(r96Var.b);
                r96 r96Var2 = this.d0;
                if (isEmpty) {
                    str2 = r96Var2.c;
                } else {
                    str2 = r96Var2.b;
                }
                tcd tcdVar = r96Var2.d;
                float f13 = (this.b - i6) - i6;
                this.f0 = 0.0f;
                this.e0 = 0.0f;
                this.g0 = 0.0f;
                int f14 = iif.f(zhf.h(this.a).f());
                a01 a01Var = gg7.w1(this.a).K3;
                String str3 = null;
                if (a01Var != null && f14 >= 7) {
                    wf7Var = a01Var.g(f14);
                } else {
                    wf7Var = null;
                }
                if (wf7Var == null) {
                    int[] iArr = ave.l8;
                    f = ave.v0(null, iArr[f14 % iArr.length], false);
                } else {
                    f = wf7Var.f();
                }
                this.L.setColor(f);
                this.f0 = (7.33f * f12) + this.f0;
                this.J = this.d0.f;
                ore oreVar = new ore(str2, 16.0f, null);
                oreVar.a.setTextSize(16.0f * f12);
                float f15 = 20.0f * f12;
                oreVar.o(f13 - f15);
                this.K = oreVar;
                this.e0 = Math.max(this.e0, Math.min(f15 + oreVar.c, f13));
                float f16 = 7.0f * f12;
                this.f0 = this.K.h() + this.f0 + f16;
                if (tcdVar.photo == null && !z77.Y4(tcdVar.document)) {
                    z = false;
                } else {
                    z = true;
                }
                this.V = z;
                r96 r96Var3 = this.d0;
                boolean z3 = r96Var3.e;
                this.W = !z3;
                if (this.b0 && (r96Var3.a & 4) != 0) {
                    i = r96Var3.i;
                } else {
                    if (!z3) {
                        f2 = 48.0f;
                    } else {
                        f2 = (f13 / f12) - 40.0f;
                    }
                    i = ((int) f2) << 1;
                }
                ImageReceiver imageReceiver = this.a0;
                imageReceiver.o0((int) (4.0f * f12));
                TLRPC.Photo photo = tcdVar.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y = le4.y(photo.sizes, 1, false, null, false);
                    f3 = 40.0f;
                    TLRPC.PhotoSize y2 = le4.y(tcdVar.photo.sizes, (int) (i * f12), false, y, false);
                    if (y2 != null) {
                        i3 = y2.w;
                        i2 = y2.h;
                    } else {
                        i2 = 0;
                        i3 = 0;
                    }
                    tq5 j2 = tq5.j(y2, tcdVar.photo);
                    String p = of4.p(i, i, "_");
                    if (this.b0) {
                        j = null;
                    } else {
                        j = tq5.j(y, tcdVar.photo);
                    }
                    if (!this.b0) {
                        str3 = of4.p(i, i, "_");
                    }
                    imageReceiver.X(j2, p, j, str3, null, 0L, null, null, 0);
                } else {
                    f3 = 40.0f;
                    TLRPC.Document document = tcdVar.document;
                    if (document != null) {
                        TLRPC.PhotoSize y3 = le4.y(document.thumbs, 1, false, null, false);
                        TLRPC.PhotoSize y4 = le4.y(tcdVar.document.thumbs, (int) (i * f12), false, y3, false);
                        if (y4 != null) {
                            i3 = y4.w;
                            i2 = y4.h;
                        } else {
                            i2 = 0;
                            i3 = 0;
                        }
                        tq5 d3 = tq5.d(y4, tcdVar.document);
                        String p2 = of4.p(i, i, "_");
                        if (this.b0) {
                            d2 = null;
                        } else {
                            d2 = tq5.d(y3, tcdVar.document);
                        }
                        if (!this.b0) {
                            str3 = of4.p(i, i, "_");
                        }
                        imageReceiver.X(d3, p2, d2, str3, null, 0L, null, null, 0);
                    } else {
                        i2 = 0;
                        i3 = 0;
                    }
                }
                this.g0 = (5.66f * f12) + this.g0;
                boolean isEmpty2 = TextUtils.isEmpty(tcdVar.site_name);
                this.O = !isEmpty2;
                if (!isEmpty2) {
                    ore oreVar2 = new ore(tcdVar.site_name, 14.0f, pm.o());
                    oreVar2.a.setTextSize(f12 * 14.0f);
                    float f17 = f12 * f3;
                    float f18 = f13 - f17;
                    if (this.V && this.W) {
                        f10 = f12 * 60.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    oreVar2.o((int) Math.ceil(f18 - f10));
                    this.P = oreVar2;
                    float f19 = this.e0;
                    float f20 = f17 + oreVar2.c;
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
                boolean isEmpty3 = TextUtils.isEmpty(tcdVar.title);
                this.M = !isEmpty3;
                if (!isEmpty3) {
                    ore oreVar3 = new ore(tcdVar.title, 14.0f, pm.o());
                    oreVar3.a.setTextSize(f12 * 14.0f);
                    float f21 = f12 * f3;
                    float f22 = f13 - f21;
                    f4 = 2.66f;
                    if (this.V && this.W) {
                        f8 = f12 * 60.0f;
                    } else {
                        f8 = 0.0f;
                    }
                    f5 = 14.0f;
                    oreVar3.o((int) Math.ceil(f22 - f8));
                    this.N = oreVar3;
                    float f23 = this.e0;
                    float f24 = f21 + oreVar3.c;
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
                boolean isEmpty4 = TextUtils.isEmpty(tcdVar.description);
                this.Q = !isEmpty4;
                if (!isEmpty4) {
                    TextPaint textPaint = this.R;
                    textPaint.setTextSize(f12 * f5);
                    String str4 = tcdVar.description;
                    float f25 = f12 * f3;
                    int ceil = (int) Math.ceil(Math.max(1.0f, f13 - f25));
                    if (this.V && this.W) {
                        i5 = 60;
                    } else {
                        i5 = 0;
                    }
                    int i7 = 3 - i4;
                    this.S = hc2.Q1(str4, textPaint, ceil, (int) Math.ceil(Math.max(1.0f, f13 - ((40 + i5) * f12))), i7, 4);
                    this.T = 0.0f;
                    this.U = Float.MAX_VALUE;
                    for (int i8 = 0; i8 < this.S.getLineCount(); i8++) {
                        if (this.V && this.W && i8 < i7) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f26 = this.T;
                        float lineWidth = this.S.getLineWidth(i8);
                        if (z2) {
                            f7 = f12 * 48.0f;
                        } else {
                            f7 = 0.0f;
                        }
                        this.T = Math.max(f26, lineWidth + f7);
                        this.U = Math.min(this.U, this.S.getLineLeft(i8));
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
                boolean isEmpty5 = TextUtils.isEmpty(r96Var.b);
                r96 r96Var4 = this.d0;
                if (isEmpty5) {
                    String str5 = r96Var4.c;
                    if (str5.startsWith("https://")) {
                        str5 = str5.substring(8);
                    }
                    str = str5.toUpperCase();
                } else {
                    str = r96Var4.b;
                }
                RectF rectF = this.y;
                float f28 = ((this.b - i6) - i6) - ((((rectF.left + 30.0f) + 3.25f) + rectF.right) * f12);
                this.n = 1.0f;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                TextPaint textPaint2 = this.r;
                this.s = new StaticLayout(TextUtils.ellipsize(str, textPaint2, (int) Math.ceil(d), truncateAt), textPaint2, (int) Math.ceil(f28), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.w = 0.0f;
                this.x = Float.MAX_VALUE;
                for (int i9 = 0; i9 < this.s.getLineCount(); i9++) {
                    this.w = Math.max(this.w, this.s.getLineWidth(i9));
                    this.x = Math.min(this.x, this.s.getLineLeft(i9));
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
                this.p0.g(this.J, true);
                this.r0.g(this.W, true);
                this.q0.g(this.V, true);
                this.u0.f(true, this.g0);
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
        r96 r96Var = this.d0;
        if (r96Var != null && r96Var.d != null) {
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
