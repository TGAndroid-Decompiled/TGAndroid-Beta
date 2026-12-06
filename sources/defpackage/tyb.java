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
public final class tyb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final uyb f;

    public tyb(uyb uybVar) {
        this.f = uybVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.M(2.0f));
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
        uyb uybVar = this.f;
        ImageReceiver imageReceiver = uybVar.Q;
        float f11 = uybVar.e;
        j87 j87Var = uybVar.T;
        j87 j87Var2 = uybVar.S;
        float f12 = uybVar.d;
        float f13 = uybVar.c;
        byte b2 = uybVar.L;
        RectF rectF = uybVar.w;
        if (!uybVar.a0 && uybVar.E == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            ig2 ig2Var = uybVar.H;
            f2 = 255.0f;
            l14 l14Var = (l14) ig2Var.a.f.get(ig2Var.c);
            if (uybVar.H.a.l()) {
                i = svb.w0(svb.Di, uybVar.y);
            } else {
                i = l14Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (uybVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = xg4.A(1.0f, uybVar.N, ul.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, uybVar.getWidth() - A, uybVar.getHeight() - A);
            float f14 = uybVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, uybVar.getWidth() - f13, uybVar.getHeight() - f13);
        m14 m14Var = uybVar.H.a;
        if (m14Var != null) {
            if (m14Var.l()) {
                uybVar.H.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    uybVar.H.getClass();
                    return;
                }
                float M = ul.M(8.0f) + f13;
                if (b2 == 3) {
                    f5 = 5.0f;
                } else {
                    f5 = 22.0f;
                }
                float M2 = ul.M(f5) + f13;
                if (b2 != 0 && b2 != 3) {
                    M = 0.12f * uybVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(uybVar.getMeasuredWidth() - (uybVar.getMeasuredWidth() * 0.65f), M, uybVar.getMeasuredWidth() - (uybVar.getMeasuredWidth() * 0.1f), uybVar.getMeasuredHeight() * 0.32f);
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
                    j87Var2.setBounds((int) rectF.left, ((int) rectF.top) - ul.M(2.0f), ul.M(f3) + ((int) rectF.right), ul.M(2.0f) + ((int) rectF.bottom));
                    j87Var2.Q = (int) (rectF.height() * f4);
                    j87Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(uybVar.getMeasuredWidth() * 0.1f, uybVar.getMeasuredHeight() * 0.35f, uybVar.getMeasuredWidth() * 0.65f, uybVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float M3 = f13 + ul.M(5.0f);
                    float M4 = f8 + ul.M(f3) + M;
                    b = 3;
                    if (b2 == 3) {
                        f10 = 0.8f;
                    } else {
                        f10 = 1.0f;
                    }
                    rectF.set(M3, M4, (f6 * f10) + M3, M4 + f8);
                }
                if (b2 != 0 && b2 != b) {
                    j87Var.setBounds(((int) rectF.left) - ul.M(f3), ((int) rectF.top) - ul.M(f9), (int) rectF.right, ul.M(f9) + ((int) rectF.bottom));
                    j87Var.Q = (int) (rectF.height() * f4);
                    j87Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (uybVar.V != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - ul.M(8.0f), centerY - ul.M(8.0f), height + ul.M(8.0f), ul.M(8.0f) + centerY);
                    imageReceiver.k0(rectF);
                    imageReceiver.h(canvas, null);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = uybVar.getContext().getDrawable(2131231975).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - ul.M(8.0f), i4 - ul.M(8.0f), ul.M(8.0f) + i3, ul.M(8.0f) + i4);
                    this.e.draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (uybVar.U == null) {
            float f15 = uybVar.b;
            canvas.drawRoundRect(rectF, f15, f15, uybVar.s);
            canvas.save();
            noThemeStaticLayout = uybVar.getNoThemeStaticLayout();
            canvas.translate((uybVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, ul.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        m14 m14Var;
        Path path;
        int[] iArr;
        int i;
        uyb uybVar = this.f;
        float f2 = uybVar.b;
        Paint paint = uybVar.r;
        if (this.d != null) {
            canvas.save();
            path = uybVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > uybVar.getWidth() / uybVar.getHeight()) {
                    int width = (int) ((uybVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - uybVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, uybVar.getHeight());
                } else {
                    int height = (int) ((uybVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (uybVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, uybVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, uybVar.getWidth(), uybVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof em7) && (i = (iArr = ((em7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = uybVar.c;
                RectF rectF = ul.P;
                rectF.set(f3, f3, uybVar.getWidth() - f3, uybVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        ig2 ig2Var = uybVar.H;
        if (ig2Var != null && (m14Var = ig2Var.a) != null && m14Var.l() && uybVar.O != null) {
            return;
        }
        canvas.drawRoundRect(uybVar.w, f2, f2, uybVar.s);
    }
}
