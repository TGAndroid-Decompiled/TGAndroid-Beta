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
public final class nzb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final ozb f;

    public nzb(ozb ozbVar) {
        this.f = ozbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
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
        ozb ozbVar = this.f;
        ImageReceiver imageReceiver = ozbVar.Q;
        float f11 = ozbVar.e;
        n97 n97Var = ozbVar.T;
        n97 n97Var2 = ozbVar.S;
        float f12 = ozbVar.d;
        float f13 = ozbVar.c;
        byte b2 = ozbVar.L;
        RectF rectF = ozbVar.w;
        if (!ozbVar.a0 && ozbVar.E == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            mg2 mg2Var = ozbVar.H;
            f2 = 255.0f;
            q14 q14Var = (q14) mg2Var.a.f.get(mg2Var.c);
            if (ozbVar.H.a.l()) {
                i = nwb.w0(nwb.Di, ozbVar.y);
            } else {
                i = q14Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (ozbVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = bh4.A(1.0f, ozbVar.N, bm.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, ozbVar.getWidth() - A, ozbVar.getHeight() - A);
            float f14 = ozbVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, ozbVar.getWidth() - f13, ozbVar.getHeight() - f13);
        r14 r14Var = ozbVar.H.a;
        if (r14Var != null) {
            if (r14Var.l()) {
                ozbVar.H.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    ozbVar.H.getClass();
                    return;
                }
                float M = bm.M(8.0f) + f13;
                if (b2 == 3) {
                    f5 = 5.0f;
                } else {
                    f5 = 22.0f;
                }
                float M2 = bm.M(f5) + f13;
                if (b2 != 0 && b2 != 3) {
                    M = 0.12f * ozbVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(ozbVar.getMeasuredWidth() - (ozbVar.getMeasuredWidth() * 0.65f), M, ozbVar.getMeasuredWidth() - (ozbVar.getMeasuredWidth() * 0.1f), ozbVar.getMeasuredHeight() * 0.32f);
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
                    n97Var2.setBounds((int) rectF.left, ((int) rectF.top) - bm.M(2.0f), bm.M(f3) + ((int) rectF.right), bm.M(2.0f) + ((int) rectF.bottom));
                    n97Var2.Q = (int) (rectF.height() * f4);
                    n97Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(ozbVar.getMeasuredWidth() * 0.1f, ozbVar.getMeasuredHeight() * 0.35f, ozbVar.getMeasuredWidth() * 0.65f, ozbVar.getMeasuredHeight() * 0.55f);
                    b = 3;
                } else {
                    float M3 = f13 + bm.M(5.0f);
                    float M4 = f8 + bm.M(f3) + M;
                    b = 3;
                    if (b2 == 3) {
                        f10 = 0.8f;
                    } else {
                        f10 = 1.0f;
                    }
                    rectF.set(M3, M4, (f6 * f10) + M3, M4 + f8);
                }
                if (b2 != 0 && b2 != b) {
                    n97Var.setBounds(((int) rectF.left) - bm.M(f3), ((int) rectF.top) - bm.M(f9), (int) rectF.right, bm.M(f9) + ((int) rectF.bottom));
                    n97Var.Q = (int) (rectF.height() * f4);
                    n97Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (ozbVar.V != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - bm.M(8.0f), centerY - bm.M(8.0f), height + bm.M(8.0f), bm.M(8.0f) + centerY);
                    imageReceiver.k0(rectF);
                    imageReceiver.h(canvas, null);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = ozbVar.getContext().getDrawable(2131231977).mutate();
                        this.e = drawable;
                    }
                    int i3 = (int) height2;
                    int i4 = (int) centerY;
                    drawable.setBounds(i3 - bm.M(8.0f), i4 - bm.M(8.0f), bm.M(8.0f) + i3, bm.M(8.0f) + i4);
                    this.e.draw(canvas);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        if (ozbVar.U == null) {
            float f15 = ozbVar.b;
            canvas.drawRoundRect(rectF, f15, f15, ozbVar.s);
            canvas.save();
            noThemeStaticLayout = ozbVar.getNoThemeStaticLayout();
            canvas.translate((ozbVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, bm.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        r14 r14Var;
        Path path;
        int[] iArr;
        int i;
        ozb ozbVar = this.f;
        float f2 = ozbVar.b;
        Paint paint = ozbVar.r;
        if (this.d != null) {
            canvas.save();
            path = ozbVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > ozbVar.getWidth() / ozbVar.getHeight()) {
                    int width = (int) ((ozbVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - ozbVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, ozbVar.getHeight());
                } else {
                    int height = (int) ((ozbVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (ozbVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, ozbVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, ozbVar.getWidth(), ozbVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof kn7) && (i = (iArr = ((kn7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = ozbVar.c;
                RectF rectF = bm.P;
                rectF.set(f3, f3, ozbVar.getWidth() - f3, ozbVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        mg2 mg2Var = ozbVar.H;
        if (mg2Var != null && (r14Var = mg2Var.a) != null && r14Var.l() && ozbVar.O != null) {
            return;
        }
        canvas.drawRoundRect(ozbVar.w, f2, f2, ozbVar.s);
    }
}
