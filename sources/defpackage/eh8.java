package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
public final class eh8 {
    public static Paint B;
    public static final RectF C = new RectF();
    public int A;
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final TextPaint d;
    public final TextPaint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    private final Path j;
    public final Matrix k;
    public final RectF l;
    public final RectF m;
    public final Rect n;
    public final ArrayList o;
    public final ArrayList p;
    public final RectF q;
    public final RectF r;
    public final RectF s;
    public dh8 t;
    public boolean u;
    public float v;
    public float w;
    public bh8 x;
    public BitmapShader y;
    public int z;

    public eh8() {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.b = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.c = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.d = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.e = textPaint5;
        this.f = new Paint(3);
        Paint paint = new Paint();
        this.g = paint;
        this.h = new Paint(1);
        Paint paint2 = new Paint(1);
        this.i = paint2;
        this.j = new Path();
        this.k = new Matrix();
        this.l = new RectF();
        this.m = new RectF();
        this.n = new Rect();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        textPaint.setTextSize(hm.L(10.5f));
        textPaint.setTypeface(hm.o());
        textPaint2.setTextSize(hm.L(15.0f));
        textPaint3.setTextSize(hm.L(22.0f));
        textPaint4.setTextSize(hm.L(16.0f));
        textPaint4.setTypeface(hm.o());
        textPaint5.setTextSize(hm.L(12.0f));
        textPaint5.setColor(-16777216);
        paint.setFilterBitmap(false);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(hm.L(2.0f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
    }

    public static void c(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        RectF rectF = C;
        rectF.set(f, f2, f3 + f, f4 + f2);
        canvas.drawRoundRect(rectF, f5, f5, B);
    }

    public final void a(Bitmap bitmap, float f, float f2, float f3, float f4) {
        ch8 ch8Var = new ch8();
        ch8Var.a = bitmap;
        ch8Var.b.set(f, f2, f3 + f, f4 + f2);
        this.p.add(ch8Var);
    }

    public final dh8 b(float f, float f2, int i, Layout.Alignment alignment, TextPaint textPaint, CharSequence charSequence, boolean z) {
        int i2;
        if (!TextUtils.isEmpty(charSequence) && i > 0) {
            CharSequence ellipsize = TextUtils.ellipsize(charSequence.toString().replace('\n', ' '), textPaint, i, TextUtils.TruncateAt.END);
            if (z) {
                i2 = Math.min(i, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())));
            } else {
                i2 = i;
            }
            ?? obj = new Object();
            obj.a = new StaticLayout(ellipsize, textPaint, Math.max(1, i2), alignment, 1.0f, 0.0f, false);
            obj.b = f;
            obj.c = f2;
            this.o.add(obj);
            return obj;
        }
        return null;
    }

