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
public final class otb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final ptb f;

    public otb(ptb ptbVar) {
        this.f = ptbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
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
        ptb ptbVar = this.f;
        ImageReceiver imageReceiver = ptbVar.Q;
        float f11 = ptbVar.e;
        y47 y47Var = ptbVar.T;
        y47 y47Var2 = ptbVar.S;
        float f12 = ptbVar.d;
        float f13 = ptbVar.c;
        byte b2 = ptbVar.L;
        RectF rectF = ptbVar.w;
        if (!ptbVar.a0 && ptbVar.E == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            we2 we2Var = ptbVar.H;
            f2 = 255.0f;
            mz3 mz3Var = (mz3) we2Var.a.f.get(we2Var.c);
            if (ptbVar.H.a.l()) {
                i = pqb.v0(pqb.Fi, ptbVar.y);
            } else {
                i = mz3Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (ptbVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = me4.A(1.0f, ptbVar.N, gl.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, ptbVar.getWidth() - A, ptbVar.getHeight() - A);
            float f14 = ptbVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, ptbVar.getWidth() - f13, ptbVar.getHeight() - f13);
        nz3 nz3Var = ptbVar.H.a;
        if (nz3Var != null) {
            if (nz3Var.l()) {
                ptbVar.H.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    ptbVar.H.getClass();
                    return;
                }
                float M = gl.M(8.0f) + f13;
                if (b2 == 3) {
                    f5 = 5.0f;
                } else {
                    f5 = 22.0f;
                }
                float M2 = gl.M(f5) + f13;
                if (b2 != 0 && b2 != 3) {
                    M = 0.12f * ptbVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(ptbVar.getMeasuredWidth() - (ptbVar.getMeasuredWidth() * 0.65f), M, ptbVar.getMeasuredWidth() - (ptbVar.getMeasuredWidth() * 0.1f), ptbVar.getMeasuredHeight() * 0.32f);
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
                    y47Var2.setBounds((int) rectF.left, ((int) rectF.top) - gl.M(2.0f), gl.M(f3) + ((int) rectF.right), gl.M(2.0f) + ((int) rectF.bottom));
                    y47Var2.Q = (int) (rectF.height() * f4);
                    y47Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(ptbVar.getMeasuredWidth() * 0.1f, ptbVar.getMeasuredHeight() * 0.35f, ptbVar.getMeasuredWidth() * 0.65f, ptbVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float M3 = f13 + gl.M(5.0f);
                    float M4 = f8 + gl.M(f3) + M;
                    b = 3;
                    if (b2 == 3) {
                        f10 = 0.8f;
                    } else {
                        f10 = 1.0f;
                    }
                    rectF.set(M3, M4, (f6 * f10) + M3, M4 + f8);
                }
                if (b2 != 0 && b2 != b) {
                    y47Var.setBounds(((int) rectF.left) - gl.M(f3), ((int) rectF.top) - gl.M(f9), (int) rectF.right, gl.M(f9) + ((int) rectF.bottom));
                    y47Var.Q = (int) (rectF.height() * f4);
                    y47Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (ptbVar.V != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - gl.M(8.0f), centerY - gl.M(8.0f), height + gl.M(8.0f), gl.M(8.0f) + centerY);
                    imageReceiver.k0(rectF);
                    imageReceiver.h(canvas, null);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = ptbVar.getContext().getDrawable(2131231975).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - gl.M(8.0f), i4 - gl.M(8.0f), gl.M(8.0f) + i3, gl.M(8.0f) + i4);
                    this.e.draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (ptbVar.U == null) {
            float f15 = ptbVar.b;
            canvas.drawRoundRect(rectF, f15, f15, ptbVar.s);
            canvas.save();
            noThemeStaticLayout = ptbVar.getNoThemeStaticLayout();
            canvas.translate((ptbVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, gl.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        nz3 nz3Var;
        Path path;
        int[] iArr;
        int i;
        ptb ptbVar = this.f;
        float f2 = ptbVar.b;
        Paint paint = ptbVar.r;
        if (this.d != null) {
            canvas.save();
            path = ptbVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > ptbVar.getWidth() / ptbVar.getHeight()) {
                    int width = (int) ((ptbVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - ptbVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, ptbVar.getHeight());
                } else {
                    int height = (int) ((ptbVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (ptbVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, ptbVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, ptbVar.getWidth(), ptbVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof pi7) && (i = (iArr = ((pi7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = ptbVar.c;
                RectF rectF = gl.P;
                rectF.set(f3, f3, ptbVar.getWidth() - f3, ptbVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        we2 we2Var = ptbVar.H;
        if (we2Var != null && (nz3Var = we2Var.a) != null && nz3Var.l() && ptbVar.O != null) {
            return;
        }
        canvas.drawRoundRect(ptbVar.w, f2, f2, ptbVar.s);
    }
}
