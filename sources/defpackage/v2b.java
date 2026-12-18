package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class v2b extends View implements df4 {
    public final byte a = 1;
    public Object b;
    public Object c;
    public final Object d;
    public Object e;
    public Object f;
    public final Object h;

    public v2b(Context context, f6c f6cVar) {
        super(context);
        this.h = f6cVar;
        this.b = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{-1135603, -404714}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.c = new Matrix();
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new y2c(on6.M0(2131744560, null), 14.16f, cm.o());
    }

    public static void a(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = cm.M(24.0f);
            intrinsicHeight = intrinsicWidth;
        }
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.setAlpha((int) (255.0f * f3));
        canvas.save();
        canvas.rotate(f4, f, f2);
        float U1 = cm.U1(0.6f, 1.0f, f3);
        canvas.scale(U1, U1, f, f2);
        le9.n(intrinsicHeight, 2.0f, f2, f - (intrinsicWidth / 2.0f), canvas);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        invalidate();
    }

    public final void b(boolean z, boolean z2) {
        float f;
        fo0 fo0Var = (fo0) this.e;
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            if (z) {
                fo0Var.a(true, false);
            }
        } else if (drawable instanceof af0) {
            af0 af0Var = (af0) drawable;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            af0Var.c(z2, f);
        } else {
            fo0Var.a(z, z2);
        }
    }

    public final void c(Drawable drawable) {
        ef4 ef4Var = (ef4) this.f;
        ef4Var.b();
        ef4Var.c(1.0f);
        this.c = null;
        Drawable drawable2 = (Drawable) this.b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (!((z2b) this.h).R) {
                ((fo0) this.e).a(false, false);
            }
        }
        d();
        invalidate();
    }

    public final void d() {
        z2b z2bVar = (z2b) this.h;
        setBackground(j6c.c0(z2bVar.w0, 1, -1));
        Drawable drawable = (Drawable) this.b;
        if (drawable instanceof af0) {
            ((af0) drawable).a(z2bVar.u0);
            ((af0) ((Drawable) this.b)).b(z2bVar.v0);
        } else if (drawable instanceof fe7) {
            ((fe7) drawable).j = z2bVar.u0;
        } else if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(z2bVar.u0, PorterDuff.Mode.SRC_IN));
        }
        ((Drawable) this.d).setColorFilter(new PorterDuffColorFilter(z2bVar.v0, PorterDuff.Mode.SRC_IN));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Matrix matrix = (Matrix) this.c;
                matrix.reset();
                matrix.postTranslate(cm.M(14.0f), 0.0f);
                matrix.postScale((getWidth() - cm.M(28.0f)) / 255.0f, 1.0f);
                LinearGradient linearGradient = (LinearGradient) this.b;
                linearGradient.setLocalMatrix(matrix);
                Paint paint = (Paint) this.d;
                paint.setShader(linearGradient);
                y2c y2cVar = (y2c) this.f;
                float M = y2cVar.c + cm.M(30.0f);
                Paint paint2 = (Paint) this.e;
                paint2.setColor(j6c.u0(j6c.X6, (f6c) this.h));
                canvas.drawRect(cm.M(24.0f), (getHeight() / 2.0f) - 1.0f, ((getWidth() - M) / 2.0f) - cm.M(8.0f), getHeight() / 2.0f, paint2);
                canvas.drawRect(cm.M(8.0f) + ((getWidth() + M) / 2.0f), (getHeight() / 2.0f) - 1.0f, getWidth() - cm.M(24.0f), getHeight() / 2.0f, paint2);
                RectF rectF = cm.P;
                rectF.set((getWidth() - M) / 2.0f, 0.0f, (getWidth() + M) / 2.0f, getHeight());
                canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                ((y2c) this.f).c((getWidth() - y2cVar.c) / 2.0f, getHeight() / 2.0f, 1.0f, -1, canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                float f2 = ((fo0) this.e).e;
                float f3 = ((ef4) this.f).f;
                Drawable drawable = (Drawable) this.c;
                if (drawable != null && f3 < 0.5f) {
                    a(canvas, drawable, width, height, cyb.B(f3, 2.0f, 1.0f, 1.0f - f2), 0.0f);
                } else {
                    Drawable drawable2 = (Drawable) this.b;
                    if (drawable2 != null && f2 < 1.0f) {
                        float f4 = 1.0f - f2;
                        float f5 = (f3 - 0.5f) * 2.0f;
                        if (drawable == null) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        a(canvas, drawable2, width, height, Math.min(1.0f, f5 + f) * f4, f2 * (-90.0f));
                    }
                }
                if (f2 > 0.0f) {
                    a(canvas, (Drawable) obj, width, height, f2, (1.0f - f2) * 90.0f);
                    return;
                }
                return;
            case 1:
            default:
                super.onDraw(canvas);
                return;
            case 2:
                RectF rectF = (RectF) obj;
                Drawable drawable3 = (Drawable) this.b;
                if (((y2c) this.e) != null) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, (Paint) this.c);
                    float height2 = getHeight() / 2.0f;
                    int M = cm.M(12.0f);
                    float M2 = cm.M(7.0f);
                    int i = (int) M2;
                    int i2 = (int) (height2 - (M / 2.0f));
                    drawable3.setBounds(i, i2, i + M, i2 + M);
                    drawable3.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                    drawable3.draw(canvas);
                    float M3 = M2 + cm.M(4.0f) + M;
                    ((y2c) this.e).c(M3, height2, 1.0f, -1, canvas);
                    if (((y2c) this.f) != null) {
                        float M4 = M3 + ((y2c) this.e).c + cm.M(4.0f);
                        y2c y2cVar = (y2c) this.f;
                        float[] fArr = ((hcd) this.h).f0;
                        int i3 = -7868417;
                        if (fArr != null) {
                            i3 = lq2.f(fArr[8], ndd.p(-7868417, 0, fArr), ndd.p(-7868417, 3, fArr));
                        }
                        y2cVar.c(M4, height2, 1.0f, i3, canvas);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        switch (this.a) {
            case 2:
                float M = cm.M(23.0f);
                y2c y2cVar = (y2c) this.e;
                if (y2cVar == null) {
                    f = 0.0f;
                } else {
                    f = y2cVar.c;
                }
                float M2 = M + f + cm.M(8.0f);
                if (((y2c) this.f) != null) {
                    M2 += cm.M(4.0f) + ((y2c) this.f).c;
                }
                setMeasuredDimension((int) Math.ceil(M2), cm.M(18.0f));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                ((z2b) this.h).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationX(float f) {
        switch (this.a) {
            case 0:
                super.setTranslationX(f);
                ((z2b) this.h).invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                if (drawable != ((Drawable) this.b) && drawable != ((Drawable) this.c) && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void z0(float f, int i) {
        if (i == 1 && f == 1.0f) {
            this.c = null;
        }
    }

    public v2b(hcd hcdVar, Context context) {
        super(context);
        this.h = hcdVar;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new RectF();
        this.b = y40.e(context, 2131231130);
        paint.setColor(654311423);
    }

    public v2b(z2b z2bVar, Context context) {
        super(context);
        this.h = z2bVar;
        i83 i83Var = i83.h;
        this.e = new fo0(0, this, i83Var, 380L, false);
        this.f = new ef4(1, this, i83Var, 380L, 1.0f);
        this.d = context.getDrawable(2131231249).mutate();
        d();
    }
}
