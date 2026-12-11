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
public final class izb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final jzb f;

    public izb(jzb jzbVar) {
        this.f = jzbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.M(2.0f));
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
        jzb jzbVar = this.f;
        ImageReceiver imageReceiver = jzbVar.Q;
        float f11 = jzbVar.e;
        b97 b97Var = jzbVar.T;
        b97 b97Var2 = jzbVar.S;
        float f12 = jzbVar.d;
        float f13 = jzbVar.c;
        byte b2 = jzbVar.L;
        RectF rectF = jzbVar.w;
        if (!jzbVar.a0 && jzbVar.E == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            lg2 lg2Var = jzbVar.H;
            f2 = 255.0f;
            o14 o14Var = (o14) lg2Var.a.f.get(lg2Var.c);
            if (jzbVar.H.a.l()) {
                i = jwb.w0(jwb.Di, jzbVar.y);
            } else {
                i = o14Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (jzbVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = ah4.A(1.0f, jzbVar.N, am.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, jzbVar.getWidth() - A, jzbVar.getHeight() - A);
            float f14 = jzbVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, jzbVar.getWidth() - f13, jzbVar.getHeight() - f13);
        p14 p14Var = jzbVar.H.a;
        if (p14Var != null) {
            if (p14Var.l()) {
                jzbVar.H.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    jzbVar.H.getClass();
                    return;
                }
                float M = am.M(8.0f) + f13;
                if (b2 == 3) {
                    f5 = 5.0f;
                } else {
                    f5 = 22.0f;
                }
                float M2 = am.M(f5) + f13;
                if (b2 != 0 && b2 != 3) {
                    M = 0.12f * jzbVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(jzbVar.getMeasuredWidth() - (jzbVar.getMeasuredWidth() * 0.65f), M, jzbVar.getMeasuredWidth() - (jzbVar.getMeasuredWidth() * 0.1f), jzbVar.getMeasuredHeight() * 0.32f);
                } else {
                    f6 = f11;
                    if (b2 == 3) {
                        f7 = 1.2f;
                    } else {
                        f7 = 1.0f;
                    }
                    rectF.set(M2, M, (f7 * f6) + M2, M + f12);
                }
                if (b2 == 3) {
                    paint2 = paint3;
                }
                if (b2 != 0 && b2 != 3) {
                    f9 = 2.0f;
                    f8 = f12;
                    b97Var2.setBounds((int) rectF.left, ((int) rectF.top) - am.M(2.0f), am.M(f3) + ((int) rectF.right), am.M(2.0f) + ((int) rectF.bottom));
                    b97Var2.Q = (int) (rectF.height() * f4);
                    b97Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(jzbVar.getMeasuredWidth() * 0.1f, jzbVar.getMeasuredHeight() * 0.35f, jzbVar.getMeasuredWidth() * 0.65f, jzbVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float M3 = f13 + am.M(5.0f);
                    float M4 = f8 + am.M(f3) + M;
                    b = 3;
                    if (b2 == 3) {
                        f10 = 0.8f;
                    } else {
                        f10 = 1.0f;
                    }
                    rectF.set(M3, M4, (f6 * f10) + M3, M4 + f8);
                }
                if (b2 != 0 && b2 != b) {
                    b97Var.setBounds(((int) rectF.left) - am.M(f3), ((int) rectF.top) - am.M(f9), (int) rectF.right, am.M(f9) + ((int) rectF.bottom));
                    b97Var.Q = (int) (rectF.height() * f4);
                    b97Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (jzbVar.V != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - am.M(8.0f), centerY - am.M(8.0f), height + am.M(8.0f), am.M(8.0f) + centerY);
                    imageReceiver.k0(rectF);
                    imageReceiver.h(canvas, null);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = jzbVar.getContext().getDrawable(2131231977).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - am.M(8.0f), i4 - am.M(8.0f), am.M(8.0f) + i3, am.M(8.0f) + i4);
                    this.e.draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (jzbVar.U == null) {
            float f15 = jzbVar.b;
            canvas.drawRoundRect(rectF, f15, f15, jzbVar.s);
            canvas.save();
            noThemeStaticLayout = jzbVar.getNoThemeStaticLayout();
            canvas.translate((jzbVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, am.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        p14 p14Var;
        Path path;
        int[] iArr;
        int i;
        jzb jzbVar = this.f;
        float f2 = jzbVar.b;
        Paint paint = jzbVar.r;
        if (this.d != null) {
            canvas.save();
            path = jzbVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > jzbVar.getWidth() / jzbVar.getHeight()) {
                    int width = (int) ((jzbVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - jzbVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, jzbVar.getHeight());
                } else {
                    int height = (int) ((jzbVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (jzbVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, jzbVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, jzbVar.getWidth(), jzbVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof xm7) && (i = (iArr = ((xm7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = jzbVar.c;
                RectF rectF = am.P;
                rectF.set(f3, f3, jzbVar.getWidth() - f3, jzbVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        lg2 lg2Var = jzbVar.H;
        if (lg2Var != null && (p14Var = lg2Var.a) != null && p14Var.l() && jzbVar.O != null) {
            return;
        }
        canvas.drawRoundRect(jzbVar.w, f2, f2, jzbVar.s);
    }
}
