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
public final class dwb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final ewb f;

    public dwb(ewb ewbVar) {
        this.f = ewbVar;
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
        ewb ewbVar = this.f;
        ImageReceiver imageReceiver = ewbVar.Q;
        float f11 = ewbVar.e;
        y67 y67Var = ewbVar.T;
        y67 y67Var2 = ewbVar.S;
        float f12 = ewbVar.d;
        float f13 = ewbVar.c;
        byte b2 = ewbVar.L;
        RectF rectF = ewbVar.w;
        if (!ewbVar.a0 && ewbVar.E == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            qf2 qf2Var = ewbVar.H;
            f2 = 255.0f;
            l04 l04Var = (l04) qf2Var.a.f.get(qf2Var.c);
            if (ewbVar.H.a.l()) {
                i = etb.v0(etb.Fi, ewbVar.y);
            } else {
                i = l04Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (ewbVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = nf4.A(1.0f, ewbVar.N, gl.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, ewbVar.getWidth() - A, ewbVar.getHeight() - A);
            float f14 = ewbVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, ewbVar.getWidth() - f13, ewbVar.getHeight() - f13);
        m04 m04Var = ewbVar.H.a;
        if (m04Var != null) {
            if (m04Var.l()) {
                ewbVar.H.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    ewbVar.H.getClass();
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
                    M = 0.12f * ewbVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(ewbVar.getMeasuredWidth() - (ewbVar.getMeasuredWidth() * 0.65f), M, ewbVar.getMeasuredWidth() - (ewbVar.getMeasuredWidth() * 0.1f), ewbVar.getMeasuredHeight() * 0.32f);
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
                    y67Var2.setBounds((int) rectF.left, ((int) rectF.top) - gl.M(2.0f), gl.M(f3) + ((int) rectF.right), gl.M(2.0f) + ((int) rectF.bottom));
                    y67Var2.Q = (int) (rectF.height() * f4);
                    y67Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(ewbVar.getMeasuredWidth() * 0.1f, ewbVar.getMeasuredHeight() * 0.35f, ewbVar.getMeasuredWidth() * 0.65f, ewbVar.getMeasuredHeight() * 0.55f);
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
                    y67Var.setBounds(((int) rectF.left) - gl.M(f3), ((int) rectF.top) - gl.M(f9), (int) rectF.right, gl.M(f9) + ((int) rectF.bottom));
                    y67Var.Q = (int) (rectF.height() * f4);
                    y67Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (ewbVar.V != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - gl.M(8.0f), centerY - gl.M(8.0f), height + gl.M(8.0f), gl.M(8.0f) + centerY);
                    imageReceiver.k0(rectF);
                    imageReceiver.h(canvas, null);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = ewbVar.getContext().getDrawable(2131231975).mutate();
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
        if (ewbVar.U == null) {
            float f15 = ewbVar.b;
            canvas.drawRoundRect(rectF, f15, f15, ewbVar.s);
            canvas.save();
            noThemeStaticLayout = ewbVar.getNoThemeStaticLayout();
            canvas.translate((ewbVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, gl.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        m04 m04Var;
        Path path;
        int[] iArr;
        int i;
        ewb ewbVar = this.f;
        float f2 = ewbVar.b;
        Paint paint = ewbVar.r;
        if (this.d != null) {
            canvas.save();
            path = ewbVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > ewbVar.getWidth() / ewbVar.getHeight()) {
                    int width = (int) ((ewbVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - ewbVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, ewbVar.getHeight());
                } else {
                    int height = (int) ((ewbVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (ewbVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, ewbVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, ewbVar.getWidth(), ewbVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof tk7) && (i = (iArr = ((tk7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = ewbVar.c;
                RectF rectF = gl.P;
                rectF.set(f3, f3, ewbVar.getWidth() - f3, ewbVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        qf2 qf2Var = ewbVar.H;
        if (qf2Var != null && (m04Var = qf2Var.a) != null && m04Var.l() && ewbVar.O != null) {
            return;
        }
        canvas.drawRoundRect(ewbVar.w, f2, f2, ewbVar.s);
    }
}
