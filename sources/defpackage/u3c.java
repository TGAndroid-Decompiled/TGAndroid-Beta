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
public final class u3c {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final v3c f;

    public u3c(v3c v3cVar) {
        this.f = v3cVar;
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
        v3c v3cVar = this.f;
        ImageReceiver imageReceiver = v3cVar.Q;
        float f11 = v3cVar.e;
        eb7 eb7Var = v3cVar.T;
        eb7 eb7Var2 = v3cVar.S;
        float f12 = v3cVar.d;
        float f13 = v3cVar.c;
        byte b2 = v3cVar.L;
        RectF rectF = v3cVar.w;
        if (!v3cVar.a0 && v3cVar.E == null) {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        } else {
            ug2 ug2Var = v3cVar.H;
            f2 = 255.0f;
            d24 d24Var = (d24) ug2Var.a.f.get(ug2Var.c);
            if (v3cVar.H.a.l()) {
                i = p0c.u0(p0c.xi, v3cVar.y);
            } else {
                i = d24Var.j;
            }
            Paint paint = this.a;
            paint.setColor(i);
            paint.setAlpha((int) (v3cVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float z = ho4.z(1.0f, v3cVar.N, bm.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(z, z, v3cVar.getWidth() - z, v3cVar.getHeight() - z);
            float f14 = v3cVar.a;
            canvas.drawRoundRect(rectF, f14, f14, paint);
        }
        int i2 = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i2);
        Paint paint3 = this.c;
        paint3.setAlpha(i2);
        rectF.set(f13, f13, v3cVar.getWidth() - f13, v3cVar.getHeight() - f13);
        e24 e24Var = v3cVar.H.a;
        if (e24Var != null) {
            if (e24Var.l()) {
                v3cVar.H.a.getClass();
            } else if (b2 != 4) {
                if (b2 == 2) {
                    v3cVar.H.getClass();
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
                    M = 0.12f * v3cVar.getMeasuredHeight();
                    f6 = f11;
                    rectF.set(v3cVar.getMeasuredWidth() - (v3cVar.getMeasuredWidth() * 0.65f), M, v3cVar.getMeasuredWidth() - (v3cVar.getMeasuredWidth() * 0.1f), v3cVar.getMeasuredHeight() * 0.32f);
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
                    eb7Var2.setBounds((int) rectF.left, ((int) rectF.top) - bm.M(2.0f), bm.M(f3) + ((int) rectF.right), bm.M(2.0f) + ((int) rectF.bottom));
                    eb7Var2.Q = (int) (rectF.height() * f4);
                    eb7Var2.c(canvas, paint2);
                } else {
                    f8 = f12;
                    f9 = 2.0f;
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                }
                if (b2 != 0 && b2 != 3) {
                    rectF.set(v3cVar.getMeasuredWidth() * 0.1f, v3cVar.getMeasuredHeight() * 0.35f, v3cVar.getMeasuredWidth() * 0.65f, v3cVar.getMeasuredHeight() * 0.55f);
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
                    eb7Var.setBounds(((int) rectF.left) - bm.M(f3), ((int) rectF.top) - bm.M(f9), (int) rectF.right, bm.M(f9) + ((int) rectF.bottom));
                    eb7Var.Q = (int) (rectF.height() * f4);
                    eb7Var.c(canvas, paint3);
                    return;
                }
                canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                if (v3cVar.V != 0) {
                    float centerY = rectF.centerY();
                    float height = (rectF.height() / f9) + rectF.left;
                    float height2 = rectF.right - (rectF.height() / f9);
                    rectF.set(height - bm.M(8.0f), centerY - bm.M(8.0f), height + bm.M(8.0f), bm.M(8.0f) + centerY);
                    imageReceiver.i0(rectF);
                    imageReceiver.g(canvas);
                    Drawable drawable = this.e;
                    if (drawable == null) {
                        drawable = v3cVar.getContext().getDrawable(2131231981).mutate();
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
        if (v3cVar.U == null) {
            float f15 = v3cVar.b;
            canvas.drawRoundRect(rectF, f15, f15, v3cVar.s);
            canvas.save();
            noThemeStaticLayout = v3cVar.getNoThemeStaticLayout();
            canvas.translate((v3cVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, bm.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        e24 e24Var;
        Path path;
        int[] iArr;
        int i;
        v3c v3cVar = this.f;
        float f2 = v3cVar.b;
        Paint paint = v3cVar.r;
        if (this.d != null) {
            canvas.save();
            path = v3cVar.x;
            canvas.clipPath(path);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = this.d.getIntrinsicHeight();
                if (intrinsicWidth / intrinsicHeight > v3cVar.getWidth() / v3cVar.getHeight()) {
                    int width = (int) ((v3cVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                    int width2 = (width - v3cVar.getWidth()) / 2;
                    this.d.setBounds(width2, 0, width + width2, v3cVar.getHeight());
                } else {
                    int height = (int) ((v3cVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                    int height2 = (v3cVar.getHeight() - height) / 2;
                    this.d.setBounds(0, height2, v3cVar.getWidth(), height + height2);
                }
            } else {
                drawable.setBounds(0, 0, v3cVar.getWidth(), v3cVar.getHeight());
            }
            this.d.setAlpha((int) (255.0f * f));
            this.d.draw(canvas);
            Drawable drawable2 = this.d;
            if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof cp7) && (i = (iArr = ((cp7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * f));
                float f3 = v3cVar.c;
                RectF rectF = bm.P;
                rectF.set(f3, f3, v3cVar.getWidth() - f3, v3cVar.getHeight() - f3);
                canvas.drawRoundRect(rectF, f2, f2, paint);
                paint.setAlpha(alpha);
            }
            canvas.restore();
            return;
        }
        ug2 ug2Var = v3cVar.H;
        if (ug2Var != null && (e24Var = ug2Var.a) != null && e24Var.l() && v3cVar.O != null) {
            return;
        }
        canvas.drawRoundRect(v3cVar.w, f2, f2, v3cVar.s);
    }
}
