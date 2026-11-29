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
public final class mk1 {
    public boolean A;
    public float B;
    public VelocityTracker C;
    public final vx9 D;
    public lk1 E;
    public vj1 F;
    public final bd2 a;
    public int b;
    public long c;
    public s67 d;
    public long e;
    public StaticLayout g;
    public float h;
    public float i;
    public int j;
    public float n;
    public float o;
    public uc6 r;
    public final mn t;
    public qnb u;
    public final v51 x;
    public boolean z;
    public final TextPaint f = new TextPaint(1);
    public final Paint k = new Paint(1);
    private final Path l = new Path();
    public int m = hm.L(66.0f);
    public final ArrayList p = new ArrayList();
    private final Path q = new Path();
    public final RectF v = new RectF();
    public final RectF w = new RectF();
    public final Paint y = new Paint(1);
    public boolean s = true;

    public mk1(bd2 bd2Var) {
        this.a = bd2Var;
        this.D = new vx9(bd2Var.getContext(), null);
        this.x = new v51(bd2Var);
        this.t = new mn(350L, bd2Var, r53.h);
    }

    public final boolean a(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk1.a(android.view.MotionEvent):boolean");
    }

    public final void b() {
        vx9 vx9Var = this.D;
        if (vx9Var.b()) {
            float f = vx9Var.j;
            this.n = f;
            this.n = Utilities.i(f, this.o - (this.v.width() - hm.L(14.0f)), 0.0f);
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
        bd2 bd2Var = this.a;
        id2 id2Var = bd2Var.vb;
        if (this.d != null) {
            b();
            float f21 = 0.0f;
            if (this.g != null) {
                canvas.save();
                float width = (bd2Var.getWidth() - this.g.getWidth()) / 2.0f;
                RectF rectF2 = hm.P;
                rectF2.set((this.h + width) - hm.L(8.66f), hm.L(4.0f), this.i + width + hm.L(8.66f), hm.L(10.66f) + this.j);
                bd2Var.w1(canvas, rectF2, hm.L(11.0f));
                canvas.translate(width, hm.L(7.33f));
                this.f.setColor(brb.v0(brb.Zc, bd2Var.dc));
                this.g.draw(canvas);
                canvas.restore();
                f = hm.L(10.66f) + this.j + 0.0f;
            } else {
                f = 0.0f;
            }
            if (id2Var.M2) {
                if (d()) {
                    f2 = id2Var.L1;
                } else {
                    f2 = 1.0f - id2Var.L1;
                }
            } else if (d()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            float i7 = Utilities.i((f2 - 0.3f) / 0.7f, 1.0f, 0.0f);
            if (i7 > 0.0f) {
                int width2 = bd2Var.getWidth() - hm.L(18.0f);
                if (width2 > hm.L(441.0f)) {
                    max = hm.L(66.0f);
                } else {
                    max = Math.max((width2 / 4.5f) - hm.L(9.0f), hm.L(66.0f));
                }
                this.m = (int) max;
                ArrayList arrayList2 = this.p;
                int i8 = 1;
                this.o = ((arrayList2.size() - 1) * hm.L(9.0f)) + (arrayList2.size() * i);
                int min = (int) Math.min(width2, this.m * 6.5f);
                RectF rectF3 = this.v;
                rectF3.set((bd2Var.getWidth() - min) / 2.0f, hm.L(10.0f) + f, (bd2Var.getWidth() + min) / 2.0f, f + hm.L(138.0f));
                this.n = Utilities.i(this.n, this.o - (rectF3.width() - hm.L(14.0f)), 0.0f);
                if (Math.abs(i7 - (-1.0f)) < 0.001f) {
                    f6 = 2.0f;
                    f5 = 9.0f;
                    f3 = 6.0f;
                    f4 = 8.0f;
                } else {
                    float L = hm.L(16.66f) * 2.0f;
                    float f22 = rectF3.bottom;
                    f3 = 6.0f;
                    this.l.rewind();
                    RectF rectF4 = hm.P;
                    f4 = 8.0f;
                    float f23 = rectF3.left;
                    f5 = 9.0f;
                    float f24 = rectF3.top;
                    f6 = 2.0f;
                    rectF4.set(f23, f24, f23 + L, f24 + L);
                    this.l.arcTo(rectF4, -90.0f, -90.0f);
                    float f25 = rectF3.left;
                    float f26 = f22 - L;
                    rectF4.set(f25, f26, f25 + L, f22);
                    this.l.arcTo(rectF4, -180.0f, -90.0f);
                    float f27 = rectF3.right;
                    rectF4.set(f27 - L, f26, f27, f22);
                    this.l.arcTo(rectF4, -270.0f, -90.0f);
                    float f28 = rectF3.right;
                    float f29 = rectF3.top;
                    rectF4.set(f28 - L, f29, f28, L + f29);
                    this.l.arcTo(rectF4, 0.0f, -90.0f);
                    this.l.lineTo(rectF3.centerX() + hm.L(8.0f), rectF3.top);
                    this.l.lineTo(rectF3.centerX(), rectF3.top - hm.L(6.0f));
                    this.l.lineTo(rectF3.centerX() - hm.L(8.0f), rectF3.top);
                    this.l.close();
                }
                canvas.save();
                float f30 = (i7 * 0.6f) + 0.4f;
                canvas.scale(f30, f30, rectF3.centerX(), rectF3.top - hm.L(f3));
                int v0 = brb.v0(brb.ra, bd2Var.dc);
                Paint paint = this.k;
                paint.setColor(v0);
                paint.setAlpha((int) (i7 * 255.0f));
                paint.setShadowLayer(hm.N(1.0f), 0.0f, hm.N(0.33f), co2.p(-16777216, (int) (27.0f * i7)));
                canvas.drawPath(this.l, paint);
                canvas.clipPath(this.l);
                qnb qnbVar = this.u;
                if (qnbVar != null) {
                    f7 = 20.0f;
                    arrayList = arrayList2;
                    qnbVar.c(rectF3.left + hm.L(17.0f), rectF3.top + hm.L(20.0f), i7, brb.v0(brb.G6, bd2Var.dc), canvas);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    f7 = 20.0f;
                    arrayList = arrayList2;
                }
                float d = this.t.d(this.s);
                float L2 = (rectF3.left + hm.L(7.0f)) - this.n;
                float L3 = hm.L(f5) + this.m;
                int floor = (int) Math.floor(((rectF3.left - min) - L2) / L3);
                int ceil = (int) Math.ceil((rectF3.right - L2) / L3);
                boolean z3 = false;
                if (d < 1.0f) {
                    int max2 = Math.max(0, floor);
                    float f31 = 0.1f;
                    while (max2 < Math.min(ceil + 1, arrayList.size())) {
                        lk1 lk1Var = (lk1) arrayList.get(max2);
                        canvas2.save();
                        float f32 = f21;
                        canvas2.translate((max2 * L3) + L2, rectF3.bottom - hm.L(99.0f));
                        int i9 = this.m;
                        float f33 = (1.0f - d) * i7;
                        rc0[] rc0VarArr = lk1Var.b;
                        boolean z4 = lk1Var.g;
                        boolean z5 = z3;
                        Drawable drawable = lk1Var.h;
                        int i10 = i8;
                        ImageReceiver[] imageReceiverArr = lk1Var.c;
                        float f34 = L3;
                        bd2 bd2Var2 = lk1Var.a;
                        int i11 = floor;
                        v51 v51Var = lk1Var.n;
                        int i12 = ceil;
                        qnb qnbVar2 = lk1Var.k;
                        int i13 = max2;
                        Paint paint2 = lk1Var.j;
                        canvas2.save();
                        float a = v51Var.a(0.075f);
                        float f35 = i9;
                        float f36 = f35 / f6;
                        canvas2.scale(a, a, f36, hm.L(99.0f) / f6);
                        Paint paint3 = lk1Var.i;
                        paint3.setStrokeWidth(hm.L(2.66f));
                        paint3.setColor(brb.v0(brb.ra, bd2Var2.dc));
                        int length = imageReceiverArr.length - 1;
                        while (length >= 0) {
                            int i14 = length;
                            float length2 = (f36 - (((imageReceiverArr.length - 1) * hm.L(7.0f)) / f6)) + (hm.L(7.0f) * i14);
                            float L4 = (hm.L(54.0f) / f6) + hm.L(10.0f);
                            ArrayList arrayList3 = arrayList;
                            RectF rectF5 = rectF3;
                            if (imageReceiverArr.length > i10) {
                                canvas2.drawCircle(length2, L4, hm.L(54.0f) / f6, paint3);
                            }
                            imageReceiverArr[i14].i0(length2 - (hm.L(54.0f) / f6), L4 - (hm.L(54.0f) / f6), hm.L(54.0f), hm.L(54.0f));
                            imageReceiverArr[i14].setAlpha(f33);
                            imageReceiverArr[i14].h(canvas2, null);
                            length = i14 - 1;
                            arrayList = arrayList3;
                            rectF3 = rectF5;
                            bd2Var = bd2Var;
                            i10 = 1;
                        }
                        bd2 bd2Var3 = bd2Var;
                        ArrayList arrayList4 = arrayList;
                        RectF rectF6 = rectF3;
                        if (qnbVar2 != null) {
                            qnbVar2.p = i9 - hm.L(32.0f);
                            if (drawable != null) {
                                f16 = 17.0f;
                            } else {
                                f16 = f4;
                            }
                            float j = qnbVar2.j() + hm.L(f16);
                            float L5 = hm.L(1.0f) + hm.L(54.0f) + hm.L(10.0f);
                            f10 = 32.0f;
                            i2 = 2;
                            hm.P.set((f35 - j) / f6, L5 - hm.L(14.33f), (f35 + j) / f6, L5);
                            if (!lk1Var.m) {
                                if (z4) {
                                    paint2.setColor(brb.v(brb.v0(brb.ra, bd2Var2.dc), brb.p1(0.85f, brb.v0(brb.y6, bd2Var2.dc))));
                                    lk1Var.m = true;
                                } else {
                                    Drawable drawable2 = imageReceiverArr[z5 ? 1 : 0].n0;
                                    if (drawable2 instanceof BitmapDrawable) {
                                        Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                        try {
                                            fArr = new float[3];
                                            co2.j(bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() - 2), fArr);
                                            f18 = fArr[1];
                                        } catch (Exception e) {
                                            z2 = true;
                                            fd4.g(e, true);
                                        }
                                        if (f18 > 0.05f && f18 < 0.95f) {
                                            float f37 = fArr[2];
                                            if (f37 > 0.02f && f37 < 0.98f) {
                                                fArr[1] = 0.25f;
                                                if (brb.I.o()) {
                                                    f20 = 0.35f;
                                                } else {
                                                    f20 = 0.65f;
                                                }
                                                fArr[2] = f20;
                                                paint2.setColor(co2.a(fArr));
                                                z2 = true;
                                                lk1Var.m = z2;
                                            }
                                        }
                                        fArr[1] = f32;
                                        if (brb.I.o()) {
                                            f19 = 0.38f;
                                        } else {
                                            f19 = 0.7f;
                                        }
                                        fArr[2] = f19;
                                        paint2.setColor(co2.a(fArr));
                                        z2 = true;
                                        lk1Var.m = z2;
                                    } else if (!lk1Var.l) {
                                        try {
                                            int b = rc0VarArr[z5 ? 1 : 0].b();
                                            rc0 rc0Var = rc0VarArr[z5 ? 1 : 0];
                                            boolean z6 = rc0Var.g;
                                            int i15 = rc0Var.e;
                                            if (z6) {
                                                f17 = 0.95f;
                                                zqb i16 = brb.I.i(z5);
                                                arb arbVar = brb.I;
                                                if (i16 != null) {
                                                    i6 = i16.c;
                                                } else {
                                                    i6 = 0;
                                                }
                                                i15 = brb.B(arbVar, i6, i15);
                                            } else {
                                                f17 = 0.95f;
                                            }
                                            int f38 = co2.f(0.5f, b, i15);
                                            float[] fArr2 = new float[3];
                                            co2.j(f38, fArr2);
                                            float f39 = fArr2[1];
                                            if (f39 > 0.05f && f39 < f17) {
                                                fArr2[1] = Utilities.i(f39 - 0.06f, 0.4f, f32);
                                                fArr2[2] = Utilities.i(fArr2[2] - 0.08f, 0.5f, 0.2f);
                                            } else {
                                                fArr2[2] = Utilities.i(fArr2[2] - f31, 0.6f, 0.3f);
                                            }
                                            paint2.setColor(co2.a(fArr2));
                                            z = true;
                                        } catch (Exception e2) {
                                            z = true;
                                            fd4.g(e2, true);
                                        }
                                        lk1Var.l = z;
                                    }
                                }
                            }
                            RectF rectF7 = hm.P;
                            canvas2.drawRoundRect(rectF7, hm.L(f4), hm.L(f4), paint2);
                            rectF7.inset((-hm.L(1.0f)) / f6, (-hm.L(1.0f)) / f6);
                            paint3.setStrokeWidth(hm.L(1.0f));
                            canvas2.drawRoundRect(rectF7, hm.L(f4), hm.L(f4), paint3);
                        } else {
                            f10 = 32.0f;
                            i2 = 2;
                        }
                        canvas2.restore();
                        int i17 = this.m;
                        TextPaint textPaint = lk1Var.d;
                        canvas2.save();
                        float a2 = v51Var.a(0.075f);
                        float f40 = i17;
                        canvas2.scale(a2, a2, f40 / f6, hm.L(99.0f) / f6);
                        StaticLayout staticLayout = lk1Var.f;
                        if (staticLayout == null || staticLayout.getWidth() != i17) {
                            CharSequence charSequence = lk1Var.e;
                            lk1Var.f = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i17).setMaxLines(i2).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(0).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
                        }
                        if (lk1Var.f != null) {
                            canvas2.save();
                            canvas2.translate((i17 - lk1Var.f.getWidth()) / f6, hm.L(66.33f));
                            i3 = 1;
                            if (imageReceiverArr.length <= 1) {
                                textPaint.setColor(brb.v0(brb.Vc, bd2Var2.dc));
                            } else {
                                textPaint.setColor(brb.v0(brb.y6, bd2Var2.dc));
                            }
                            textPaint.setAlpha((int) (textPaint.getAlpha() * f33));
                            lk1Var.f.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = 1;
                        }
                        if (qnbVar2 != null) {
                            qnbVar2.p = i17 - hm.L(f10);
                            if (drawable != null) {
                                f12 = 17.0f;
                            } else {
                                f12 = f4;
                            }
                            float j2 = (f40 - (qnbVar2.j() + hm.L(f12))) / f6;
                            float L6 = hm.L(54.0f) + hm.L(4.165f);
                            if (drawable != null) {
                                if (z4) {
                                    f14 = qnbVar2.j() + hm.L(1.33f);
                                } else {
                                    f14 = 0.0f;
                                }
                                int L7 = (int) (f14 + j2 + hm.L(3.0f));
                                int x = (int) mk9.x(drawable.getIntrinsicHeight(), f6, 0.625f, L6);
                                if (z4) {
                                    f15 = qnbVar2.j() + hm.L(1.33f);
                                } else {
                                    f15 = 0.0f;
                                }
                                drawable.setBounds(L7, x, (int) ((drawable.getIntrinsicWidth() * 0.625f) + f15 + j2 + hm.L(3.0f)), (int) b10.B(drawable.getIntrinsicHeight(), 2.0f, 0.625f, L6));
                                drawable.draw(canvas2);
                            }
                            qnb qnbVar3 = lk1Var.k;
                            if (!z4) {
                                f13 = 12.66f;
                            } else {
                                f13 = 4.0f;
                            }
                            float L8 = hm.L(f13) + j2;
                            Canvas canvas3 = canvas2;
                            f11 = f31;
                            i4 = i11;
                            i5 = i12;
                            qnbVar3.c(L8, L6, f33, -1, canvas3);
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
                        L3 = f34;
                        arrayList = arrayList4;
                        rectF3 = rectF6;
                        bd2Var = bd2Var3;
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
                float f41 = L3;
                int i18 = ceil;
                bd2 bd2Var4 = bd2Var;
                RectF rectF8 = rectF3;
                int i19 = floor;
                if (d > 0.0f) {
                    this.q.rewind();
                    for (int max3 = Math.max(0, i19); max3 < i18; max3++) {
                        Path path = this.q;
                        float f42 = (max3 * f41) + L2;
                        float f43 = this.m;
                        Path.Direction direction = Path.Direction.CW;
                        path.addCircle((f43 / 2.0f) + f42, (hm.L(54.0f) / 2.0f) + hm.L(10.0f), hm.L(54.0f) / 2.0f, direction);
                        float f44 = f43 * 0.4f;
                        RectF rectF9 = hm.P;
                        rectF9.set(bq1.z(f43, f44, 2.0f, f42), hm.L(69.0f), te4.e(f43, f44, 2.0f, f42), hm.L(79.0f));
                        path.addRoundRect(rectF9, hm.L(3.0f), hm.L(3.0f), direction);
                        float f45 = f43 * 0.35f;
                        rectF9.set(bq1.z(f43, f45, 2.0f, f42), hm.L(83.0f), te4.e(f43, f45, 2.0f, f42), hm.L(91.0f));
                        path.addRoundRect(rectF9, hm.L(2.5f), hm.L(2.5f), direction);
                    }
                    if (this.r == null) {
                        uc6 uc6Var = new uc6();
                        this.r = uc6Var;
                        uc6Var.l(this.q);
                        this.r.D = false;
                    }
                    int v02 = brb.v0(brb.G6, bd2Var4.dc);
                    this.r.g(brb.p1(0.05f, v02), brb.p1(0.15f, v02), brb.p1(f8, v02), brb.p1(0.3f, v02));
                    uc6 uc6Var2 = this.r;
                    uc6Var2.t = 1.5f;
                    uc6Var2.setAlpha((int) (d * 255.0f));
                    canvas2.save();
                    rectF = rectF8;
                    canvas2.translate(0.0f, rectF.bottom - hm.L(99.0f));
                    this.r.draw(canvas2);
                    canvas2.restore();
                } else {
                    rectF = rectF8;
                }
                float a3 = this.x.a(f9);
                float L9 = rectF.right - hm.L(f7);
                float L10 = rectF.top + hm.L(f7);
                canvas2.save();
                canvas2.scale(a3, a3, L9, L10);
                Paint paint4 = this.y;
                paint4.setStrokeWidth(hm.L(1.33f));
                canvas2.drawLine(L9 - hm.L(4.0f), L10 - hm.L(4.0f), L9 + hm.L(4.0f), L10 + hm.L(4.0f), paint4);
                canvas.drawLine(L9 - hm.L(4.0f), L10 + hm.L(4.0f), L9 + hm.L(4.0f), L10 - hm.L(4.0f), paint4);
                this.w.set(L9 - hm.L(12.0f), L10 - hm.L(12.0f), L9 + hm.L(12.0f), L10 + hm.L(12.0f));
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

    public final void e(s67 s67Var) {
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
        this.b = s67Var.K1;
        this.d = s67Var;
        this.c = s67.B0(s67Var.k);
        ye7.t1(this.b).N0(Long.valueOf(-this.c));
        this.e = -this.c;
        Typeface o = hm.o();
        TextPaint textPaint = this.f;
        textPaint.setTypeface(o);
        textPaint.setTextSize(hm.L(14.0f));
        int i4 = brb.Zc;
        bd2 bd2Var = this.a;
        textPaint.setColor(brb.v0(i4, bd2Var.dc));
        this.g = new StaticLayout(nd6.M0(2131752331, null), textPaint, this.d.l1(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
        paint.setColor(brb.v0(brb.W5, bd2Var.dc));
        bd2Var.v0 = hm.L(14.66f) + this.j;
        int i6 = 0;
        while (true) {
            arrayList = this.p;
            if (i6 >= arrayList.size()) {
                break;
            }
            lk1 lk1Var = (lk1) arrayList.get(i6);
            int i7 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = lk1Var.c;
                if (i7 < imageReceiverArr.length) {
                    imageReceiverArr[i7].K();
                    i7++;
                }
            }
            i6++;
        }
        arrayList.clear();
        ae7 M0 = ye7.t1(this.b).M0(this.c);
        if (M0 != null) {
            arrayList2 = new ArrayList(M0.b);
        } else {
            arrayList2 = new ArrayList();
        }
        int i8 = 0;
        while (i8 < arrayList2.size()) {
            TLObject tLObject4 = (TLObject) arrayList2.get(i8);
            if ((tLObject4 instanceof TLRPC.Chat) && !de2.r0((TLRPC.Chat) tLObject4)) {
                arrayList2.remove(i8);
                i8--;
            }
            i8++;
        }
        if (!arrayList2.isEmpty() && (aec.h(this.b).p() || arrayList2.size() != 1)) {
            z = false;
        } else {
            z = true;
        }
        this.s = z;
        if (!z) {
            int size = arrayList2.size();
            if (!aec.h(this.b).p() && M0.c > 0) {
                size = Math.min(size - 1, ye7.t1(this.b).m4.Y1.f());
            }
            int min = Math.min(size, 10);
            for (int i9 = 0; i9 < min; i9++) {
                arrayList.add(new lk1(bd2Var, (TLObject) arrayList2.get(i9)));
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
                arrayList.add(new lk1(bd2Var, new TLObject[]{tLObject, tLObject2, tLObject3}, (arrayList2.size() + M0.c) - min));
            }
        }
        if (this.u == null) {
            if (this.c > 0) {
                i = 2131745015;
            } else {
                i = 2131745013;
            }
            qnb qnbVar = new qnb(nd6.M0(i, null), 14.0f, hm.o());
            qnbVar.o = true;
            this.u = qnbVar;
        }
        if (d()) {
            bd2Var.v0 = hm.L(144.0f) + bd2Var.v0;
            this.k.setColor(brb.v0(brb.ra, bd2Var.dc));
        }
        float size2 = ((arrayList.size() - 1) * hm.L(9.0f)) + (arrayList.size() * this.m);
        this.o = size2;
        this.n = Utilities.i(this.n, size2, 0.0f);
    }
}