    public final void d(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        if (this.x == null) {
            return;
        }
        int i = (int) (255.0f * f3);
        canvas.save();
        canvas.translate(f, f2);
        float f4 = rectF.left - f;
        float f5 = rectF.top - f2;
        float f6 = rectF.right - f;
        float f7 = rectF.bottom - f2;
        RectF rectF2 = this.l;
        rectF2.set(f4, f5, f6, f7);
        int i2 = this.x.b;
        Paint paint = this.h;
        paint.setColor(i2);
        paint.setAlpha(i);
        canvas.drawRect(rectF2, paint);
        BitmapShader bitmapShader = this.y;
        Paint paint2 = this.f;
        if (bitmapShader != null) {
            Bitmap bitmap = this.x.n;
            float max = Math.max(rectF2.width() / bitmap.getWidth(), rectF2.height() / bitmap.getHeight());
            Matrix matrix = this.k;
            matrix.setScale(max, max);
            matrix.postTranslate(((rectF2.width() - (bitmap.getWidth() * max)) / 2.0f) + rectF2.left, ((rectF2.height() - (bitmap.getHeight() * max)) / 2.0f) + rectF2.top);
            this.y.setLocalMatrix(matrix);
            paint2.setShader(this.y);
            paint2.setAlpha(i);
            canvas.drawRect(rectF2, paint2);
            paint2.setShader(null);
        }
        RectF rectF3 = this.s;
        int i3 = 0;
        if (!rectF3.isEmpty()) {
            float f8 = rectF2.left;
            float f9 = rectF3.top;
            float f10 = rectF2.right;
            float f11 = rectF3.bottom;
            RectF rectF4 = this.m;
            rectF4.set(f8, f9, f10, f11);
            int width = this.x.l.getWidth();
            int height = this.x.l.getHeight();
            Rect rect = this.n;
            rect.set(0, 0, width, height);
            int min = (int) Math.min(rect.height(), rect.width() * (rectF4.height() / rectF4.width()));
            int height2 = (rect.height() - min) / 2;
            rect.top = height2;
            rect.bottom = height2 + min;
            paint2.setAlpha(i);
            canvas.drawBitmap(this.x.l, rect, rectF4, paint2);
        }
        paint2.setAlpha(i);
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.p;
            if (i4 >= arrayList.size()) {
                break;
            }
            ch8 ch8Var = (ch8) arrayList.get(i4);
            canvas.drawBitmap(ch8Var.a, (Rect) null, ch8Var.b, paint2);
            i4++;
        }
        int i5 = this.x.d;
        TextPaint textPaint = this.a;
        textPaint.setColor(i5);
        int i6 = this.x.c;
        TextPaint textPaint2 = this.b;
        textPaint2.setColor(i6);
        int i7 = this.x.c;
        TextPaint textPaint3 = this.c;
        textPaint3.setColor(i7);
        int i8 = this.x.c;
        TextPaint textPaint4 = this.d;
        textPaint4.setColor(i8);
        textPaint.setAlpha((int) (textPaint.getAlpha() * f3));
        textPaint2.setAlpha(i);
        textPaint3.setAlpha(i);
        textPaint4.setAlpha(i);
        while (true) {
            ArrayList arrayList2 = this.o;
            if (i3 >= arrayList2.size()) {
                break;
            }
            dh8 dh8Var = (dh8) arrayList2.get(i3);
            canvas.save();
            canvas.translate(dh8Var.b, dh8Var.c);
            dh8Var.a.draw(canvas);
            canvas.restore();
            i3++;
        }
        if (this.u) {
            int i9 = this.x.c;
            Paint paint3 = this.i;
            paint3.setColor(i9);
            paint3.setAlpha(i);
            float L = hm.L(12.0f);
            this.j.rewind();
            this.j.moveTo(this.v - L, this.w);
            this.j.lineTo(this.v + L, this.w);
            this.j.moveTo((this.v + L) - hm.L(6.0f), this.w - hm.L(6.0f));
            this.j.lineTo(this.v + L, this.w);
            this.j.lineTo((this.v + L) - hm.L(6.0f), this.w + hm.L(6.0f));
            canvas.drawPath(this.j, paint3);
        }
        RectF rectF5 = this.q;
        if (!rectF5.isEmpty()) {
            paint.setColor(-1);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF5, hm.L(6.0f), hm.L(6.0f), paint);
            Paint paint4 = this.g;
            paint4.setAlpha(i);
            canvas.drawBitmap(this.x.q, (Rect) null, this.r, paint4);
            if (this.t != null) {
                this.e.setAlpha(i);
                canvas.save();
                dh8 dh8Var2 = this.t;
                canvas.translate(dh8Var2.b, dh8Var2.c);
                this.t.a.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    public final float e(ah8[] ah8VarArr, float f, int i, int i2, float f2, float f3) {
        TextPaint textPaint;
        float f4;
        TextPaint textPaint2;
        Layout.Alignment alignment;
        float f5;
        float f6;
        eh8 eh8Var = this;
        int min = Math.min(ah8VarArr.length, 4);
        if (min == 0) {
            return f;
        }
        int L = hm.L(10.0f);
        float[] fArr = new float[min];
        int i3 = 0;
        float f7 = 0.0f;
        while (true) {
            textPaint = eh8Var.b;
            f4 = f7;
            textPaint2 = eh8Var.a;
            if (i3 >= min) {
                break;
            }
            ah8 ah8Var = ah8VarArr[i3];
            String str = (String) ah8Var.b;
            if (str != null) {
                f5 = textPaint2.measureText(str);
            } else {
                f5 = 0.0f;
            }
            String str2 = (String) ah8Var.c;
            if (str2 != null) {
                f6 = textPaint.measureText(str2);
            } else {
                f6 = 0.0f;
            }
            float ceil = (float) Math.ceil(Math.max(f5, f6));
            fArr[i3] = ceil;
            f7 = ceil + f4;
            i3++;
        }
        int i4 = min - 1;
        float f8 = i2 - (L * i4);
        float f9 = L;
        byte b = 1;
        if (f4 > f8) {
            float f10 = f8 / f4;
            for (int i5 = 0; i5 < min; i5++) {
                fArr[i5] = (float) Math.floor(fArr[i5] * f10);
            }
        } else if (min > 1) {
            f9 += (f8 - f4) / i4;
        }
        float f11 = f9;
        float f12 = i;
        int i6 = 0;
        while (i6 < min) {
            ah8 ah8Var2 = ah8VarArr[i6];
            int i7 = (int) fArr[i6];
            if (min == b) {
                i7 = i2;
            }
            byte b2 = ah8Var2.a;
            if (b2 == b) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (b2 == 3) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (b2 == 2) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            } else if (min > b && i6 == i4) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (min > 2 && i6 > 0) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            eh8Var.b(f12, f, i7, alignment, textPaint2, (String) ah8Var2.b, false);
            b(f12, f + f2, i7, alignment, textPaint, (String) ah8Var2.c, false);
            f12 += fArr[i6] + f11;
            i6++;
            eh8Var = this;
            textPaint2 = textPaint2;
            b = 1;
        }
        return f + f2 + f3 + hm.L(12.0f);
    }

