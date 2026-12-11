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
public final class vk1 {
    public boolean A;
    public float B;
    public VelocityTracker C;
    public final r2a D;
    public uk1 E;
    public ek1 F;
    public final td2 a;
    public int b;
    public long c;
    public ca7 d;
    public long e;
    public StaticLayout g;
    public float h;
    public float i;
    public int j;
    public float n;
    public float o;
    public pg6 r;
    public final fn t;
    public ysb u;
    public final e61 x;
    public boolean z;
    public final TextPaint f = new TextPaint(1);
    public final Paint k = new Paint(1);
    private final Path l = new Path();
    public int m = am.M(66.0f);
    public final ArrayList p = new ArrayList();
    private final Path q = new Path();
    public final RectF v = new RectF();
    public final RectF w = new RectF();
    public final Paint y = new Paint(1);
    public boolean s = true;

    public vk1(td2 td2Var) {
        this.a = td2Var;
        this.D = new r2a(td2Var.getContext(), null);
        this.x = new e61(td2Var);
        this.t = new fn(350L, td2Var, r63.h);
    }

    public final boolean a(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk1.a(android.view.MotionEvent):boolean");
    }

    public final void b() {
        r2a r2aVar = this.D;
        if (r2aVar.b()) {
            float f = r2aVar.j;
            this.n = f;
            this.n = Utilities.i(f, this.o - (this.v.width() - am.M(14.0f)), 0.0f);
            this.a.t2();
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
        td2 td2Var = this.a;
        ae2 ae2Var = td2Var.xb;
        if (this.d != null) {
            b();
            float f21 = 0.0f;
            if (this.g != null) {
                canvas.save();
                float width = (td2Var.getWidth() - this.g.getWidth()) / 2.0f;
                RectF rectF2 = am.P;
                rectF2.set((this.h + width) - am.M(8.66f), am.M(4.0f), this.i + width + am.M(8.66f), am.M(10.66f) + this.j);
                td2Var.x1(canvas, rectF2, am.M(11.0f));
                canvas.translate(width, am.M(7.33f));
                this.f.setColor(jwb.w0(jwb.Zc, td2Var.fc));
                this.g.draw(canvas);
                canvas.restore();
                f = am.M(10.66f) + this.j + 0.0f;
            } else {
                f = 0.0f;
            }
            if (ae2Var.M2) {
                if (d()) {
                    f2 = ae2Var.L1;
                } else {
                    f2 = 1.0f - ae2Var.L1;
                }
            } else if (d()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            float i7 = Utilities.i((f2 - 0.3f) / 0.7f, 1.0f, 0.0f);
            if (i7 > 0.0f) {
                int width2 = td2Var.getWidth() - am.M(18.0f);
                if (width2 > am.M(441.0f)) {
                    max = am.M(66.0f);
                } else {
                    max = Math.max((width2 / 4.5f) - am.M(9.0f), am.M(66.0f));
                }
                this.m = (int) max;
                ArrayList arrayList2 = this.p;
                int i8 = 1;
                this.o = ((arrayList2.size() - 1) * am.M(9.0f)) + (arrayList2.size() * i);
                int min = (int) Math.min(width2, this.m * 6.5f);
                RectF rectF3 = this.v;
                rectF3.set((td2Var.getWidth() - min) / 2.0f, am.M(10.0f) + f, (td2Var.getWidth() + min) / 2.0f, f + am.M(138.0f));
                this.n = Utilities.i(this.n, this.o - (rectF3.width() - am.M(14.0f)), 0.0f);
                if (Math.abs(i7 - (-1.0f)) < 0.001f) {
                    f6 = 2.0f;
                    f5 = 9.0f;
                    f3 = 6.0f;
                    f4 = 8.0f;
                } else {
                    float M = am.M(16.66f) * 2.0f;
                    float f22 = rectF3.bottom;
                    f3 = 6.0f;
                    this.l.rewind();
                    RectF rectF4 = am.P;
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
                    this.l.lineTo(rectF3.centerX() + am.M(8.0f), rectF3.top);
                    this.l.lineTo(rectF3.centerX(), rectF3.top - am.M(6.0f));
                    this.l.lineTo(rectF3.centerX() - am.M(8.0f), rectF3.top);
                    this.l.close();
                }
                canvas.save();
                float f30 = (i7 * 0.6f) + 0.4f;
                canvas.scale(f30, f30, rectF3.centerX(), rectF3.top - am.M(f3));
                int w0 = jwb.w0(jwb.ra, td2Var.fc);
                Paint paint = this.k;
                paint.setColor(w0);
                paint.setAlpha((int) (i7 * 255.0f));
                paint.setShadowLayer(am.O(1.0f), 0.0f, am.O(0.33f), vo2.o(-16777216, (int) (27.0f * i7)));
                canvas.drawPath(this.l, paint);
                canvas.clipPath(this.l);
                ysb ysbVar = this.u;
                if (ysbVar != null) {
                    f7 = 20.0f;
                    arrayList = arrayList2;
                    ysbVar.c(rectF3.left + am.M(17.0f), rectF3.top + am.M(20.0f), i7, jwb.w0(jwb.G6, td2Var.fc), canvas);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    f7 = 20.0f;
                    arrayList = arrayList2;
                }
                float d = this.t.d(this.s);
                float M2 = (rectF3.left + am.M(7.0f)) - this.n;
                float M3 = am.M(f5) + this.m;
                int floor = (int) Math.floor(((rectF3.left - min) - M2) / M3);
                int ceil = (int) Math.ceil((rectF3.right - M2) / M3);
                boolean z3 = false;
                if (d < 1.0f) {
                    int max2 = Math.max(0, floor);
                    float f31 = 0.1f;
                    while (max2 < Math.min(ceil + 1, arrayList.size())) {
                        uk1 uk1Var = (uk1) arrayList.get(max2);
                        canvas2.save();
                        float f32 = f21;
                        canvas2.translate((max2 * M3) + M2, rectF3.bottom - am.M(99.0f));
                        int i9 = this.m;
                        float f33 = (1.0f - d) * i7;
                        zc0[] zc0VarArr = uk1Var.b;
                        boolean z4 = uk1Var.g;
                        boolean z5 = z3;
                        Drawable drawable = uk1Var.h;
                        int i10 = i8;
                        ImageReceiver[] imageReceiverArr = uk1Var.c;
                        float f34 = M3;
                        td2 td2Var2 = uk1Var.a;
                        int i11 = floor;
                        e61 e61Var = uk1Var.n;
                        int i12 = ceil;
                        ysb ysbVar2 = uk1Var.k;
                        int i13 = max2;
                        Paint paint2 = uk1Var.j;
                        canvas2.save();
                        float a = e61Var.a(0.075f);
                        float f35 = i9;
                        float f36 = f35 / f6;
                        canvas2.scale(a, a, f36, am.M(99.0f) / f6);
                        Paint paint3 = uk1Var.i;
                        paint3.setStrokeWidth(am.M(2.66f));
                        paint3.setColor(jwb.w0(jwb.ra, td2Var2.fc));
                        int length = imageReceiverArr.length - 1;
                        while (length >= 0) {
                            int i14 = length;
                            float length2 = (f36 - (((imageReceiverArr.length - 1) * am.M(7.0f)) / f6)) + (am.M(7.0f) * i14);
                            float M4 = (am.M(54.0f) / f6) + am.M(10.0f);
                            ArrayList arrayList3 = arrayList;
                            RectF rectF5 = rectF3;
                            if (imageReceiverArr.length > i10) {
                                canvas2.drawCircle(length2, M4, am.M(54.0f) / f6, paint3);
                            }
                            imageReceiverArr[i14].i0(length2 - (am.M(54.0f) / f6), M4 - (am.M(54.0f) / f6), am.M(54.0f), am.M(54.0f));
                            imageReceiverArr[i14].setAlpha(f33);
                            imageReceiverArr[i14].h(canvas2, null);
                            length = i14 - 1;
                            arrayList = arrayList3;
                            rectF3 = rectF5;
                            td2Var = td2Var;
                            i10 = 1;
                        }
                        td2 td2Var3 = td2Var;
                        ArrayList arrayList4 = arrayList;
                        RectF rectF6 = rectF3;
                        if (ysbVar2 != null) {
                            ysbVar2.p = i9 - am.M(32.0f);
                            if (drawable != null) {
                                f16 = 17.0f;
                            } else {
                                f16 = f4;
                            }
                            float j = ysbVar2.j() + am.M(f16);
                            float M5 = am.M(1.0f) + am.M(54.0f) + am.M(10.0f);
                            f10 = 32.0f;
                            i2 = 2;
                            am.P.set((f35 - j) / f6, M5 - am.M(14.33f), (f35 + j) / f6, M5);
                            if (!uk1Var.m) {
                                if (z4) {
                                    paint2.setColor(jwb.v(jwb.w0(jwb.ra, td2Var2.fc), jwb.r1(0.85f, jwb.w0(jwb.y6, td2Var2.fc))));
                                    uk1Var.m = true;
                                } else {
                                    Drawable drawable2 = imageReceiverArr[z5 ? 1 : 0].n0;
                                    if (drawable2 instanceof BitmapDrawable) {
                                        Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                        try {
                                            int pixel = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() - 2);
                                            fArr = new float[3];
                                            vo2.c(Color.red(pixel), Color.green(pixel), Color.blue(pixel), fArr);
                                            f18 = fArr[1];
                                        } catch (Exception e) {
                                            z2 = true;
                                            lf4.g(e, true);
                                        }
                                        if (f18 > 0.05f && f18 < 0.95f) {
                                            float f37 = fArr[2];
                                            if (f37 > 0.02f && f37 < 0.98f) {
                                                fArr[1] = 0.25f;
                                                if (jwb.I.o()) {
                                                    f20 = 0.35f;
                                                } else {
                                                    f20 = 0.65f;
                                                }
                                                fArr[2] = f20;
                                                paint2.setColor(vo2.a(fArr));
                                                z2 = true;
                                                uk1Var.m = z2;
                                            }
                                        }
                                        fArr[1] = f32;
                                        if (jwb.I.o()) {
                                            f19 = 0.38f;
                                        } else {
                                            f19 = 0.7f;
                                        }
                                        fArr[2] = f19;
                                        paint2.setColor(vo2.a(fArr));
                                        z2 = true;
                                        uk1Var.m = z2;
                                    } else if (!uk1Var.l) {
                                        try {
                                            int b = zc0VarArr[z5 ? 1 : 0].b();
                                            zc0 zc0Var = zc0VarArr[z5 ? 1 : 0];
                                            boolean z6 = zc0Var.g;
                                            int i15 = zc0Var.e;
                                            if (z6) {
                                                f17 = 0.95f;
                                                hwb i16 = jwb.I.i(z5);
                                                iwb iwbVar = jwb.I;
                                                if (i16 != null) {
                                                    i6 = i16.c;
                                                } else {
                                                    i6 = 0;
                                                }
                                                i15 = jwb.B(iwbVar, i6, i15);
                                            } else {
                                                f17 = 0.95f;
                                            }
                                            int f38 = vo2.f(0.5f, b, i15);
                                            float[] fArr2 = new float[3];
                                            vo2.c(Color.red(f38), Color.green(f38), Color.blue(f38), fArr2);
                                            float f39 = fArr2[1];
                                            if (f39 > 0.05f && f39 < f17) {
                                                fArr2[1] = Utilities.i(f39 - 0.06f, 0.4f, f32);
                                                fArr2[2] = Utilities.i(fArr2[2] - 0.08f, 0.5f, 0.2f);
                                            } else {
                                                fArr2[2] = Utilities.i(fArr2[2] - f31, 0.6f, 0.3f);
                                            }
                                            paint2.setColor(vo2.a(fArr2));
                                            z = true;
                                        } catch (Exception e2) {
                                            z = true;
                                            lf4.g(e2, true);
                                        }
                                        uk1Var.l = z;
                                    }
                                }
                            }
                            RectF rectF7 = am.P;
                            canvas2.drawRoundRect(rectF7, am.M(f4), am.M(f4), paint2);
                            rectF7.inset((-am.M(1.0f)) / f6, (-am.M(1.0f)) / f6);
                            paint3.setStrokeWidth(am.M(1.0f));
                            canvas2.drawRoundRect(rectF7, am.M(f4), am.M(f4), paint3);
                        } else {
                            f10 = 32.0f;
                            i2 = 2;
                        }
                        canvas2.restore();
                        int i17 = this.m;
                        TextPaint textPaint = uk1Var.d;
                        canvas2.save();
                        float a2 = e61Var.a(0.075f);
                        float f40 = i17;
                        canvas2.scale(a2, a2, f40 / f6, am.M(99.0f) / f6);
                        StaticLayout staticLayout = uk1Var.f;
                        if (staticLayout == null || staticLayout.getWidth() != i17) {
                            CharSequence charSequence = uk1Var.e;
                            uk1Var.f = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i17).setMaxLines(i2).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(0).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
                        }
                        if (uk1Var.f != null) {
                            canvas2.save();
                            canvas2.translate((i17 - uk1Var.f.getWidth()) / f6, am.M(66.33f));
                            i3 = 1;
                            if (imageReceiverArr.length <= 1) {
                                textPaint.setColor(jwb.w0(jwb.Vc, td2Var2.fc));
                            } else {
                                textPaint.setColor(jwb.w0(jwb.y6, td2Var2.fc));
                            }
                            textPaint.setAlpha((int) (textPaint.getAlpha() * f33));
                            uk1Var.f.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = 1;
                        }
                        if (ysbVar2 != null) {
                            ysbVar2.p = i17 - am.M(f10);
                            if (drawable != null) {
                                f12 = 17.0f;
                            } else {
                                f12 = f4;
                            }
                            float j2 = (f40 - (ysbVar2.j() + am.M(f12))) / f6;
                            float M6 = am.M(54.0f) + am.M(4.165f);
                            if (drawable != null) {
                                if (z4) {
                                    f14 = ysbVar2.j() + am.M(1.33f);
                                } else {
                                    f14 = 0.0f;
                                }
                                int M7 = (int) (f14 + j2 + am.M(3.0f));
                                int x = (int) gp9.x(drawable.getIntrinsicHeight(), f6, 0.625f, M6);
                                if (z4) {
                                    f15 = ysbVar2.j() + am.M(1.33f);
                                } else {
                                    f15 = 0.0f;
                                }
                                drawable.setBounds(M7, x, (int) ((drawable.getIntrinsicWidth() * 0.625f) + f15 + j2 + am.M(3.0f)), (int) j10.B(drawable.getIntrinsicHeight(), 2.0f, 0.625f, M6));
                                drawable.draw(canvas2);
                            }
                            ysb ysbVar3 = uk1Var.k;
                            if (!z4) {
                                f13 = 12.66f;
                            } else {
                                f13 = 4.0f;
                            }
                            float M8 = am.M(f13) + j2;
                            Canvas canvas3 = canvas2;
                            f11 = f31;
                            i4 = i11;
                            i5 = i12;
                            ysbVar3.c(M8, M6, f33, -1, canvas3);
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
                        td2Var = td2Var3;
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
                td2 td2Var4 = td2Var;
                RectF rectF8 = rectF3;
                int i19 = floor;
                if (d > 0.0f) {
                    this.q.rewind();
                    for (int max3 = Math.max(0, i19); max3 < i18; max3++) {
                        Path path = this.q;
                        float f42 = (max3 * f41) + M2;
                        float f43 = this.m;
                        Path.Direction direction = Path.Direction.CW;
                        path.addCircle((f43 / 2.0f) + f42, (am.M(54.0f) / 2.0f) + am.M(10.0f), am.M(54.0f) / 2.0f, direction);
                        float f44 = f43 * 0.4f;
                        RectF rectF9 = am.P;
                        rectF9.set(kq1.y(f43, f44, 2.0f, f42), am.M(69.0f), ah4.e(f43, f44, 2.0f, f42), am.M(79.0f));
                        path.addRoundRect(rectF9, am.M(3.0f), am.M(3.0f), direction);
                        float f45 = f43 * 0.35f;
                        rectF9.set(kq1.y(f43, f45, 2.0f, f42), am.M(83.0f), ah4.e(f43, f45, 2.0f, f42), am.M(91.0f));
                        path.addRoundRect(rectF9, am.M(2.5f), am.M(2.5f), direction);
                    }
                    if (this.r == null) {
                        pg6 pg6Var = new pg6();
                        this.r = pg6Var;
                        pg6Var.l(this.q);
                        this.r.D = false;
                    }
                    int w02 = jwb.w0(jwb.G6, td2Var4.fc);
                    this.r.g(jwb.r1(0.05f, w02), jwb.r1(0.15f, w02), jwb.r1(f8, w02), jwb.r1(0.3f, w02));
                    pg6 pg6Var2 = this.r;
                    pg6Var2.t = 1.5f;
                    pg6Var2.setAlpha((int) (d * 255.0f));
                    canvas2.save();
                    rectF = rectF8;
                    canvas2.translate(0.0f, rectF.bottom - am.M(99.0f));
                    this.r.draw(canvas2);
                    canvas2.restore();
                } else {
                    rectF = rectF8;
                }
                float a3 = this.x.a(f9);
                float M9 = rectF.right - am.M(f7);
                float M10 = rectF.top + am.M(f7);
                canvas2.save();
                canvas2.scale(a3, a3, M9, M10);
                Paint paint4 = this.y;
                paint4.setStrokeWidth(am.M(1.33f));
                canvas2.drawLine(M9 - am.M(4.0f), M10 - am.M(4.0f), M9 + am.M(4.0f), M10 + am.M(4.0f), paint4);
                canvas.drawLine(M9 - am.M(4.0f), M10 + am.M(4.0f), M9 + am.M(4.0f), M10 - am.M(4.0f), paint4);
                this.w.set(M9 - am.M(12.0f), M10 - am.M(12.0f), M9 + am.M(12.0f), M10 + am.M(12.0f));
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

    public final void e(ca7 ca7Var) {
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
        this.b = ca7Var.K1;
        this.d = ca7Var;
        this.c = ca7.B0(ca7Var.k);
        li7.s1(this.b).M0(Long.valueOf(-this.c));
        this.e = -this.c;
        Typeface o = am.o();
        TextPaint textPaint = this.f;
        textPaint.setTypeface(o);
        textPaint.setTextSize(am.M(14.0f));
        int i4 = jwb.Zc;
        td2 td2Var = this.a;
        textPaint.setColor(jwb.w0(i4, td2Var.fc));
        this.g = new StaticLayout(jh6.M0(2131752357, null), textPaint, this.d.m1(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
        paint.setColor(jwb.w0(jwb.W5, td2Var.fc));
        td2Var.u0 = am.M(14.66f) + this.j;
        int i6 = 0;
        while (true) {
            arrayList = this.p;
            if (i6 >= arrayList.size()) {
                break;
            }
            uk1 uk1Var = (uk1) arrayList.get(i6);
            int i7 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = uk1Var.c;
                if (i7 < imageReceiverArr.length) {
                    imageReceiverArr[i7].K();
                    i7++;
                }
            }
            i6++;
        }
        arrayList.clear();
        lh7 L0 = li7.s1(this.b).L0(this.c);
        if (L0 != null) {
            arrayList2 = new ArrayList(L0.b);
        } else {
            arrayList2 = new ArrayList();
        }
        int i8 = 0;
        while (i8 < arrayList2.size()) {
            TLObject tLObject4 = (TLObject) arrayList2.get(i8);
            if ((tLObject4 instanceof TLRPC.Chat) && !ve2.r0((TLRPC.Chat) tLObject4)) {
                arrayList2.remove(i8);
                i8--;
            }
            i8++;
        }
        if (!arrayList2.isEmpty() && (djc.h(this.b).p() || arrayList2.size() != 1)) {
            z = false;
        } else {
            z = true;
        }
        this.s = z;
        if (!z) {
            int size = arrayList2.size();
            if (!djc.h(this.b).p() && L0.c > 0) {
                size = Math.min(size - 1, li7.s1(this.b).n4.a2.f());
            }
            int min = Math.min(size, 10);
            for (int i9 = 0; i9 < min; i9++) {
                arrayList.add(new uk1(td2Var, (TLObject) arrayList2.get(i9)));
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
                arrayList.add(new uk1(td2Var, new TLObject[]{tLObject, tLObject2, tLObject3}, (arrayList2.size() + L0.c) - min));
            }
        }
        if (this.u == null) {
            if (this.c > 0) {
                i = 2131744969;
            } else {
                i = 2131744967;
            }
            ysb ysbVar = new ysb(jh6.M0(i, null), 14.0f, am.o());
            ysbVar.o = true;
            this.u = ysbVar;
        }
        if (d()) {
            td2Var.u0 = am.M(144.0f) + td2Var.u0;
            this.k.setColor(jwb.w0(jwb.ra, td2Var.fc));
        }
        float size2 = ((arrayList.size() - 1) * am.M(9.0f)) + (arrayList.size() * this.m);
        this.o = size2;
        this.n = Utilities.i(this.n, size2, 0.0f);
    }
}
