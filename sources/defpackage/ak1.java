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
public final class ak1 {
    public boolean A;
    public float B;
    public VelocityTracker C;
    public final xz9 D;
    public zj1 E;
    public xj1 F;
    public final yc2 a;
    public int b;
    public long c;
    public z77 d;
    public long e;
    public StaticLayout g;
    public float h;
    public float i;
    public int j;
    public float n;
    public float o;
    public ae6 r;
    public final lm t;
    public upb u;
    public final h51 x;
    public boolean z;
    public final TextPaint f = new TextPaint(1);
    public final Paint k = new Paint(1);
    private final Path l = new Path();
    public int m = gl.M(66.0f);
    public final ArrayList p = new ArrayList();
    private final Path q = new Path();
    public final RectF v = new RectF();
    public final RectF w = new RectF();
    public final Paint y = new Paint(1);
    public boolean s = true;

    public ak1(yc2 yc2Var) {
        this.a = yc2Var;
        this.D = new xz9(yc2Var.getContext(), null);
        this.x = new h51(yc2Var);
        this.t = new lm(350L, yc2Var, q53.h);
    }

    public final boolean a(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak1.a(android.view.MotionEvent):boolean");
    }

    public final void b() {
        xz9 xz9Var = this.D;
        if (xz9Var.b()) {
            float f = xz9Var.j;
            this.n = f;
            this.n = Utilities.i(f, this.o - (this.v.width() - gl.M(14.0f)), 0.0f);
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
        yc2 yc2Var = this.a;
        fd2 fd2Var = yc2Var.vb;
        if (this.d != null) {
            b();
            float f21 = 0.0f;
            if (this.g != null) {
                canvas.save();
                float width = (yc2Var.getWidth() - this.g.getWidth()) / 2.0f;
                RectF rectF2 = gl.P;
                rectF2.set((this.h + width) - gl.M(8.66f), gl.M(4.0f), this.i + width + gl.M(8.66f), gl.M(10.66f) + this.j);
                yc2Var.w1(canvas, rectF2, gl.M(11.0f));
                canvas.translate(width, gl.M(7.33f));
                this.f.setColor(etb.v0(etb.Zc, yc2Var.dc));
                this.g.draw(canvas);
                canvas.restore();
                f = gl.M(10.66f) + this.j + 0.0f;
            } else {
                f = 0.0f;
            }
            if (fd2Var.M2) {
                if (d()) {
                    f2 = fd2Var.L1;
                } else {
                    f2 = 1.0f - fd2Var.L1;
                }
            } else if (d()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            float i7 = Utilities.i((f2 - 0.3f) / 0.7f, 1.0f, 0.0f);
            if (i7 > 0.0f) {
                int width2 = yc2Var.getWidth() - gl.M(18.0f);
                if (width2 > gl.M(441.0f)) {
                    max = gl.M(66.0f);
                } else {
                    max = Math.max((width2 / 4.5f) - gl.M(9.0f), gl.M(66.0f));
                }
                this.m = (int) max;
                ArrayList arrayList2 = this.p;
                int i8 = 1;
                this.o = ((arrayList2.size() - 1) * gl.M(9.0f)) + (arrayList2.size() * i);
                int min = (int) Math.min(width2, this.m * 6.5f);
                RectF rectF3 = this.v;
                rectF3.set((yc2Var.getWidth() - min) / 2.0f, gl.M(10.0f) + f, (yc2Var.getWidth() + min) / 2.0f, f + gl.M(138.0f));
                this.n = Utilities.i(this.n, this.o - (rectF3.width() - gl.M(14.0f)), 0.0f);
                if (Math.abs(i7 - (-1.0f)) < 0.001f) {
                    f6 = 2.0f;
                    f5 = 9.0f;
                    f3 = 6.0f;
                    f4 = 8.0f;
                } else {
                    float M = gl.M(16.66f) * 2.0f;
                    float f22 = rectF3.bottom;
                    f3 = 6.0f;
                    this.l.rewind();
                    RectF rectF4 = gl.P;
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
                    this.l.lineTo(rectF3.centerX() + gl.M(8.0f), rectF3.top);
                    this.l.lineTo(rectF3.centerX(), rectF3.top - gl.M(6.0f));
                    this.l.lineTo(rectF3.centerX() - gl.M(8.0f), rectF3.top);
                    this.l.close();
                }
                canvas.save();
                float f30 = (i7 * 0.6f) + 0.4f;
                canvas.scale(f30, f30, rectF3.centerX(), rectF3.top - gl.M(f3));
                int v0 = etb.v0(etb.ra, yc2Var.dc);
                Paint paint = this.k;
                paint.setColor(v0);
                paint.setAlpha((int) (i7 * 255.0f));
                paint.setShadowLayer(gl.O(1.0f), 0.0f, gl.O(0.33f), yn2.o(-16777216, (int) (27.0f * i7)));
                canvas.drawPath(this.l, paint);
                canvas.clipPath(this.l);
                upb upbVar = this.u;
                if (upbVar != null) {
                    f7 = 20.0f;
                    arrayList = arrayList2;
                    upbVar.c(rectF3.left + gl.M(17.0f), rectF3.top + gl.M(20.0f), i7, etb.v0(etb.G6, yc2Var.dc), canvas);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    f7 = 20.0f;
                    arrayList = arrayList2;
                }
                float d = this.t.d(this.s);
                float M2 = (rectF3.left + gl.M(7.0f)) - this.n;
                float M3 = gl.M(f5) + this.m;
                int floor = (int) Math.floor(((rectF3.left - min) - M2) / M3);
                int ceil = (int) Math.ceil((rectF3.right - M2) / M3);
                boolean z3 = false;
                if (d < 1.0f) {
                    int max2 = Math.max(0, floor);
                    float f31 = 0.1f;
                    while (max2 < Math.min(ceil + 1, arrayList.size())) {
                        zj1 zj1Var = (zj1) arrayList.get(max2);
                        canvas2.save();
                        float f32 = f21;
                        canvas2.translate((max2 * M3) + M2, rectF3.bottom - gl.M(99.0f));
                        int i9 = this.m;
                        float f33 = (1.0f - d) * i7;
                        bc0[] bc0VarArr = zj1Var.b;
                        boolean z4 = zj1Var.g;
                        boolean z5 = z3;
                        Drawable drawable = zj1Var.h;
                        int i10 = i8;
                        ImageReceiver[] imageReceiverArr = zj1Var.c;
                        float f34 = M3;
                        yc2 yc2Var2 = zj1Var.a;
                        int i11 = floor;
                        h51 h51Var = zj1Var.n;
                        int i12 = ceil;
                        upb upbVar2 = zj1Var.k;
                        int i13 = max2;
                        Paint paint2 = zj1Var.j;
                        canvas2.save();
                        float a = h51Var.a(0.075f);
                        float f35 = i9;
                        float f36 = f35 / f6;
                        canvas2.scale(a, a, f36, gl.M(99.0f) / f6);
                        Paint paint3 = zj1Var.i;
                        paint3.setStrokeWidth(gl.M(2.66f));
                        paint3.setColor(etb.v0(etb.ra, yc2Var2.dc));
                        int length = imageReceiverArr.length - 1;
                        while (length >= 0) {
                            int i14 = length;
                            float length2 = (f36 - (((imageReceiverArr.length - 1) * gl.M(7.0f)) / f6)) + (gl.M(7.0f) * i14);
                            float M4 = (gl.M(54.0f) / f6) + gl.M(10.0f);
                            ArrayList arrayList3 = arrayList;
                            RectF rectF5 = rectF3;
                            if (imageReceiverArr.length > i10) {
                                canvas2.drawCircle(length2, M4, gl.M(54.0f) / f6, paint3);
                            }
                            imageReceiverArr[i14].i0(length2 - (gl.M(54.0f) / f6), M4 - (gl.M(54.0f) / f6), gl.M(54.0f), gl.M(54.0f));
                            imageReceiverArr[i14].setAlpha(f33);
                            imageReceiverArr[i14].h(canvas2, null);
                            length = i14 - 1;
                            arrayList = arrayList3;
                            rectF3 = rectF5;
                            yc2Var = yc2Var;
                            i10 = 1;
                        }
                        yc2 yc2Var3 = yc2Var;
                        ArrayList arrayList4 = arrayList;
                        RectF rectF6 = rectF3;
                        if (upbVar2 != null) {
                            upbVar2.p = i9 - gl.M(32.0f);
                            if (drawable != null) {
                                f16 = 17.0f;
                            } else {
                                f16 = f4;
                            }
                            float j = upbVar2.j() + gl.M(f16);
                            float M5 = gl.M(1.0f) + gl.M(54.0f) + gl.M(10.0f);
                            f10 = 32.0f;
                            i2 = 2;
                            gl.P.set((f35 - j) / f6, M5 - gl.M(14.33f), (f35 + j) / f6, M5);
                            if (!zj1Var.m) {
                                if (z4) {
                                    paint2.setColor(etb.v(etb.v0(etb.ra, yc2Var2.dc), etb.p1(0.85f, etb.v0(etb.y6, yc2Var2.dc))));
                                    zj1Var.m = true;
                                } else {
                                    Drawable drawable2 = imageReceiverArr[z5 ? 1 : 0].n0;
                                    if (drawable2 instanceof BitmapDrawable) {
                                        Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                        try {
                                            int pixel = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() - 2);
                                            fArr = new float[3];
                                            yn2.c(Color.red(pixel), Color.green(pixel), Color.blue(pixel), fArr);
                                            f18 = fArr[1];
                                        } catch (Exception e) {
                                            z2 = true;
                                            zd4.g(e, true);
                                        }
                                        if (f18 > 0.05f && f18 < 0.95f) {
                                            float f37 = fArr[2];
                                            if (f37 > 0.02f && f37 < 0.98f) {
                                                fArr[1] = 0.25f;
                                                if (etb.I.o()) {
                                                    f20 = 0.35f;
                                                } else {
                                                    f20 = 0.65f;
                                                }
                                                fArr[2] = f20;
                                                paint2.setColor(yn2.a(fArr));
                                                z2 = true;
                                                zj1Var.m = z2;
                                            }
                                        }
                                        fArr[1] = f32;
                                        if (etb.I.o()) {
                                            f19 = 0.38f;
                                        } else {
                                            f19 = 0.7f;
                                        }
                                        fArr[2] = f19;
                                        paint2.setColor(yn2.a(fArr));
                                        z2 = true;
                                        zj1Var.m = z2;
                                    } else if (!zj1Var.l) {
                                        try {
                                            int b = bc0VarArr[z5 ? 1 : 0].b();
                                            bc0 bc0Var = bc0VarArr[z5 ? 1 : 0];
                                            boolean z6 = bc0Var.g;
                                            int i15 = bc0Var.e;
                                            if (z6) {
                                                f17 = 0.95f;
                                                ctb i16 = etb.I.i(z5);
                                                dtb dtbVar = etb.I;
                                                if (i16 != null) {
                                                    i6 = i16.c;
                                                } else {
                                                    i6 = 0;
                                                }
                                                i15 = etb.B(dtbVar, i6, i15);
                                            } else {
                                                f17 = 0.95f;
                                            }
                                            int f38 = yn2.f(0.5f, b, i15);
                                            float[] fArr2 = new float[3];
                                            yn2.c(Color.red(f38), Color.green(f38), Color.blue(f38), fArr2);
                                            float f39 = fArr2[1];
                                            if (f39 > 0.05f && f39 < f17) {
                                                fArr2[1] = Utilities.i(f39 - 0.06f, 0.4f, f32);
                                                fArr2[2] = Utilities.i(fArr2[2] - 0.08f, 0.5f, 0.2f);
                                            } else {
                                                fArr2[2] = Utilities.i(fArr2[2] - f31, 0.6f, 0.3f);
                                            }
                                            paint2.setColor(yn2.a(fArr2));
                                            z = true;
                                        } catch (Exception e2) {
                                            z = true;
                                            zd4.g(e2, true);
                                        }
                                        zj1Var.l = z;
                                    }
                                }
                            }
                            RectF rectF7 = gl.P;
                            canvas2.drawRoundRect(rectF7, gl.M(f4), gl.M(f4), paint2);
                            rectF7.inset((-gl.M(1.0f)) / f6, (-gl.M(1.0f)) / f6);
                            paint3.setStrokeWidth(gl.M(1.0f));
                            canvas2.drawRoundRect(rectF7, gl.M(f4), gl.M(f4), paint3);
                        } else {
                            f10 = 32.0f;
                            i2 = 2;
                        }
                        canvas2.restore();
                        int i17 = this.m;
                        TextPaint textPaint = zj1Var.d;
                        canvas2.save();
                        float a2 = h51Var.a(0.075f);
                        float f40 = i17;
                        canvas2.scale(a2, a2, f40 / f6, gl.M(99.0f) / f6);
                        StaticLayout staticLayout = zj1Var.f;
                        if (staticLayout == null || staticLayout.getWidth() != i17) {
                            CharSequence charSequence = zj1Var.e;
                            zj1Var.f = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i17).setMaxLines(i2).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(0).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
                        }
                        if (zj1Var.f != null) {
                            canvas2.save();
                            canvas2.translate((i17 - zj1Var.f.getWidth()) / f6, gl.M(66.33f));
                            i3 = 1;
                            if (imageReceiverArr.length <= 1) {
                                textPaint.setColor(etb.v0(etb.Vc, yc2Var2.dc));
                            } else {
                                textPaint.setColor(etb.v0(etb.y6, yc2Var2.dc));
                            }
                            textPaint.setAlpha((int) (textPaint.getAlpha() * f33));
                            zj1Var.f.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = 1;
                        }
                        if (upbVar2 != null) {
                            upbVar2.p = i17 - gl.M(f10);
                            if (drawable != null) {
                                f12 = 17.0f;
                            } else {
                                f12 = f4;
                            }
                            float j2 = (f40 - (upbVar2.j() + gl.M(f12))) / f6;
                            float M6 = gl.M(54.0f) + gl.M(4.165f);
                            if (drawable != null) {
                                if (z4) {
                                    f14 = upbVar2.j() + gl.M(1.33f);
                                } else {
                                    f14 = 0.0f;
                                }
                                int M7 = (int) (f14 + j2 + gl.M(3.0f));
                                int x = (int) nm9.x(drawable.getIntrinsicHeight(), f6, 0.625f, M6);
                                if (z4) {
                                    f15 = upbVar2.j() + gl.M(1.33f);
                                } else {
                                    f15 = 0.0f;
                                }
                                drawable.setBounds(M7, x, (int) ((drawable.getIntrinsicWidth() * 0.625f) + f15 + j2 + gl.M(3.0f)), (int) m00.B(drawable.getIntrinsicHeight(), 2.0f, 0.625f, M6));
                                drawable.draw(canvas2);
                            }
                            upb upbVar3 = zj1Var.k;
                            if (!z4) {
                                f13 = 12.66f;
                            } else {
                                f13 = 4.0f;
                            }
                            float M8 = gl.M(f13) + j2;
                            Canvas canvas3 = canvas2;
                            f11 = f31;
                            i4 = i11;
                            i5 = i12;
                            upbVar3.c(M8, M6, f33, -1, canvas3);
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
                        yc2Var = yc2Var3;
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
                yc2 yc2Var4 = yc2Var;
                RectF rectF8 = rectF3;
                int i19 = floor;
                if (d > 0.0f) {
                    this.q.rewind();
                    for (int max3 = Math.max(0, i19); max3 < i18; max3++) {
                        Path path = this.q;
                        float f42 = (max3 * f41) + M2;
                        float f43 = this.m;
                        Path.Direction direction = Path.Direction.CW;
                        path.addCircle((f43 / 2.0f) + f42, (gl.M(54.0f) / 2.0f) + gl.M(10.0f), gl.M(54.0f) / 2.0f, direction);
                        float f44 = f43 * 0.4f;
                        RectF rectF9 = gl.P;
                        rectF9.set(pp1.z(f43, f44, 2.0f, f42), gl.M(69.0f), nf4.e(f43, f44, 2.0f, f42), gl.M(79.0f));
                        path.addRoundRect(rectF9, gl.M(3.0f), gl.M(3.0f), direction);
                        float f45 = f43 * 0.35f;
                        rectF9.set(pp1.z(f43, f45, 2.0f, f42), gl.M(83.0f), nf4.e(f43, f45, 2.0f, f42), gl.M(91.0f));
                        path.addRoundRect(rectF9, gl.M(2.5f), gl.M(2.5f), direction);
                    }
                    if (this.r == null) {
                        ae6 ae6Var = new ae6();
                        this.r = ae6Var;
                        ae6Var.l(this.q);
                        this.r.D = false;
                    }
                    int v02 = etb.v0(etb.G6, yc2Var4.dc);
                    this.r.g(etb.p1(0.05f, v02), etb.p1(0.15f, v02), etb.p1(f8, v02), etb.p1(0.3f, v02));
                    ae6 ae6Var2 = this.r;
                    ae6Var2.t = 1.5f;
                    ae6Var2.setAlpha((int) (d * 255.0f));
                    canvas2.save();
                    rectF = rectF8;
                    canvas2.translate(0.0f, rectF.bottom - gl.M(99.0f));
                    this.r.draw(canvas2);
                    canvas2.restore();
                } else {
                    rectF = rectF8;
                }
                float a3 = this.x.a(f9);
                float M9 = rectF.right - gl.M(f7);
                float M10 = rectF.top + gl.M(f7);
                canvas2.save();
                canvas2.scale(a3, a3, M9, M10);
                Paint paint4 = this.y;
                paint4.setStrokeWidth(gl.M(1.33f));
                canvas2.drawLine(M9 - gl.M(4.0f), M10 - gl.M(4.0f), M9 + gl.M(4.0f), M10 + gl.M(4.0f), paint4);
                canvas.drawLine(M9 - gl.M(4.0f), M10 + gl.M(4.0f), M9 + gl.M(4.0f), M10 - gl.M(4.0f), paint4);
                this.w.set(M9 - gl.M(12.0f), M10 - gl.M(12.0f), M9 + gl.M(12.0f), M10 + gl.M(12.0f));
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

    public final void e(z77 z77Var) {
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
        this.b = z77Var.K1;
        this.d = z77Var;
        this.c = z77.B0(z77Var.k);
        fg7.s1(this.b).M0(Long.valueOf(-this.c));
        this.e = -this.c;
        Typeface o = gl.o();
        TextPaint textPaint = this.f;
        textPaint.setTypeface(o);
        textPaint.setTextSize(gl.M(14.0f));
        int i4 = etb.Zc;
        yc2 yc2Var = this.a;
        textPaint.setColor(etb.v0(i4, yc2Var.dc));
        this.g = new StaticLayout(ue6.M0(2131752355, null), textPaint, this.d.l1(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
        paint.setColor(etb.v0(etb.W5, yc2Var.dc));
        yc2Var.v0 = gl.M(14.66f) + this.j;
        int i6 = 0;
        while (true) {
            arrayList = this.p;
            if (i6 >= arrayList.size()) {
                break;
            }
            zj1 zj1Var = (zj1) arrayList.get(i6);
            int i7 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = zj1Var.c;
                if (i7 < imageReceiverArr.length) {
                    imageReceiverArr[i7].K();
                    i7++;
                }
            }
            i6++;
        }
        arrayList.clear();
        hf7 L0 = fg7.s1(this.b).L0(this.c);
        if (L0 != null) {
            arrayList2 = new ArrayList(L0.b);
        } else {
            arrayList2 = new ArrayList();
        }
        int i8 = 0;
        while (i8 < arrayList2.size()) {
            TLObject tLObject4 = (TLObject) arrayList2.get(i8);
            if ((tLObject4 instanceof TLRPC.Chat) && !ae2.r0((TLRPC.Chat) tLObject4)) {
                arrayList2.remove(i8);
                i8--;
            }
            i8++;
        }
        if (!arrayList2.isEmpty() && (dgc.h(this.b).p() || arrayList2.size() != 1)) {
            z = false;
        } else {
            z = true;
        }
        this.s = z;
        if (!z) {
            int size = arrayList2.size();
            if (!dgc.h(this.b).p() && L0.c > 0) {
                size = Math.min(size - 1, fg7.s1(this.b).l4.Z1.f());
            }
            int min = Math.min(size, 10);
            for (int i9 = 0; i9 < min; i9++) {
                arrayList.add(new zj1(yc2Var, (TLObject) arrayList2.get(i9)));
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
                arrayList.add(new zj1(yc2Var, new TLObject[]{tLObject, tLObject2, tLObject3}, (arrayList2.size() + L0.c) - min));
            }
        }
        if (this.u == null) {
            if (this.c > 0) {
                i = 2131745034;
            } else {
                i = 2131745032;
            }
            upb upbVar = new upb(ue6.M0(i, null), 14.0f, gl.o());
            upbVar.o = true;
            this.u = upbVar;
        }
        if (d()) {
            yc2Var.v0 = gl.M(144.0f) + yc2Var.v0;
            this.k.setColor(etb.v0(etb.ra, yc2Var.dc));
        }
        float size2 = ((arrayList.size() - 1) * gl.M(9.0f)) + (arrayList.size() * this.m);
        this.o = size2;
        this.n = Utilities.i(this.n, size2, 0.0f);
    }
}
