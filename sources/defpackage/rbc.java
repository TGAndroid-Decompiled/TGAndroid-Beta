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
public final class rbc {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final sbc f;

    public rbc(sbc sbcVar) {
        this.f = sbcVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(2.0f));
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
        sbc sbcVar = this.f;
        ImageReceiver imageReceiver = sbcVar.T;
        float f11 = sbcVar.e;
        fh7 fh7Var = sbcVar.W;
        fh7 fh7Var2 = sbcVar.V;
        float f12 = sbcVar.d;
        float f13 = sbcVar.c;
        byte b2 = sbcVar.O;
        RectF rectF = sbcVar.w;
        if (!sbcVar.d0 && sbcVar.H == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            bj2 bj2Var = sbcVar.K;
            f2 = 255.0f;
            g64 g64Var = (g64) bj2Var.a.f.get(bj2Var.c);
            if (sbcVar.K.a.m()) {
                i = l8c.u0(l8c.xi, sbcVar.y);
            } else {
                i = g64Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (sbcVar.Q * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float z = rl4.z(1.0f, sbcVar.Q, cn.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(z, z, sbcVar.getWidth() - z, sbcVar.getHeight() - z);
            float f14 = sbcVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, sbcVar.getWidth() - f13, sbcVar.getHeight() - f13);
        h64 h64Var = sbcVar.K.a;
        if (h64Var != null) {
            if (h64Var.m()) {
                sbcVar.K.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    sbcVar.K.getClass();
                    return;
                }
                float M = cn.M(8.0f) + f13;
                if (b2 == 3) {
                    f5 = 5.0f;
                } else {
                    f5 = 22.0f;
                }
                float M2 = cn.M(f5) + f13;
                if (b2 != 0 && b2 != 3) {
                    M = 0.12f * sbcVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(sbcVar.getMeasuredWidth() - (sbcVar.getMeasuredWidth() * 0.65f), M, sbcVar.getMeasuredWidth() - (sbcVar.getMeasuredWidth() * 0.1f), sbcVar.getMeasuredHeight() * 0.32f);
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
                    fh7Var2.setBounds((int) rectF.left, ((int) rectF.top) - cn.M(2.0f), cn.M(f3) + ((int) rectF.right), cn.M(2.0f) + ((int) rectF.bottom));
                    fh7Var2.Q = (int) (rectF.height() * f4);
                    fh7Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(sbcVar.getMeasuredWidth() * 0.1f, sbcVar.getMeasuredHeight() * 0.35f, sbcVar.getMeasuredWidth() * 0.65f, sbcVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float M3 = f13 + cn.M(5.0f);
                    float M4 = f8 + cn.M(f3) + M;
                    b = 3;
                    if (b2 == 3) {
                        f10 = 0.8f;
                    } else {
                        f10 = 1.0f;
                    }
                    rectF.set(M3, M4, (f6 * f10) + M3, M4 + f8);
                }
                if (b2 != 0 && b2 != b) {
                    fh7Var.setBounds(((int) rectF.left) - cn.M(f3), ((int) rectF.top) - cn.M(f9), (int) rectF.right, cn.M(f9) + ((int) rectF.bottom));
                    fh7Var.Q = (int) (rectF.height() * f4);
                    fh7Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (sbcVar.b0 != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - cn.M(8.0f), centerY - cn.M(8.0f), height + cn.M(8.0f), cn.M(8.0f) + centerY);
                    imageReceiver.j0(rectF);
                    imageReceiver.g(canvas);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = sbcVar.getContext().getDrawable(2131231982).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - cn.M(8.0f), i4 - cn.M(8.0f), cn.M(8.0f) + i3, cn.M(8.0f) + i4);
                    this.e.draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (sbcVar.a0 == null) {
            float f15 = sbcVar.b;
            canvas.drawRoundRect(rectF, f15, f15, sbcVar.s);
            canvas.save();
            noThemeStaticLayout = sbcVar.getNoThemeStaticLayout();
            canvas.translate((sbcVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, cn.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        h64 h64Var;
        Path path;
        int[] iArr;
        int i;
        sbc sbcVar = this.f;
        float f2 = sbcVar.b;
        Paint paint = sbcVar.r;
        if (this.d != null) {
            canvas.save();
            path = sbcVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > sbcVar.getWidth() / sbcVar.getHeight()) {
                    int width = (int) ((sbcVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - sbcVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, sbcVar.getHeight());
                } else {
                    int height = (int) ((sbcVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (sbcVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, sbcVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, sbcVar.getWidth(), sbcVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof dv7) && (i = (iArr = ((dv7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = sbcVar.c;
                RectF rectF = cn.P;
                rectF.set(f3, f3, sbcVar.getWidth() - f3, sbcVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        bj2 bj2Var = sbcVar.K;
        if (bj2Var != null && (h64Var = bj2Var.a) != null && h64Var.m() && sbcVar.R != null) {
            return;
        }
        canvas.drawRoundRect(sbcVar.w, f2, f2, sbcVar.s);
    }
}
