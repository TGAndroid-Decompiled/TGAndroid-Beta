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
public final class bwb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final cwb f;

    public bwb(cwb cwbVar) {
        this.f = cwbVar;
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
        cwb cwbVar = this.f;
        ImageReceiver imageReceiver = cwbVar.Q;
        float f11 = cwbVar.e;
        z67 z67Var = cwbVar.T;
        z67 z67Var2 = cwbVar.S;
        float f12 = cwbVar.d;
        float f13 = cwbVar.c;
        byte b2 = cwbVar.L;
        RectF rectF = cwbVar.w;
        if (!cwbVar.a0 && cwbVar.E == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            qf2 qf2Var = cwbVar.H;
            f2 = 255.0f;
            m04 m04Var = (m04) qf2Var.a.f.get(qf2Var.c);
            if (cwbVar.H.a.l()) {
                i = ctb.v0(ctb.Fi, cwbVar.y);
            } else {
                i = m04Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (cwbVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = of4.A(1.0f, cwbVar.N, gl.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, cwbVar.getWidth() - A, cwbVar.getHeight() - A);
            float f14 = cwbVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, cwbVar.getWidth() - f13, cwbVar.getHeight() - f13);
        n04 n04Var = cwbVar.H.a;
        if (n04Var != null) {
            if (n04Var.l()) {
                cwbVar.H.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    cwbVar.H.getClass();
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
                    M = 0.12f * cwbVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(cwbVar.getMeasuredWidth() - (cwbVar.getMeasuredWidth() * 0.65f), M, cwbVar.getMeasuredWidth() - (cwbVar.getMeasuredWidth() * 0.1f), cwbVar.getMeasuredHeight() * 0.32f);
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
                    z67Var2.setBounds((int) rectF.left, ((int) rectF.top) - gl.M(2.0f), gl.M(f3) + ((int) rectF.right), gl.M(2.0f) + ((int) rectF.bottom));
                    z67Var2.Q = (int) (rectF.height() * f4);
                    z67Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(cwbVar.getMeasuredWidth() * 0.1f, cwbVar.getMeasuredHeight() * 0.35f, cwbVar.getMeasuredWidth() * 0.65f, cwbVar.getMeasuredHeight() * 0.55f);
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
                    z67Var.setBounds(((int) rectF.left) - gl.M(f3), ((int) rectF.top) - gl.M(f9), (int) rectF.right, gl.M(f9) + ((int) rectF.bottom));
                    z67Var.Q = (int) (rectF.height() * f4);
                    z67Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (cwbVar.V != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - gl.M(8.0f), centerY - gl.M(8.0f), height + gl.M(8.0f), gl.M(8.0f) + centerY);
                    imageReceiver.k0(rectF);
                    imageReceiver.h(canvas, null);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = cwbVar.getContext().getDrawable(2131231975).mutate();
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
        if (cwbVar.U == null) {
            float f15 = cwbVar.b;
            canvas.drawRoundRect(rectF, f15, f15, cwbVar.s);
            canvas.save();
            noThemeStaticLayout = cwbVar.getNoThemeStaticLayout();
            canvas.translate((cwbVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, gl.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        n04 n04Var;
        Path path;
        int[] iArr;
        int i;
        cwb cwbVar = this.f;
        float f2 = cwbVar.b;
        Paint paint = cwbVar.r;
        if (this.d != null) {
            canvas.save();
            path = cwbVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > cwbVar.getWidth() / cwbVar.getHeight()) {
                    int width = (int) ((cwbVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - cwbVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, cwbVar.getHeight());
                } else {
                    int height = (int) ((cwbVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (cwbVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, cwbVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, cwbVar.getWidth(), cwbVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof tk7) && (i = (iArr = ((tk7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = cwbVar.c;
                RectF rectF = gl.P;
                rectF.set(f3, f3, cwbVar.getWidth() - f3, cwbVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        qf2 qf2Var = cwbVar.H;
        if (qf2Var != null && (n04Var = qf2Var.a) != null && n04Var.l() && cwbVar.O != null) {
            return;
        }
        canvas.drawRoundRect(cwbVar.w, f2, f2, cwbVar.s);
    }
}