    public final int f(bh8 bh8Var, int i) {
        BitmapShader bitmapShader;
        Bitmap bitmap;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float max;
        float f9;
        float f10;
        float f11;
        boolean z;
        boolean z2;
        float f12;
        int i2;
        int i3;
        int i4;
        eh8 eh8Var;
        float f13;
        float f14;
        Bitmap bitmap2;
        float f15;
        float L;
        Bitmap bitmap3;
        float f16;
        float L2;
        float min;
        float f17;
        float f18;
        float f19;
        boolean z3;
        float measureText;
        int i5;
        float f20;
        float f21;
        float f22;
        float f23;
        int i6;
        if (this.x == bh8Var && this.z == i) {
            return this.A;
        }
        this.x = bh8Var;
        this.z = i;
        if (bh8Var.n != null) {
            Bitmap bitmap4 = bh8Var.n;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
        } else {
            bitmapShader = null;
        }
        this.y = bitmapShader;
        ArrayList arrayList = this.o;
        arrayList.clear();
        this.p.clear();
        this.t = null;
        this.u = false;
        RectF rectF = this.s;
        rectF.setEmpty();
        RectF rectF2 = this.q;
        rectF2.setEmpty();
        int L3 = hm.L(12.0f);
        int i7 = this.z;
        int i8 = i7 - (L3 << 1);
        float f24 = L3;
        float f25 = i7 - L3;
        TextPaint textPaint = this.a;
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float f26 = fontMetrics.descent - fontMetrics.ascent;
        TextPaint textPaint2 = this.b;
        Paint.FontMetrics fontMetrics2 = textPaint2.getFontMetrics();
        float f27 = fontMetrics2.descent - fontMetrics2.ascent;
        ah8[] ah8VarArr = this.x.f;
        float L4 = hm.L(28.0f);
        if (this.x.k != null) {
            f = 12.0f;
            float width = bitmap.getWidth() / this.x.k.getHeight();
            f4 = L4 * width;
            f2 = 0.0f;
            float f28 = i8 * 0.5f;
            if (f4 > f28) {
                f4 = f28;
                f3 = f28 / width;
            } else {
                f3 = L4;
            }
        } else {
            f = 12.0f;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
        }
        String str = this.x.e;
        TextPaint textPaint3 = this.d;
        if (str != null) {
            if (f4 > f2) {
                f5 = f25;
                i6 = hm.L(8.0f);
            } else {
                f5 = f25;
                i6 = 0;
            }
            f6 = textPaint3.measureText(this.x.e) + i6;
        } else {
            f5 = f25;
            f6 = f2;
        }
        float f29 = f6 + f4;
        TextPaint textPaint4 = textPaint3;
        int min2 = Math.min(2, ah8VarArr.length);
        if (min2 == 0) {
            f7 = f24;
            f8 = L4;
            max = f2;
        } else {
            float f30 = i8;
            f7 = f24;
            f8 = L4;
            max = Math.max(f30 / 4.0f, ((f30 - Math.min(f29, f30 * 0.5f)) - (hm.L(f) * min2)) / min2);
        }
        int length = ah8VarArr.length - 1;
        float f31 = f2;
        while (length >= 0 && length >= ah8VarArr.length - 2) {
            ah8 ah8Var = ah8VarArr[length];
            int i9 = (int) max;
            float f32 = max;
            String str2 = (String) ah8Var.b;
            if (str2 != null) {
                f22 = textPaint.measureText(str2);
            } else {
                f22 = f2;
            }
            int i10 = length;
            String str3 = (String) ah8Var.c;
            if (str3 != null) {
                f23 = textPaint2.measureText(str3);
            } else {
                f23 = f2;
            }
            TextPaint textPaint5 = textPaint2;
            float min3 = Math.min(i9, (float) Math.ceil(Math.max(f22, f23)));
            float f33 = f5 - min3;
            String str4 = (String) ah8Var.b;
            int i11 = (int) min3;
            ah8[] ah8VarArr2 = ah8VarArr;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_OPPOSITE;
            float f34 = f7;
            b(f33, f34, i11, alignment, textPaint, str4, false);
            b(f33, f34 + f26, i11, alignment, textPaint5, (String) ah8Var.c, false);
            f31 = Math.max(f31, f26 + f27);
            f5 = f33 - hm.L(f);
            length = i10 - 1;
            textPaint2 = textPaint5;
            f4 = f4;
            ah8VarArr = ah8VarArr2;
            L3 = L3;
            max = f32;
            textPaint4 = textPaint4;
            f3 = f3;
            f7 = f34;
            textPaint = textPaint;
        }
        TextPaint textPaint6 = textPaint;
        float f35 = f3;
        TextPaint textPaint7 = textPaint4;
        float f36 = f7;
        float f37 = f31;
        float f38 = f4;
        int i12 = L3;
        float f39 = f8;
        if (this.x.k != null) {
            float f40 = f38 / f35;
            float max2 = Math.max(hm.L(40.0f), f5 - f36);
            if (f38 > max2) {
                f21 = max2 / f40;
                f20 = max2;
            } else {
                f20 = f38;
                f21 = f35;
            }
            a(this.x.k, f36, ((Math.max(f37, f39) - f21) / 2.0f) + f36, f20, f21);
            f9 = f36;
            f10 = Math.max(f37, f21);
            f11 = f20 + hm.L(8.0f) + f9;
        } else {
            f9 = f36;
            f10 = f37;
            f11 = f9;
        }
        if (this.x.e != null) {
            Paint.FontMetrics fontMetrics3 = textPaint7.getFontMetrics();
            float f41 = fontMetrics3.descent - fontMetrics3.ascent;
            float max3 = Math.max(f10, f41);
            b(f11, bq1.z(max3, f41, 2.0f, f9), (int) (f5 - f11), Layout.Alignment.ALIGN_NORMAL, textPaint7, this.x.e, true);
            f10 = max3;
        }
        float L5 = f10 + hm.L(f) + f9;
        bh8 bh8Var2 = this.x;
        ah8[] ah8VarArr3 = bh8Var2.g;
        if (bh8Var2.l != null && ((i5 = bh8Var2.a) == 2 || i5 == 3 || i5 == 4)) {
            z = true;
        } else {
            z = false;
        }
        if (!z && bh8Var2.a == 1 && ah8VarArr3.length >= 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            f12 = (i8 - hm.L(48.0f)) / 2.0f;
        } else {
            f12 = i8;
        }
        if (!z && !z2 && this.x.m != null) {
            f12 -= hm.L(74.0f);
        }
        if (z2) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        float L6 = hm.L(22.0f);
        float L7 = hm.L(15.0f);
        float f42 = f12;
        TextPaint textPaint8 = this.c;
        textPaint8.setTextSize(L6);
        int i13 = 0;
        boolean z4 = z2;
        while (i13 < Math.min(i2, ah8VarArr3.length)) {
            String str5 = (String) ah8VarArr3[i13].c;
            if (str5 != null) {
                if (textPaint8.measureText(str5) > f42) {
                    z3 = z;
                    L6 = Math.min(L6, Math.max(L7, (float) Math.floor((L6 * f42) / measureText)));
                    i13++;
                    z = z3;
                }
            }
            z3 = z;
            i13++;
            z = z3;
        }
        boolean z5 = z;
        textPaint8.setTextSize(L6);
        Paint.FontMetrics fontMetrics4 = textPaint6.getFontMetrics();
        float f43 = fontMetrics4.descent - fontMetrics4.ascent;
        Paint.FontMetrics fontMetrics5 = textPaint8.getFontMetrics();
        float f44 = fontMetrics5.descent - fontMetrics5.ascent;
        if (z5) {
            float min4 = Math.min(this.z * (this.x.l.getHeight() / this.x.l.getWidth()), hm.L(150.0f));
            rectF.set(f2, L5, this.z, L5 + min4);
            float max4 = Math.max(hm.L(8.0f), ((min4 - f43) - f44) - hm.L(10.0f)) + L5;
            if (ah8VarArr3.length > 0) {
                ah8 ah8Var2 = ah8VarArr3[0];
                String str6 = (String) ah8Var2.b;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                f19 = f9;
                i4 = 3;
                b(f19, max4, i8, alignment2, textPaint6, str6, false);
                b(f19, max4 + f43, i8, alignment2, textPaint8, (String) ah8Var2.c, false);
                i3 = i8;
            } else {
                f19 = f9;
                i3 = i8;
                i4 = 3;
            }
            eh8Var = this;
            f14 = min4 + hm.L(10.0f) + L5;
            f13 = f19;
        } else {
            float f45 = f9;
            i3 = i8;
            i4 = 3;
            if (z4) {
                int D = um8.D(48.0f, i3, 2);
                ah8 ah8Var3 = ah8VarArr3[0];
                ah8 ah8Var4 = ah8VarArr3[1];
                String str7 = (String) ah8Var3.b;
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                b(f45, L5, D, alignment3, textPaint6, str7, false);
                String str8 = (String) ah8Var3.c;
                float f46 = L5 + f43;
                eh8Var = this;
                eh8Var.b(f45, f46, D, alignment3, textPaint8, str8, false);
                f13 = f45;
                String str9 = (String) ah8Var4.b;
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_OPPOSITE;
                eh8Var.b((eh8Var.z - i12) - D, L5, D, alignment4, textPaint6, str9, false);
                eh8Var.b((eh8Var.z - i12) - D, f46, D, alignment4, textPaint8, (String) ah8Var4.c, false);
                eh8Var.u = true;
                eh8Var.v = eh8Var.z / 2.0f;
                eh8Var.w = (f44 / 2.0f) + f46;
                L = f43 + f44 + hm.L(f) + L5;
            } else {
                eh8Var = this;
                f13 = f45;
                if (ah8VarArr3.length > 0) {
                    float f47 = i3;
                    float f48 = f43 + f44;
                    if (eh8Var.x.m != null) {
                        float width2 = bitmap2.getWidth() / eh8Var.x.m.getHeight();
                        float min5 = Math.min(hm.L(64.0f), hm.L(64.0f) * width2);
                        float f49 = min5 / width2;
                        eh8Var.a(eh8Var.x.m, (eh8Var.z - i12) - min5, L5, min5, f49);
                        f15 = L5;
                        f47 -= min5 + hm.L(10.0f);
                        f48 = Math.max(f48, f49);
                    } else {
                        f15 = L5;
                    }
                    ah8 ah8Var5 = ah8VarArr3[0];
                    int i14 = (int) f47;
                    Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                    b(f13, f15, i14, alignment5, textPaint6, (String) ah8Var5.b, false);
                    float f50 = f15;
                    String str10 = (String) ah8Var5.c;
                    eh8Var = this;
                    eh8Var.b(f13, f50 + f43, i14, alignment5, textPaint8, str10, false);
                    f13 = f13;
                    L = f48 + hm.L(f) + f50;
                } else {
                    f14 = L5;
                }
            }
            f14 = L;
        }
        int i15 = i3;
        float e = eh8Var.e(eh8Var.x.i, eh8Var.e(eh8Var.x.h, f14, i12, i15, f26, f27), i12, i15, f26, f27);
        if (eh8Var.x.o != null) {
            float height = bitmap3.getHeight() / eh8Var.x.o.getWidth();
            float min6 = Math.min(Math.min(i3, hm.L(286.0f)) * height, hm.L(24.0f));
            float f51 = min6 / height;
            eh8Var.a(eh8Var.x.o, (eh8Var.z - f51) / 2.0f, e, f51, min6);
            f16 = min6 + hm.L(10.0f) + e;
        } else {
            f16 = e;
        }
        if (eh8Var.x.q != null) {
            int L8 = hm.L(8.0f);
            int width3 = eh8Var.x.q.getWidth();
            int height2 = eh8Var.x.q.getHeight();
            int i16 = eh8Var.x.p;
            if (i16 != 1 && i16 != i4) {
                if (i16 == 2) {
                    min = Math.min(i3 - (L8 << 1), hm.L(260.0f));
                    f17 = Math.min(hm.L(90.0f), (height2 * min) / width3);
                } else {
                    min = Math.min(i3 - (L8 << 1), hm.L(260.0f));
                    f17 = hm.L(56.0f);
                }
            } else {
                min = Math.min(hm.L(150.0f), i3 * 0.6f);
                f17 = min;
            }
            float f52 = width3;
            float max5 = Math.max(1.0f, (float) Math.floor(min / f52));
            bh8 bh8Var3 = eh8Var.x;
            int i17 = bh8Var3.p;
            if (i17 != 4 && i17 != 2) {
                f17 = f52 * max5;
                min = f17;
            } else {
                float f53 = f52 * max5;
                if (f53 <= i3 - (L8 << 1)) {
                    min = f53;
                }
            }
            float f54 = L8 << 1;
            float f55 = min + f54;
            float f56 = f17 + f54;
            boolean isEmpty = TextUtils.isEmpty(bh8Var3.r);
            TextPaint textPaint9 = eh8Var.e;
            if (!isEmpty) {
                Paint.FontMetrics fontMetrics6 = textPaint9.getFontMetrics();
                f18 = hm.L(2.0f) + (fontMetrics6.descent - fontMetrics6.ascent);
                f55 = Math.max(f55, Math.min(i3, textPaint9.measureText(eh8Var.x.r) + f54));
            } else {
                f18 = 0.0f;
            }
            float f57 = f56 + f18;
            float f58 = (eh8Var.z - f55) / 2.0f;
            rectF2.set(f58, f16, f58 + f55, f16 + f57);
            float f59 = eh8Var.z;
            float f60 = L8;
            float f61 = f16 + f60;
            RectF rectF3 = eh8Var.r;
            rectF3.set((f59 - min) / 2.0f, f61, (f59 + min) / 2.0f, f17 + f61);
            if (f18 > 0.0f) {
                dh8 b = eh8Var.b(f60 + f58, rectF3.bottom + hm.L(2.0f), (int) (f55 - f54), Layout.Alignment.ALIGN_CENTER, textPaint9, eh8Var.x.r, false);
                eh8Var.t = b;
                arrayList.remove(b);
            }
            L2 = f57 + f13 + f16;
        } else {
            L2 = f16 + (i12 - hm.L(f));
        }
        int ceil = (int) Math.ceil(L2);
        eh8Var.A = ceil;
        return ceil;
    }
}
