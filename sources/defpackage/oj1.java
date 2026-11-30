package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.VelocityTracker;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oj1 {
    public boolean A;
    public float B;
    public VelocityTracker C;
    public final uy9 D;
    public nj1 E;
    public lj1 F;
    public final fc2 a;
    public int b;
    public long c;
    public a77 d;
    public long e;
    public StaticLayout g;
    public float h;
    public float i;
    public int j;
    public float n;
    public float o;
    public dd6 r;
    public final mm t;
    public mob u;
    public final w41 x;
    public boolean z;
    public final TextPaint f = new TextPaint(1);
    public final Paint k = new Paint(1);
    private final Path l = new Path();
    public int m = hl.M(66.0f);
    public final ArrayList p = new ArrayList();
    private final Path q = new Path();
    public final RectF v = new RectF();
    public final RectF w = new RectF();
    public final Paint y = new Paint(1);
    public boolean s = true;

    public oj1(fc2 fc2Var) {
        this.a = fc2Var;
        this.D = new uy9(fc2Var.getContext(), null);
        this.x = new w41(fc2Var);
        this.t = new mm(350L, fc2Var, v43.h);
    }

    public final boolean a(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj1.a(android.view.MotionEvent):boolean");
    }

    public final void b() {
        uy9 uy9Var = this.D;
        if (uy9Var.b()) {
            float f = uy9Var.j;
            this.n = f;
            this.n = Utilities.i(f, this.o - (this.v.width() - hl.M(14.0f)), 0.0f);
            this.a.r2();
        }
    }

    public final void c(Canvas canvas) {
        float f;
        float f2;
        float max;
        int i;
        float f3;
        float f4;
        float f5;
        float f6;
        Canvas canvas2;
        float f7;
        ArrayList arrayList;
        float f8;
        float f9;
        RectF rectF;
        float f10;
        int i2;
        int i3;
        float f11;
        int i4;
        int i5;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        boolean z;
        float f17;
        int i6;
        boolean z2;
        float[] fArr;
        float f18;
        float f19;
        float f20;
        fc2 fc2Var = this.a;
        mc2 mc2Var = fc2Var.vb;
        if (this.d != null) {
            b();
            float f21 = 0.0f;
            if (this.g != null) {
                canvas.save();
                float width = (fc2Var.getWidth() - this.g.getWidth()) / 2.0f;
                RectF rectF2 = hl.P;
                rectF2.set((this.h + width) - hl.M(8.66f), hl.M(4.0f), this.i + width + hl.M(8.66f), hl.M(10.66f) + this.j);
                fc2Var.w1(canvas, rectF2, hl.M(11.0f));
                canvas.translate(width, hl.M(7.33f));
                this.f.setColor(xrb.v0(xrb.Zc, fc2Var.dc));
                this.g.draw(canvas);
                canvas.restore();
                f = hl.M(10.66f) + this.j + 0.0f;
            } else {
                f = 0.0f;
            }
            if (mc2Var.M2) {
                if (d()) {
                    f2 = mc2Var.L1;
                } else {
                    f2 = 1.0f - mc2Var.L1;
                }
            } else if (d()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            float i7 = Utilities.i((f2 - 0.3f) / 0.7f, 1.0f, 0.0f);
            if (i7 > 0.0f) {
                int width2 = fc2Var.getWidth() - hl.M(18.0f);
                if (width2 > hl.M(441.0f)) {
                    max = hl.M(66.0f);
                } else {
                    max = Math.max((width2 / 4.5f) - hl.M(9.0f), hl.M(66.0f));
                }
                this.m = (int) max;
                ArrayList arrayList2 = this.p;
                int i8 = 1;
                this.o = ((arrayList2.size() - 1) * hl.M(9.0f)) + (arrayList2.size() * i);
                int min = (int) Math.min(width2, this.m * 6.5f);
                RectF rectF3 = this.v;
                rectF3.set((fc2Var.getWidth() - min) / 2.0f, hl.M(10.0f) + f, (fc2Var.getWidth() + min) / 2.0f, f + hl.M(138.0f));
                this.n = Utilities.i(this.n, this.o - (rectF3.width() - hl.M(14.0f)), 0.0f);
                if (Math.abs(i7 - (-1.0f)) < 0.001f) {
                    f6 = 2.0f;
                    f5 = 9.0f;
                    f3 = 6.0f;
                    f4 = 8.0f;
                } else {
                    float M = hl.M(16.66f) * 2.0f;
                    float f22 = rectF3.bottom;
                    f3 = 6.0f;
                    this.l.rewind();
                    RectF rectF4 = hl.P;
                    f4 = 8.0f;
                    float f23 = rectF3.left;
                    f5 = 9.0f;
                    float f24 = rectF3.top;
                    f6 = 2.0f;
                    rectF4.set(f23, f24, f23 + M, f24 + M);
                    this.l.arcTo(rectF4, -90.0f, -90.0f);
                    float f25 = rectF3.left;
                    float f26 = f22 - M;
                    rectF4.set(f25, f26, f25 + M, f22);
                    this.l.arcTo(rectF4, -180.0f, -90.0f);
                    float f27 = rectF3.right;
                    rectF4.set(f27 - M, f26, f27, f22);
                    this.l.arcTo(rectF4, -270.0f, -90.0f);
                    float f28 = rectF3.right;
                    float f29 = rectF3.top;
                    rectF4.set(f28 - M, f29, f28, M + f29);
                    this.l.arcTo(rectF4, 0.0f, -90.0f);
                    this.l.lineTo(rectF3.centerX() + hl.M(8.0f), rectF3.top);
                    this.l.lineTo(rectF3.centerX(), rectF3.top - hl.M(6.0f));
                    this.l.lineTo(rectF3.centerX() - hl.M(8.0f), rectF3.top);
                    this.l.close();
                }
                canvas.save();
                float f30 = (i7 * 0.6f) + 0.4f;
                canvas.scale(f30, f30, rectF3.centerX(), rectF3.top - hl.M(f3));
                int v0 = xrb.v0(xrb.ra, fc2Var.dc);
                Paint paint = this.k;
                paint.setColor(v0);
                paint.setAlpha((int) (i7 * 255.0f));
                paint.setShadowLayer(hl.O(1.0f), 0.0f, hl.O(0.33f), fn2.o(-16777216, (int) (27.0f * i7)));
                canvas.drawPath(this.l, paint);
                canvas.clipPath(this.l);
                mob mobVar = this.u;
                if (mobVar != null) {
                    f7 = 20.0f;
                    arrayList = arrayList2;
                    mobVar.c(rectF3.left + hl.M(17.0f), rectF3.top + hl.M(20.0f), i7, xrb.v0(xrb.G6, fc2Var.dc), canvas);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    f7 = 20.0f;
                    arrayList = arrayList2;
                }
                float d = this.t.d(this.s);
                float M2 = (rectF3.left + hl.M(7.0f)) - this.n;
                float M3 = hl.M(f5) + this.m;
                int floor = (int) Math.floor(((rectF3.left - min) - M2) / M3);
                int ceil = (int) Math.ceil((rectF3.right - M2) / M3);
                boolean z3 = false;
                if (d < 1.0f) {
                    int max2 = Math.max(0, floor);
                    float f31 = 0.1f;
                    while (max2 < Math.min(ceil + 1, arrayList.size())) {
                        nj1 nj1Var = (nj1) arrayList.get(max2);
                        canvas2.save();
                        float f32 = f21;
                        canvas2.translate((max2 * M3) + M2, rectF3.bottom - hl.M(99.0f));
                        int i9 = this.m;
                        float f33 = (1.0f - d) * i7;
                        rb0[] rb0VarArr = nj1Var.b;
                        boolean z4 = nj1Var.g;
                        boolean z5 = z3;
                        Drawable drawable = nj1Var.h;
                        int i10 = i8;
                        ImageReceiver[] imageReceiverArr = nj1Var.c;
                        float f34 = M3;
                        fc2 fc2Var2 = nj1Var.a;
                        int i11 = floor;
                        w41 w41Var = nj1Var.n;
                        int i12 = ceil;
                        mob mobVar2 = nj1Var.k;
                        int i13 = max2;
                        Paint paint2 = nj1Var.j;
                        canvas2.save();
                        float a = w41Var.a(0.075f);
                        float f35 = i9;
                        float f36 = f35 / f6;
                        canvas2.scale(a, a, f36, hl.M(99.0f) / f6);
                        Paint paint3 = nj1Var.i;
                        paint3.setStrokeWidth(hl.M(2.66f));
                        paint3.setColor(xrb.v0(xrb.ra, fc2Var2.dc));
                        int length = imageReceiverArr.length - 1;
                        while (length >= 0) {
                            int i14 = length;
                            float length2 = (f36 - (((imageReceiverArr.length - 1) * hl.M(7.0f)) / f6)) + (hl.M(7.0f) * i14);
                            float M4 = (hl.M(54.0f) / f6) + hl.M(10.0f);
                            ArrayList arrayList3 = arrayList;
                            RectF rectF5 = rectF3;
                            if (imageReceiverArr.length > i10) {
                                canvas2.drawCircle(length2, M4, hl.M(54.0f) / f6, paint3);
                            }
                            imageReceiverArr[i14].i0(length2 - (hl.M(54.0f) / f6), M4 - (hl.M(54.0f) / f6), hl.M(54.0f), hl.M(54.0f));
                            imageReceiverArr[i14].setAlpha(f33);
                            imageReceiverArr[i14].h(canvas2, null);
                            length = i14 - 1;
                            arrayList = arrayList3;
                            rectF3 = rectF5;
                            fc2Var = fc2Var;
                            i10 = 1;
                        }
                        fc2 fc2Var3 = fc2Var;
                        ArrayList arrayList4 = arrayList;
                        RectF rectF6 = rectF3;
                        if (mobVar2 != null) {
                            mobVar2.p = i9 - hl.M(32.0f);
                            if (drawable != null) {
                                f16 = 17.0f;
                            } else {
                                f16 = f4;
                            }
                            float j = mobVar2.j() + hl.M(f16);
                            float M5 = hl.M(1.0f) + hl.M(54.0f) + hl.M(10.0f);
                            f10 = 32.0f;
                            i2 = 2;
                            hl.P.set((f35 - j) / f6, M5 - hl.M(14.33f), (f35 + j) / f6, M5);
                            if (!nj1Var.m) {
                                if (z4) {
                                    paint2.setColor(xrb.v(xrb.v0(xrb.ra, fc2Var2.dc), xrb.p1(0.85f, xrb.v0(xrb.y6, fc2Var2.dc))));
                                    nj1Var.m = true;
                                } else {
                                    Drawable drawable2 = imageReceiverArr[z5 ? 1 : 0].n0;
                                    if (drawable2 instanceof BitmapDrawable) {
                                        Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                        try {
                                            int pixel = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() - 2);
                                            fArr = new float[3];
                                            fn2.c(Color.red(pixel), Color.green(pixel), Color.blue(pixel), fArr);
                                            f18 = fArr[1];
                                        } catch (Exception e) {
                                            z2 = true;
                                            ed4.g(e, true);
                                        }
                                        if (f18 > 0.05f && f18 < 0.95f) {
                                            float f37 = fArr[2];
                                            if (f37 > 0.02f && f37 < 0.98f) {
                                                fArr[1] = 0.25f;
                                                if (xrb.I.o()) {
                                                    f20 = 0.35f;
                                                } else {
                                                    f20 = 0.65f;
                                                }
                                                fArr[2] = f20;
                                                paint2.setColor(fn2.a(fArr));
                                                z2 = true;
                                                nj1Var.m = z2;
                                            }
                                        }
                                        fArr[1] = f32;
                                        if (xrb.I.o()) {
                                            f19 = 0.38f;
                                        } else {
                                            f19 = 0.7f;
                                        }
                                        fArr[2] = f19;
                                        paint2.setColor(fn2.a(fArr));
                                        z2 = true;
                                        nj1Var.m = z2;
                                    } else if (!nj1Var.l) {
                                        try {
                                            int b = rb0VarArr[z5 ? 1 : 0].b();
                                            rb0 rb0Var = rb0VarArr[z5 ? 1 : 0];
                                            boolean z6 = rb0Var.g;
                                            int i15 = rb0Var.e;
                                            if (z6) {
                                                f17 = 0.95f;
                                                vrb i16 = xrb.I.i(z5);
                                                wrb wrbVar = xrb.I;
                                                if (i16 != null) {
                                                    i6 = i16.c;
                                                } else {
                                                    i6 = 0;
                                                }
                                                i15 = xrb.B(wrbVar, i6, i15);
                                            } else {
                                                f17 = 0.95f;
                                            }
                                            int f38 = fn2.f(0.5f, b, i15);
                                            float[] fArr2 = new float[3];
                                            fn2.c(Color.red(f38), Color.green(f38), Color.blue(f38), fArr2);
                                            float f39 = fArr2[1];
                                            if (f39 > 0.05f && f39 < f17) {
                                                fArr2[1] = Utilities.i(f39 - 0.06f, 0.4f, f32);
                                                fArr2[2] = Utilities.i(fArr2[2] - 0.08f, 0.5f, 0.2f);
                                            } else {
                                                fArr2[2] = Utilities.i(fArr2[2] - f31, 0.6f, 0.3f);
                                            }
                                            paint2.setColor(fn2.a(fArr2));
                                            z = true;
                                        } catch (Exception e2) {
                                            z = true;
                                            ed4.g(e2, true);
                                        }
                                        nj1Var.l = z;
                                    }
                                }
                            }
                            RectF rectF7 = hl.P;
                            canvas2.drawRoundRect(rectF7, hl.M(f4), hl.M(f4), paint2);
                            rectF7.inset((-hl.M(1.0f)) / f6, (-hl.M(1.0f)) / f6);
                            paint3.setStrokeWidth(hl.M(1.0f));
                            canvas2.drawRoundRect(rectF7, hl.M(f4), hl.M(f4), paint3);
                        } else {
                            f10 = 32.0f;
                            i2 = 2;
                        }
                        canvas2.restore();
                        int i17 = this.m;
                        TextPaint textPaint = nj1Var.d;
                        canvas2.save();
                        float a2 = w41Var.a(0.075f);
                        float f40 = i17;
                        canvas2.scale(a2, a2, f40 / f6, hl.M(99.0f) / f6);
                        StaticLayout staticLayout = nj1Var.f;
                        if (staticLayout == null || staticLayout.getWidth() != i17) {
                            CharSequence charSequence = nj1Var.e;
                            nj1Var.f = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i17).setMaxLines(i2).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(0).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
                        }
                        if (nj1Var.f != null) {
                            canvas2.save();
                            canvas2.translate((i17 - nj1Var.f.getWidth()) / f6, hl.M(66.33f));
                            i3 = 1;
                            if (imageReceiverArr.length <= 1) {
                                textPaint.setColor(xrb.v0(xrb.Vc, fc2Var2.dc));
                            } else {
                                textPaint.setColor(xrb.v0(xrb.y6, fc2Var2.dc));
                            }
                            textPaint.setAlpha((int) (textPaint.getAlpha() * f33));
                            nj1Var.f.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = 1;
                        }
                        if (mobVar2 != null) {
                            mobVar2.p = i17 - hl.M(f10);
                            if (drawable != null) {
                                f12 = 17.0f;
                            } else {
                                f12 = f4;
                            }
                            float j2 = (f40 - (mobVar2.j() + hl.M(f12))) / f6;
                            float M6 = hl.M(54.0f) + hl.M(4.165f);
                            if (drawable != null) {
                                if (z4) {
                                    f14 = mobVar2.j() + hl.M(1.33f);
                                } else {
                                    f14 = 0.0f;
                                }
                                int M7 = (int) (f14 + j2 + hl.M(3.0f));
                                int x = (int) jl9.x(drawable.getIntrinsicHeight(), f6, 0.625f, M6);
                                if (z4) {
                                    f15 = mobVar2.j() + hl.M(1.33f);
                                } else {
                                    f15 = 0.0f;
                                }
                                drawable.setBounds(M7, x, (int) ((drawable.getIntrinsicWidth() * 0.625f) + f15 + j2 + hl.M(3.0f)), (int) b00.B(drawable.getIntrinsicHeight(), 2.0f, 0.625f, M6));
                                drawable.draw(canvas2);
                            }
                            mob mobVar3 = nj1Var.k;
                            if (!z4) {
                                f13 = 12.66f;
                            } else {
                                f13 = 4.0f;
                            }
                            float M8 = hl.M(f13) + j2;
                            Canvas canvas3 = canvas2;
                            f11 = f31;
                            i4 = i11;
                            i5 = i12;
                            mobVar3.c(M8, M6, f33, -1, canvas3);
                            canvas2 = canvas3;
                        } else {
                            f11 = f31;
                            i4 = i11;
                            i5 = i12;
                        }
                        canvas2.restore();
                        canvas2.restore();
                        max2 = i13 + 1;
                        floor = i4;
                        ceil = i5;
                        f31 = f11;
                        i8 = i3;
                        M3 = f34;
                        arrayList = arrayList4;
                        rectF3 = rectF6;
                        fc2Var = fc2Var3;
                        f21 = 0.0f;
                        z3 = false;
                        f6 = 2.0f;
                    }
                    f8 = f31;
                    f9 = 0.02f;
                } else {
                    f8 = 0.1f;
                    f9 = 0.02f;
                }
                float f41 = M3;
                int i18 = ceil;
                fc2 fc2Var4 = fc2Var;
                RectF rectF8 = rectF3;
                int i19 = floor;
                if (d > 0.0f) {
                    this.q.rewind();
                    for (int max3 = Math.max(0, i19); max3 < i18; max3++) {
                        Path path = this.q;
                        float f42 = (max3 * f41) + M2;
                        float f43 = this.m;
                        Path.Direction direction = Path.Direction.CW;
                        path.addCircle((f43 / 2.0f) + f42, (hl.M(54.0f) / 2.0f) + hl.M(10.0f), hl.M(54.0f) / 2.0f, direction);
                        float f44 = f43 * 0.4f;
                        RectF rectF9 = hl.P;
                        rectF9.set(dp1.z(f43, f44, 2.0f, f42), hl.M(69.0f), se4.e(f43, f44, 2.0f, f42), hl.M(79.0f));
                        path.addRoundRect(rectF9, hl.M(3.0f), hl.M(3.0f), direction);
                        float f45 = f43 * 0.35f;
                        rectF9.set(dp1.z(f43, f45, 2.0f, f42), hl.M(83.0f), se4.e(f43, f45, 2.0f, f42), hl.M(91.0f));
                        path.addRoundRect(rectF9, hl.M(2.5f), hl.M(2.5f), direction);
                    }
                    if (this.r == null) {
                        dd6 dd6Var = new dd6();
                        this.r = dd6Var;
                        dd6Var.l(this.q);
                        this.r.D = false;
                    }
                    int v02 = xrb.v0(xrb.G6, fc2Var4.dc);
                    this.r.g(xrb.p1(0.05f, v02), xrb.p1(0.15f, v02), xrb.p1(f8, v02), xrb.p1(0.3f, v02));
                    dd6 dd6Var2 = this.r;
                    dd6Var2.t = 1.5f;
                    dd6Var2.setAlpha((int) (d * 255.0f));
                    canvas2.save();
                    rectF = rectF8;
                    canvas2.translate(0.0f, rectF.bottom - hl.M(99.0f));
                    this.r.draw(canvas2);
                    canvas2.restore();
                } else {
                    rectF = rectF8;
                }
                float a3 = this.x.a(f9);
                float M9 = rectF.right - hl.M(f7);
                float M10 = rectF.top + hl.M(f7);
                canvas2.save();
                canvas2.scale(a3, a3, M9, M10);
                Paint paint4 = this.y;
                paint4.setStrokeWidth(hl.M(1.33f));
                canvas2.drawLine(M9 - hl.M(4.0f), M10 - hl.M(4.0f), M9 + hl.M(4.0f), M10 + hl.M(4.0f), paint4);
                canvas.drawLine(M9 - hl.M(4.0f), M10 + hl.M(4.0f), M9 + hl.M(4.0f), M10 - hl.M(4.0f), paint4);
                this.w.set(M9 - hl.M(12.0f), M10 - hl.M(12.0f), M9 + hl.M(12.0f), M10 + hl.M(12.0f));
                canvas.restore();
                canvas.restore();
            }
        }
    }

    public final boolean d() {
        if (this.d.i1 && this.p.size() > 0) {
            return true;
        }
        return false;
    }

    public final void e(a77 a77Var) {
        StaticLayout staticLayout;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        int i;
        TLObject tLObject;
        TLObject tLObject2;
        TLObject tLObject3;
        int i2;
        int i3;
        this.b = a77Var.K1;
        this.d = a77Var;
        this.c = a77.B0(a77Var.k);
        ef7.s1(this.b).M0(Long.valueOf(-this.c));
        this.e = -this.c;
        Typeface o = hl.o();
        TextPaint textPaint = this.f;
        textPaint.setTypeface(o);
        textPaint.setTextSize(hl.M(14.0f));
        int i4 = xrb.Zc;
        fc2 fc2Var = this.a;
        textPaint.setColor(xrb.v0(i4, fc2Var.dc));
        this.g = new StaticLayout(xd6.M0(2131752355, null), textPaint, this.d.l1(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.h = staticLayout.getWidth();
        this.i = 0.0f;
        for (int i5 = 0; i5 < this.g.getLineCount(); i5++) {
            this.h = Math.min(this.h, this.g.getLineLeft(i5));
            this.i = Math.max(this.i, this.g.getLineRight(i5));
        }
        this.j = this.g.getHeight();
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.y;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(xrb.v0(xrb.W5, fc2Var.dc));
        fc2Var.v0 = hl.M(14.66f) + this.j;
        int i6 = 0;
        while (true) {
            arrayList = this.p;
            if (i6 >= arrayList.size()) {
                break;
            }
            nj1 nj1Var = (nj1) arrayList.get(i6);
            int i7 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = nj1Var.c;
                if (i7 < imageReceiverArr.length) {
                    imageReceiverArr[i7].K();
                    i7++;
                }
            }
            i6++;
        }
        arrayList.clear();
        ge7 L0 = ef7.s1(this.b).L0(this.c);
        if (L0 != null) {
            arrayList2 = new ArrayList(L0.b);
        } else {
            arrayList2 = new ArrayList();
        }
        int i8 = 0;
        while (i8 < arrayList2.size()) {
            TLObject tLObject4 = (TLObject) arrayList2.get(i8);
            if ((tLObject4 instanceof TLRPC.Chat) && !gd2.r0((TLRPC.Chat) tLObject4)) {
                arrayList2.remove(i8);
                i8--;
            }
            i8++;
        }
        if (!arrayList2.isEmpty() && (wec.h(this.b).p() || arrayList2.size() != 1)) {
            z = false;
        } else {
            z = true;
        }
        this.s = z;
        if (!z) {
            int size = arrayList2.size();
            if (!wec.h(this.b).p() && L0.c > 0) {
                size = Math.min(size - 1, ef7.s1(this.b).l4.Z1.f());
            }
            int min = Math.min(size, 10);
            for (int i9 = 0; i9 < min; i9++) {
                arrayList.add(new nj1(fc2Var, (TLObject) arrayList2.get(i9)));
            }
            if (min < arrayList2.size()) {
                if (min >= 0 && min < arrayList2.size()) {
                    tLObject = (TLObject) arrayList2.get(min);
                } else {
                    tLObject = null;
                }
                if (min >= 0 && (i3 = min + 1) < arrayList2.size()) {
                    tLObject2 = (TLObject) arrayList2.get(i3);
                } else {
                    tLObject2 = null;
                }
                if (min >= 0 && (i2 = min + 2) < arrayList2.size()) {
                    tLObject3 = (TLObject) arrayList2.get(i2);
                } else {
                    tLObject3 = null;
                }
                arrayList.add(new nj1(fc2Var, new TLObject[]{tLObject, tLObject2, tLObject3}, (arrayList2.size() + L0.c) - min));
            }
        }
        if (this.u == null) {
            if (this.c > 0) {
                i = 2131745039;
            } else {
                i = 2131745037;
            }
            mob mobVar = new mob(xd6.M0(i, null), 14.0f, hl.o());
            mobVar.o = true;
            this.u = mobVar;
        }
        if (d()) {
            fc2Var.v0 = hl.M(144.0f) + fc2Var.v0;
            this.k.setColor(xrb.v0(xrb.ra, fc2Var.dc));
        }
        float size2 = ((arrayList.size() - 1) * hl.M(9.0f)) + (arrayList.size() * this.m);
        this.o = size2;
        this.n = Utilities.i(this.n, size2, 0.0f);
    }
}
