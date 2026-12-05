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
public final class myb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final nyb f;

    public myb(nyb nybVar) {
        this.f = nybVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(2.0f));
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
        nyb nybVar = this.f;
        ImageReceiver imageReceiver = nybVar.Q;
        float f11 = nybVar.e;
        d87 d87Var = nybVar.T;
        d87 d87Var2 = nybVar.S;
        float f12 = nybVar.d;
        float f13 = nybVar.c;
        byte b2 = nybVar.L;
        RectF rectF = nybVar.w;
        if (!nybVar.a0 && nybVar.E == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            dg2 dg2Var = nybVar.H;
            f2 = 255.0f;
            h14 h14Var = (h14) dg2Var.a.f.get(dg2Var.c);
            if (nybVar.H.a.l()) {
                i = lvb.v0(lvb.Fi, nybVar.y);
            } else {
                i = h14Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (nybVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = tg4.A(1.0f, nybVar.N, pl.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, nybVar.getWidth() - A, nybVar.getHeight() - A);
            float f14 = nybVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, nybVar.getWidth() - f13, nybVar.getHeight() - f13);
        i14 i14Var = nybVar.H.a;
        if (i14Var != null) {
            if (i14Var.l()) {
                nybVar.H.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    nybVar.H.getClass();
                    return;
                }
                float M = pl.M(8.0f) + f13;
                if (b2 == 3) {
                    f5 = 5.0f;
                } else {
                    f5 = 22.0f;
                }
                float M2 = pl.M(f5) + f13;
                if (b2 != 0 && b2 != 3) {
                    M = 0.12f * nybVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(nybVar.getMeasuredWidth() - (nybVar.getMeasuredWidth() * 0.65f), M, nybVar.getMeasuredWidth() - (nybVar.getMeasuredWidth() * 0.1f), nybVar.getMeasuredHeight() * 0.32f);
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
                    d87Var2.setBounds((int) rectF.left, ((int) rectF.top) - pl.M(2.0f), pl.M(f3) + ((int) rectF.right), pl.M(2.0f) + ((int) rectF.bottom));
                    d87Var2.Q = (int) (rectF.height() * f4);
                    d87Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(nybVar.getMeasuredWidth() * 0.1f, nybVar.getMeasuredHeight() * 0.35f, nybVar.getMeasuredWidth() * 0.65f, nybVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float M3 = f13 + pl.M(5.0f);
                    float M4 = f8 + pl.M(f3) + M;
                    b = 3;
                    if (b2 == 3) {
                        f10 = 0.8f;
                    } else {
                        f10 = 1.0f;
                    }
                    rectF.set(M3, M4, (f6 * f10) + M3, M4 + f8);
                }
                if (b2 != 0 && b2 != b) {
                    d87Var.setBounds(((int) rectF.left) - pl.M(f3), ((int) rectF.top) - pl.M(f9), (int) rectF.right, pl.M(f9) + ((int) rectF.bottom));
                    d87Var.Q = (int) (rectF.height() * f4);
                    d87Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (nybVar.V != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - pl.M(8.0f), centerY - pl.M(8.0f), height + pl.M(8.0f), pl.M(8.0f) + centerY);
                    imageReceiver.k0(rectF);
                    imageReceiver.h(canvas, null);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = nybVar.getContext().getDrawable(2131231975).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - pl.M(8.0f), i4 - pl.M(8.0f), pl.M(8.0f) + i3, pl.M(8.0f) + i4);
                    this.e.draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (nybVar.U == null) {
            float f15 = nybVar.b;
            canvas.drawRoundRect(rectF, f15, f15, nybVar.s);
            canvas.save();
            noThemeStaticLayout = nybVar.getNoThemeStaticLayout();
            canvas.translate((nybVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, pl.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        i14 i14Var;
        Path path;
        int[] iArr;
        int i;
        nyb nybVar = this.f;
        float f2 = nybVar.b;
        Paint paint = nybVar.r;
        if (this.d != null) {
            canvas.save();
            path = nybVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > nybVar.getWidth() / nybVar.getHeight()) {
                    int width = (int) ((nybVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - nybVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, nybVar.getHeight());
                } else {
                    int height = (int) ((nybVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (nybVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, nybVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, nybVar.getWidth(), nybVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof yl7) && (i = (iArr = ((yl7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = nybVar.c;
                RectF rectF = pl.P;
                rectF.set(f3, f3, nybVar.getWidth() - f3, nybVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        dg2 dg2Var = nybVar.H;
        if (dg2Var != null && (i14Var = dg2Var.a) != null && i14Var.l() && nybVar.O != null) {
            return;
        }
        canvas.drawRoundRect(nybVar.w, f2, f2, nybVar.s);
    }
}
