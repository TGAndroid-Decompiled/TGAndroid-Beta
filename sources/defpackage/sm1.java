package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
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
public final class sm1 {
    public boolean A;
    public float B;
    public VelocityTracker C;
    public final hda D;
    public rm1 E;
    public dl1 F;
    public final eg2 a;
    public int b;
    public long c;
    public fi7 d;
    public long e;
    public StaticLayout g;
    public float h;
    public float i;
    public int j;
    public float n;
    public float o;
    public do6 r;
    public final io t;
    public z4c u;
    public final v71 x;
    public boolean z;
    public final TextPaint f = new TextPaint(1);
    public final Paint k = new Paint(1);
    private final Path l = new Path();
    public int m = cn.M(66.0f);
    public final ArrayList p = new ArrayList();
    private final Path q = new Path();
    public final RectF v = new RectF();
    public final RectF w = new RectF();
    public final Paint y = new Paint(1);
    public boolean s = true;

    public sm1(eg2 eg2Var) {
        this.a = eg2Var;
        this.D = new hda(eg2Var.getContext(), null);
        this.x = new v71(eg2Var);
        this.t = new io(350L, eg2Var, m93.h);
    }

    public final boolean a(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm1.a(android.view.MotionEvent):boolean");
    }

    public final void b() {
        hda hdaVar = this.D;
        if (hdaVar.b()) {
            float f = hdaVar.j;
            this.n = f;
            this.n = Utilities.i(f, this.o - (this.v.width() - cn.M(14.0f)), 0.0f);
            this.a.y2();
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
        int i2;
        Canvas canvas2;
        float f6;
        ArrayList arrayList;
        float f7;
        float f8;
        RectF rectF;
        float f9;
        int i3;
        int i4;
        float f10;
        int i5;
        int i6;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        boolean z;
        float f16;
        int i7;
        boolean z2;
        float[] fArr;
        float f17;
        float f18;
        float f19;
        int i8;
        eg2 eg2Var = this.a;
        lg2 lg2Var = eg2Var.Hb;
        if (this.d != null) {
            b();
            int i9 = 1;
            float f20 = 0.0f;
            if (this.g != null) {
                canvas.save();
                float width = (eg2Var.getWidth() - this.g.getWidth()) / 2.0f;
                RectF rectF2 = cn.P;
                rectF2.set((this.h + width) - cn.M(8.66f), cn.M(4.0f), this.i + width + cn.M(8.66f), cn.M(10.66f) + this.j);
                float M = cn.M(11.0f);
                eg2Var.P3();
                if (eg2Var.c9) {
                    i8 = 2;
                } else {
                    i8 = 1;
                }
                canvas.drawRoundRect(rectF2, M, M, eg2Var.d2(1.0f, i8));
                canvas.translate(width, cn.M(7.33f));
                this.f.setColor(l8c.u0(l8c.Tc, eg2Var.pc));
                this.g.draw(canvas);
                canvas.restore();
                f = cn.M(10.66f) + this.j + 0.0f;
            } else {
                f = 0.0f;
            }
            if (lg2Var.O2) {
                if (d()) {
                    f2 = lg2Var.N1;
                } else {
                    f2 = 1.0f - lg2Var.N1;
                }
            } else if (d()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            float i10 = Utilities.i((f2 - 0.3f) / 0.7f, 1.0f, 0.0f);
            if (i10 > 0.0f) {
                int width2 = eg2Var.getWidth() - cn.M(18.0f);
                if (width2 > cn.M(441.0f)) {
                    max = cn.M(66.0f);
                } else {
                    max = Math.max((width2 / 4.5f) - cn.M(9.0f), cn.M(66.0f));
                }
                this.m = (int) max;
                ArrayList arrayList2 = this.p;
                this.o = ((arrayList2.size() - 1) * cn.M(9.0f)) + (arrayList2.size() * i);
                int min = (int) Math.min(width2, this.m * 6.5f);
                RectF rectF3 = this.v;
                rectF3.set((eg2Var.getWidth() - min) / 2.0f, cn.M(10.0f) + f, (eg2Var.getWidth() + min) / 2.0f, f + cn.M(138.0f));
                this.n = Utilities.i(this.n, this.o - (rectF3.width() - cn.M(14.0f)), 0.0f);
                if (Math.abs(i10 - (-1.0f)) < 0.001f) {
                    f5 = 2.0f;
                    f3 = 6.0f;
                    f4 = 8.0f;
                    i2 = 2;
                } else {
                    float M2 = cn.M(16.66f) * 2.0f;
                    float f21 = rectF3.bottom;
                    f3 = 6.0f;
                    this.l.rewind();
                    RectF rectF4 = cn.P;
                    f4 = 8.0f;
                    float f22 = rectF3.left;
                    f5 = 2.0f;
                    float f23 = rectF3.top;
                    i2 = 2;
                    rectF4.set(f22, f23, f22 + M2, f23 + M2);
                    this.l.arcTo(rectF4, -90.0f, -90.0f);
                    float f24 = rectF3.left;
                    float f25 = f21 - M2;
                    rectF4.set(f24, f25, f24 + M2, f21);
                    this.l.arcTo(rectF4, -180.0f, -90.0f);
                    float f26 = rectF3.right;
                    rectF4.set(f26 - M2, f25, f26, f21);
                    this.l.arcTo(rectF4, -270.0f, -90.0f);
                    float f27 = rectF3.right;
                    float f28 = rectF3.top;
                    rectF4.set(f27 - M2, f28, f27, M2 + f28);
                    this.l.arcTo(rectF4, 0.0f, -90.0f);
                    this.l.lineTo(rectF3.centerX() + cn.M(8.0f), rectF3.top);
                    this.l.lineTo(rectF3.centerX(), rectF3.top - cn.M(6.0f));
                    this.l.lineTo(rectF3.centerX() - cn.M(8.0f), rectF3.top);
                    this.l.close();
                }
                canvas.save();
                float f29 = (i10 * 0.6f) + 0.4f;
                canvas.scale(f29, f29, rectF3.centerX(), rectF3.top - cn.M(f3));
                int u0 = l8c.u0(l8c.la, eg2Var.pc);
                Paint paint = this.k;
                paint.setColor(u0);
                paint.setAlpha((int) (i10 * 255.0f));
                paint.setShadowLayer(cn.O(1.0f), 0.0f, cn.O(0.33f), or2.p(-16777216, (int) (27.0f * i10)));
                canvas.drawPath(this.l, paint);
                canvas.clipPath(this.l);
                z4c z4cVar = this.u;
                if (z4cVar != null) {
                    f6 = 20.0f;
                    arrayList = arrayList2;
                    z4cVar.c(rectF3.left + cn.M(17.0f), rectF3.top + cn.M(20.0f), i10, l8c.u0(l8c.A6, eg2Var.pc), canvas);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    f6 = 20.0f;
                    arrayList = arrayList2;
                }
                float e = this.t.e(this.s);
                float M3 = (rectF3.left + cn.M(7.0f)) - this.n;
                float M4 = cn.M(9.0f) + this.m;
                int floor = (int) Math.floor(((rectF3.left - min) - M3) / M4);
                int ceil = (int) Math.ceil((rectF3.right - M3) / M4);
                boolean z3 = false;
                if (e < 1.0f) {
                    int max2 = Math.max(0, floor);
                    float f30 = 0.1f;
                    while (max2 < Math.min(ceil + 1, arrayList.size())) {
                        rm1 rm1Var = (rm1) arrayList.get(max2);
                        canvas2.save();
                        canvas2.translate((max2 * M4) + M3, rectF3.bottom - cn.M(99.0f));
                        int i11 = this.m;
                        float f31 = (1.0f - e) * i10;
                        le0[] le0VarArr = rm1Var.b;
                        float f32 = f20;
                        boolean z4 = rm1Var.g;
                        boolean z5 = z3;
                        Drawable drawable = rm1Var.h;
                        int i12 = i9;
                        ImageReceiver[] imageReceiverArr = rm1Var.c;
                        float f33 = M4;
                        eg2 eg2Var2 = rm1Var.a;
                        int i13 = floor;
                        v71 v71Var = rm1Var.n;
                        int i14 = ceil;
                        z4c z4cVar2 = rm1Var.k;
                        int i15 = max2;
                        Paint paint2 = rm1Var.j;
                        canvas2.save();
                        ArrayList arrayList3 = arrayList;
                        float a = v71Var.a(0.075f);
                        float f34 = i11;
                        float f35 = f34 / f5;
                        canvas2.scale(a, a, f35, cn.M(99.0f) / f5);
                        Paint paint3 = rm1Var.i;
                        paint3.setStrokeWidth(cn.M(2.66f));
                        paint3.setColor(l8c.u0(l8c.la, eg2Var2.pc));
                        int length = imageReceiverArr.length - 1;
                        while (length >= 0) {
                            int i16 = length;
                            float length2 = (f35 - (((imageReceiverArr.length - 1) * cn.M(7.0f)) / f5)) + (cn.M(7.0f) * i16);
                            float M5 = (cn.M(54.0f) / f5) + cn.M(10.0f);
                            boolean z6 = z4;
                            RectF rectF5 = rectF3;
                            if (imageReceiverArr.length > i12) {
                                canvas2.drawCircle(length2, M5, cn.M(54.0f) / f5, paint3);
                            }
                            imageReceiverArr[i16].h0(length2 - (cn.M(54.0f) / f5), M5 - (cn.M(54.0f) / f5), cn.M(54.0f), cn.M(54.0f));
                            imageReceiverArr[i16].setAlpha(f31);
                            imageReceiverArr[i16].g(canvas2);
                            length = i16 - 1;
                            z4 = z6;
                            rectF3 = rectF5;
                            eg2Var = eg2Var;
                            i12 = 1;
                        }
                        eg2 eg2Var3 = eg2Var;
                        RectF rectF6 = rectF3;
                        boolean z7 = z4;
                        if (z4cVar2 != null) {
                            z4cVar2.p = i11 - cn.M(32.0f);
                            if (drawable != null) {
                                f15 = 17.0f;
                            } else {
                                f15 = f4;
                            }
                            float j = z4cVar2.j() + cn.M(f15);
                            float M6 = cn.M(1.0f) + cn.M(54.0f) + cn.M(10.0f);
                            f9 = 32.0f;
                            cn.P.set((f34 - j) / f5, M6 - cn.M(14.33f), (f34 + j) / f5, M6);
                            if (!rm1Var.m) {
                                if (z7) {
                                    paint2.setColor(l8c.s(l8c.u0(l8c.la, eg2Var2.pc), l8c.q1(0.85f, l8c.u0(l8c.s6, eg2Var2.pc))));
                                    rm1Var.m = true;
                                } else {
                                    Drawable drawable2 = imageReceiverArr[z5 ? 1 : 0].q0;
                                    if (drawable2 instanceof BitmapDrawable) {
                                        Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                        try {
                                            fArr = new float[3];
                                            or2.j(bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() - 2), fArr);
                                            f17 = fArr[1];
                                        } catch (Exception e2) {
                                            z2 = true;
                                            tk4.g(e2, true);
                                        }
                                        if (f17 > 0.05f && f17 < 0.95f) {
                                            float f36 = fArr[i2];
                                            if (f36 > 0.02f && f36 < 0.98f) {
                                                fArr[1] = 0.25f;
                                                if (l8c.I.o()) {
                                                    f19 = 0.35f;
                                                } else {
                                                    f19 = 0.65f;
                                                }
                                                fArr[i2] = f19;
                                                paint2.setColor(or2.a(fArr));
                                                z2 = true;
                                                rm1Var.m = z2;
                                            }
                                        }
                                        fArr[1] = f32;
                                        if (l8c.I.o()) {
                                            f18 = 0.38f;
                                        } else {
                                            f18 = 0.7f;
                                        }
                                        fArr[i2] = f18;
                                        paint2.setColor(or2.a(fArr));
                                        z2 = true;
                                        rm1Var.m = z2;
                                    } else if (!rm1Var.l) {
                                        try {
                                            int b = le0VarArr[z5 ? 1 : 0].b();
                                            le0 le0Var = le0VarArr[z5 ? 1 : 0];
                                            boolean z8 = le0Var.g;
                                            int i17 = le0Var.e;
                                            if (z8) {
                                                f16 = 0.95f;
                                                j8c i18 = l8c.I.i(z5);
                                                k8c k8cVar = l8c.I;
                                                if (i18 != null) {
                                                    i7 = i18.c;
                                                } else {
                                                    i7 = 0;
                                                }
                                                i17 = l8c.y(k8cVar, i7, i17);
                                            } else {
                                                f16 = 0.95f;
                                            }
                                            int f37 = or2.f(0.5f, b, i17);
                                            float[] fArr2 = new float[3];
                                            or2.j(f37, fArr2);
                                            float f38 = fArr2[1];
                                            if (f38 > 0.05f && f38 < f16) {
                                                fArr2[1] = Utilities.i(f38 - 0.06f, 0.4f, f32);
                                                fArr2[i2] = Utilities.i(fArr2[i2] - 0.08f, 0.5f, 0.2f);
                                            } else {
                                                fArr2[i2] = Utilities.i(fArr2[i2] - f30, 0.6f, 0.3f);
                                            }
                                            paint2.setColor(or2.a(fArr2));
                                            z = true;
                                        } catch (Exception e3) {
                                            z = true;
                                            tk4.g(e3, true);
                                        }
                                        rm1Var.l = z;
                                    }
                                }
                            }
                            RectF rectF7 = cn.P;
                            canvas2.drawRoundRect(rectF7, cn.M(f4), cn.M(f4), paint2);
                            rectF7.inset((-cn.M(1.0f)) / f5, (-cn.M(1.0f)) / f5);
                            paint3.setStrokeWidth(cn.M(1.0f));
                            canvas2.drawRoundRect(rectF7, cn.M(f4), cn.M(f4), paint3);
                        } else {
                            f9 = 32.0f;
                        }
                        canvas2.restore();
                        int i19 = this.m;
                        TextPaint textPaint = rm1Var.d;
                        canvas2.save();
                        float a2 = v71Var.a(0.075f);
                        float f39 = i19;
                        canvas2.scale(a2, a2, f39 / f5, cn.M(99.0f) / f5);
                        StaticLayout staticLayout = rm1Var.f;
                        if (staticLayout != null && staticLayout.getWidth() == i19) {
                            i3 = i2;
                        } else {
                            CharSequence charSequence = rm1Var.e;
                            i3 = i2;
                            rm1Var.f = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i19).setMaxLines(i3).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(0).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
                        }
                        if (rm1Var.f != null) {
                            canvas2.save();
                            canvas2.translate((i19 - rm1Var.f.getWidth()) / f5, cn.M(66.33f));
                            i4 = 1;
                            if (imageReceiverArr.length <= 1) {
                                textPaint.setColor(l8c.u0(l8c.Pc, eg2Var2.pc));
                            } else {
                                textPaint.setColor(l8c.u0(l8c.s6, eg2Var2.pc));
                            }
                            textPaint.setAlpha((int) (textPaint.getAlpha() * f31));
                            rm1Var.f.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i4 = 1;
                        }
                        if (z4cVar2 != null) {
                            z4cVar2.p = i19 - cn.M(f9);
                            if (drawable != null) {
                                f11 = 17.0f;
                            } else {
                                f11 = f4;
                            }
                            float j2 = (f39 - (z4cVar2.j() + cn.M(f11))) / f5;
                            float M7 = cn.M(54.0f) + cn.M(4.165f);
                            if (drawable != null) {
                                if (z7) {
                                    f13 = z4cVar2.j() + cn.M(1.33f);
                                } else {
                                    f13 = 0.0f;
                                }
                                int M8 = (int) (f13 + j2 + cn.M(3.0f));
                                int x = (int) xyb.x(drawable.getIntrinsicHeight(), f5, 0.625f, M7);
                                if (z7) {
                                    f14 = z4cVar2.j() + cn.M(1.33f);
                                } else {
                                    f14 = 0.0f;
                                }
                                drawable.setBounds(M8, x, (int) ((drawable.getIntrinsicWidth() * 0.625f) + f14 + j2 + cn.M(3.0f)), (int) y50.B(drawable.getIntrinsicHeight(), 2.0f, 0.625f, M7));
                                drawable.draw(canvas2);
                            }
                            z4c z4cVar3 = rm1Var.k;
                            if (!z7) {
                                f12 = 12.66f;
                            } else {
                                f12 = 4.0f;
                            }
                            float M9 = cn.M(f12) + j2;
                            Canvas canvas3 = canvas2;
                            f10 = f30;
                            i5 = i13;
                            i6 = i14;
                            z4cVar3.c(M9, M7, f31, -1, canvas3);
                            canvas2 = canvas3;
                        } else {
                            f10 = f30;
                            i5 = i13;
                            i6 = i14;
                        }
                        canvas2.restore();
                        canvas2.restore();
                        max2 = i15 + 1;
                        floor = i5;
                        ceil = i6;
                        f30 = f10;
                        i2 = i3;
                        i9 = i4;
                        M4 = f33;
                        arrayList = arrayList3;
                        rectF3 = rectF6;
                        eg2Var = eg2Var3;
                        f20 = 0.0f;
                        z3 = false;
                        f5 = 2.0f;
                    }
                    f7 = f30;
                    f8 = 0.02f;
                } else {
                    f7 = 0.1f;
                    f8 = 0.02f;
                }
                float f40 = M4;
                int i20 = ceil;
                eg2 eg2Var4 = eg2Var;
                RectF rectF8 = rectF3;
                int i21 = floor;
                if (e > 0.0f) {
                    this.q.rewind();
                    for (int max3 = Math.max(0, i21); max3 < i20; max3++) {
                        Path path = this.q;
                        float f41 = (max3 * f40) + M3;
                        float f42 = this.m;
                        Path.Direction direction = Path.Direction.CW;
                        path.addCircle((f42 / 2.0f) + f41, (cn.M(54.0f) / 2.0f) + cn.M(10.0f), cn.M(54.0f) / 2.0f, direction);
                        float f43 = f42 * 0.4f;
                        RectF rectF9 = cn.P;
                        rectF9.set(ds1.x(f42, f43, 2.0f, f41), cn.M(69.0f), rl4.x(f42, f43, 2.0f, f41), cn.M(79.0f));
                        path.addRoundRect(rectF9, cn.M(3.0f), cn.M(3.0f), direction);
                        float f44 = f42 * 0.35f;
                        rectF9.set(ds1.x(f42, f44, 2.0f, f41), cn.M(83.0f), rl4.x(f42, f44, 2.0f, f41), cn.M(91.0f));
                        path.addRoundRect(rectF9, cn.M(2.5f), cn.M(2.5f), direction);
                    }
                    if (this.r == null) {
                        do6 do6Var = new do6();
                        this.r = do6Var;
                        do6Var.m(this.q);
                        this.r.D = false;
                    }
                    int u02 = l8c.u0(l8c.A6, eg2Var4.pc);
                    this.r.h(l8c.q1(0.05f, u02), l8c.q1(0.15f, u02), l8c.q1(f7, u02), l8c.q1(0.3f, u02));
                    do6 do6Var2 = this.r;
                    do6Var2.t = 1.5f;
                    do6Var2.setAlpha((int) (e * 255.0f));
                    canvas2.save();
                    rectF = rectF8;
                    canvas2.translate(0.0f, rectF.bottom - cn.M(99.0f));
                    this.r.draw(canvas2);
                    canvas2.restore();
                } else {
                    rectF = rectF8;
                }
                float a3 = this.x.a(f8);
                float M10 = rectF.right - cn.M(f6);
                float M11 = rectF.top + cn.M(f6);
                canvas2.save();
                canvas2.scale(a3, a3, M10, M11);
                Paint paint4 = this.y;
                paint4.setStrokeWidth(cn.M(1.33f));
                canvas2.drawLine(M10 - cn.M(4.0f), M11 - cn.M(4.0f), M10 + cn.M(4.0f), M11 + cn.M(4.0f), paint4);
                canvas.drawLine(M10 - cn.M(4.0f), M11 + cn.M(4.0f), M10 + cn.M(4.0f), M11 - cn.M(4.0f), paint4);
                this.w.set(M10 - cn.M(12.0f), M11 - cn.M(12.0f), M10 + cn.M(12.0f), M11 + cn.M(12.0f));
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

    public final void e(fi7 fi7Var) {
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
        this.b = fi7Var.K1;
        this.d = fi7Var;
        this.c = fi7.E0(fi7Var.k);
        pq7.v1(this.b).N0(Long.valueOf(-this.c));
        this.e = -this.c;
        Typeface o = cn.o();
        TextPaint textPaint = this.f;
        textPaint.setTypeface(o);
        textPaint.setTextSize(cn.M(14.0f));
        int i4 = l8c.Tc;
        eg2 eg2Var = this.a;
        textPaint.setColor(l8c.u0(i4, eg2Var.pc));
        this.g = new StaticLayout(xo6.M0(2131752322, null), textPaint, this.d.p1(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
        paint.setColor(l8c.u0(l8c.Q5, eg2Var.pc));
        eg2Var.y0 = cn.M(14.66f) + this.j;
        int i6 = 0;
        while (true) {
            arrayList = this.p;
            if (i6 >= arrayList.size()) {
                break;
            }
            rm1 rm1Var = (rm1) arrayList.get(i6);
            int i7 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = rm1Var.c;
                if (i7 < imageReceiverArr.length) {
                    imageReceiverArr[i7].J();
                    i7++;
                }
            }
            i6++;
        }
        arrayList.clear();
        qp7 M0 = pq7.v1(this.b).M0(this.c);
        if (M0 != null) {
            arrayList2 = new ArrayList(M0.b);
        } else {
            arrayList2 = new ArrayList();
        }
        int i8 = 0;
        while (i8 < arrayList2.size()) {
            TLObject tLObject4 = (TLObject) arrayList2.get(i8);
            if ((tLObject4 instanceof TLRPC.Chat) && !hh2.r0((TLRPC.Chat) tLObject4)) {
                arrayList2.remove(i8);
                i8--;
            }
            i8++;
        }
        if (!arrayList2.isEmpty() && (hwc.h(this.b).p() || arrayList2.size() != 1)) {
            z = false;
        } else {
            z = true;
        }
        this.s = z;
        if (!z) {
            int size = arrayList2.size();
            if (!hwc.h(this.b).p() && M0.c > 0) {
                size = Math.min(size - 1, pq7.v1(this.b).r4.f2.f());
            }
            int min = Math.min(size, 10);
            for (int i9 = 0; i9 < min; i9++) {
                arrayList.add(new rm1(eg2Var, (TLObject) arrayList2.get(i9)));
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
                arrayList.add(new rm1(eg2Var, new TLObject[]{tLObject, tLObject2, tLObject3}, (arrayList2.size() + M0.c) - min));
            }
        }
        if (this.u == null) {
            if (this.c > 0) {
                i = 2131744843;
            } else {
                i = 2131744841;
            }
            z4c z4cVar = new z4c(xo6.M0(i, null), 14.0f, cn.o());
            z4cVar.o = true;
            this.u = z4cVar;
        }
        if (d()) {
            eg2Var.y0 = cn.M(144.0f) + eg2Var.y0;
            this.k.setColor(l8c.u0(l8c.la, eg2Var.pc));
        }
        float size2 = ((arrayList.size() - 1) * cn.M(9.0f)) + (arrayList.size() * this.m);
        this.o = size2;
        this.n = Utilities.i(this.n, size2, 0.0f);
    }
}
