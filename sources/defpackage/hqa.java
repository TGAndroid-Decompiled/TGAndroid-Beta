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
public final class hqa extends View implements y94 {
    public final byte a = 1;
    public Object b;
    public Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public hqa(Context context, atb atbVar) {
        super(context);
        this.h = atbVar;
        this.b = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{-1135603, -404714}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.c = new Matrix();
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new upb(ue6.M0(2131744683, null), 14.16f, gl.o());
    }

    public static void a(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = gl.M(24.0f);
            intrinsicHeight = intrinsicWidth;
        }
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.setAlpha((int) (255.0f * f3));
        canvas.save();
        canvas.rotate(f4, f, f2);
        float S1 = gl.S1(0.6f, 1.0f, f3);
        canvas.scale(S1, S1, f, f2);
        nm9.m(intrinsicHeight, 2.0f, f2, f - (intrinsicWidth / 2.0f), canvas);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void D(float f, int i) {
        if (i == 1 && f == 1.0f) {
            this.c = null;
        }
    }

    public final void b(boolean z, boolean z2) {
        float f;
        qm0 qm0Var = (qm0) this.e;
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            if (z) {
                qm0Var.a(true, false);
            }
        } else if (drawable instanceof qd0) {
            qd0 qd0Var = (qd0) drawable;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            qd0Var.c(z2, f);
        } else {
            qm0Var.a(z, z2);
        }
    }

    public final void c(Drawable drawable) {
        z94 z94Var = (z94) this.f;
        z94Var.b();
        z94Var.c(1.0f);
        this.c = null;
        Drawable drawable2 = (Drawable) this.b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (!((lqa) this.h).O) {
                ((qm0) this.e).a(false, false);
            }
        }
        d();
        invalidate();
    }

    public final void d() {
        lqa lqaVar = (lqa) this.h;
        setBackground(etb.f0(lqaVar.t0, 1, -1));
        Drawable drawable = (Drawable) this.b;
        if (drawable instanceof qd0) {
            ((qd0) drawable).a(lqaVar.r0);
            ((qd0) ((Drawable) this.b)).b(lqaVar.s0);
        } else if (drawable instanceof l57) {
            ((l57) drawable).j = lqaVar.r0;
        } else if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(lqaVar.r0, PorterDuff.Mode.SRC_IN));
        }
        ((Drawable) this.d).setColorFilter(new PorterDuffColorFilter(lqaVar.s0, PorterDuff.Mode.SRC_IN));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Matrix matrix = (Matrix) this.c;
                matrix.reset();
                matrix.postTranslate(gl.M(14.0f), 0.0f);
                matrix.postScale((getWidth() - gl.M(28.0f)) / 255.0f, 1.0f);
                LinearGradient linearGradient = (LinearGradient) this.b;
                linearGradient.setLocalMatrix(matrix);
                Paint paint = (Paint) this.d;
                paint.setShader(linearGradient);
                Object obj = this.f;
                upb upbVar = (upb) obj;
                float M = upbVar.c + gl.M(30.0f);
                Paint paint2 = (Paint) this.e;
                paint2.setColor(etb.v0(etb.d7, (atb) this.h));
                canvas.drawRect(gl.M(24.0f), (getHeight() / 2.0f) - 1.0f, ((getWidth() - M) / 2.0f) - gl.M(8.0f), getHeight() / 2.0f, paint2);
                canvas.drawRect(gl.M(8.0f) + ((getWidth() + M) / 2.0f), (getHeight() / 2.0f) - 1.0f, getWidth() - gl.M(24.0f), getHeight() / 2.0f, paint2);
                RectF rectF = gl.P;
                rectF.set((getWidth() - M) / 2.0f, 0.0f, (getWidth() + M) / 2.0f, getHeight());
                canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                ((upb) obj).c((getWidth() - upbVar.c) / 2.0f, getHeight() / 2.0f, 1.0f, -1, canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        switch (this.a) {
            case 0:
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                float f2 = ((qm0) this.e).e;
                float f3 = ((z94) this.f).f;
                Drawable drawable = (Drawable) this.c;
                if (drawable != null && f3 < 0.5f) {
                    float B = psb.B(f3, 2.0f, 1.0f, 1.0f - f2);
                    canvas2 = canvas;
                    a(canvas2, drawable, width, height, B, 0.0f);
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
                        canvas2 = canvas;
                        a(canvas2, drawable2, width, height, Math.min(1.0f, f5 + f) * f4, (-90.0f) * f2);
                    } else {
                        canvas2 = canvas;
                    }
                }
                if (f2 > 0.0f) {
                    a(canvas2, (Drawable) this.d, width, height, f2, (1.0f - f2) * 90.0f);
                    return;
                }
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                ((lqa) this.h).invalidate();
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
                ((lqa) this.h).invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        invalidate();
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

    public hqa(lqa lqaVar, Context context) {
        super(context);
        this.h = lqaVar;
        q53 q53Var = q53.h;
        this.e = new qm0(0, this, q53Var, 380L, false);
        this.f = new z94(1, this, q53Var, 380L, 1.0f);
        this.d = context.getDrawable(2131231247).mutate();
        d();
    }
}
