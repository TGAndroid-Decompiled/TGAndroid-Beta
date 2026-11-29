package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
public final class bub {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final cub f;

    public bub(cub cubVar) {
        this.f = cubVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(2.0f));
    }

    public final void a(Canvas canvas, float f) {
        float f2;
        int i;
        float f3;
        float f4;
        StaticLayout noThemeStaticLayout;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        byte b;
        float f10;
        cub cubVar = this.f;
        ImageReceiver imageReceiver = cubVar.Q;
        float f11 = cubVar.e;
        s57 s57Var = cubVar.T;
        s57 s57Var2 = cubVar.S;
        float f12 = cubVar.d;
        float f13 = cubVar.c;
        byte b2 = cubVar.L;
        RectF rectF = cubVar.w;
        if (!cubVar.a0 && cubVar.E == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            tf2 tf2Var = cubVar.H;
            f2 = 255.0f;
            i04 i04Var = (i04) tf2Var.a.f.get(tf2Var.c);
            if (cubVar.H.a.l()) {
                i = brb.v0(brb.Fi, cubVar.y);
            } else {
                i = i04Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (cubVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = te4.A(1.0f, cubVar.N, hm.L(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, cubVar.getWidth() - A, cubVar.getHeight() - A);
            float f14 = cubVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, cubVar.getWidth() - f13, cubVar.getHeight() - f13);
        j04 j04Var = cubVar.H.a;
        if (j04Var != null) {
            if (j04Var.l()) {
                cubVar.H.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    cubVar.H.getClass();
                    return;
                }
                float L = hm.L(8.0f) + f13;
                if (b2 == 3) {
                    f5 = 5.0f;
                } else {
                    f5 = 22.0f;
                }
                float L2 = hm.L(f5) + f13;
                if (b2 != 0 && b2 != 3) {
                    L = 0.12f * cubVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(cubVar.getMeasuredWidth() - (cubVar.getMeasuredWidth() * 0.65f), L, cubVar.getMeasuredWidth() - (cubVar.getMeasuredWidth() * 0.1f), cubVar.getMeasuredHeight() * 0.32f);
                } else {
                    f6 = f11;
                    if (b2 == 3) {
                        f7 = 1.2f;
                    } else {
                        f7 = 1.0f;
                    }
                    rectF.set(L2, L, (f7 * f6) + L2, L + f12);
                }
                if (b2 == 3) {
                    paint2 = paint3;
                }
                if (b2 != 0 && b2 != 3) {
                    f9 = 2.0f;
                    f8 = f12;
                    s57Var2.setBounds((int) rectF.left, ((int) rectF.top) - hm.L(2.0f), hm.L(f3) + ((int) rectF.right), hm.L(2.0f) + ((int) rectF.bottom));
                    s57Var2.Q = (int) (rectF.height() * f4);
                    s57Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(cubVar.getMeasuredWidth() * 0.1f, cubVar.getMeasuredHeight() * 0.35f, cubVar.getMeasuredWidth() * 0.65f, cubVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float L3 = f13 + hm.L(5.0f);
                    float L4 = f8 + hm.L(f3) + L;
                    b = 3;
                    if (b2 == 3) {
                        f10 = 0.8f;
                    } else {
                        f10 = 1.0f;
                    }
                    rectF.set(L3, L4, (f6 * f10) + L3, L4 + f8);
                }
                if (b2 != 0 && b2 != b) {
                    s57Var.setBounds(((int) rectF.left) - hm.L(f3), ((int) rectF.top) - hm.L(f9), (int) rectF.right, hm.L(f9) + ((int) rectF.bottom));
                    s57Var.Q = (int) (rectF.height() * f4);
                    s57Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (cubVar.V != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - hm.L(8.0f), centerY - hm.L(8.0f), height + hm.L(8.0f), hm.L(8.0f) + centerY);
                    imageReceiver.k0(rectF);
                    imageReceiver.h(canvas, null);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = cubVar.getContext().getDrawable(2131231973).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - hm.L(8.0f), i4 - hm.L(8.0f), hm.L(8.0f) + i3, hm.L(8.0f) + i4);
                    this.e.draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (cubVar.U == null) {
            float f15 = cubVar.b;
            canvas.drawRoundRect(rectF, f15, f15, cubVar.s);
            canvas.save();
            noThemeStaticLayout = cubVar.getNoThemeStaticLayout();
            canvas.translate((cubVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, hm.L(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        j04 j04Var;
        Path path;
        int[] iArr;
        int i;
        cub cubVar = this.f;
        float f2 = cubVar.b;
        Paint paint = cubVar.r;
        if (this.d != null) {
            canvas.save();
            path = cubVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > cubVar.getWidth() / cubVar.getHeight()) {
                    int width = (int) ((cubVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - cubVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, cubVar.getHeight());
                } else {
                    int height = (int) ((cubVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (cubVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, cubVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, cubVar.getWidth(), cubVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof lj7) && (i = (iArr = ((lj7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = cubVar.c;
                RectF rectF = hm.P;
                rectF.set(f3, f3, cubVar.getWidth() - f3, cubVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        tf2 tf2Var = cubVar.H;
        if (tf2Var != null && (j04Var = tf2Var.a) != null && j04Var.l() && cubVar.O != null) {
            return;
        }
        canvas.drawRoundRect(cubVar.w, f2, f2, cubVar.s);
    }
}
