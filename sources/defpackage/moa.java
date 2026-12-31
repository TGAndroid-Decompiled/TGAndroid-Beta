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
public final class moa extends View implements ka4 {
    public final byte a = 1;
    public Object b;
    public Object c;
    public final Object d;
    public Object e;
    public Object f;
    public final Object h;

    public moa(Context context, wue wueVar) {
        super(context);
        this.h = wueVar;
        this.b = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{-1135603, -404714}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.c = new Matrix();
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new ore(rf6.M0(2131744454, null), 14.16f, pm.o());
    }

    public static void a(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = pm.M(24.0f);
            intrinsicHeight = intrinsicWidth;
        }
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.setAlpha((int) (255.0f * f3));
        canvas.save();
        canvas.rotate(f4, f, f2);
        float V1 = pm.V1(0.6f, 1.0f, f3);
        canvas.scale(V1, V1, f, f2);
        loa.r(intrinsicHeight, 2.0f, f2, f - (intrinsicWidth / 2.0f), canvas);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void G0(float f, int i) {
        if (i == 1 && f == 1.0f) {
            this.c = null;
        }
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        invalidate();
    }

    public final void b(boolean z, boolean z2) {
        float f;
        zn0 zn0Var = (zn0) this.e;
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            if (z) {
                zn0Var.a(true, false);
            }
        } else if (drawable instanceof ze0) {
            ze0 ze0Var = (ze0) drawable;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ze0Var.c(z2, f);
        } else {
            zn0Var.a(z, z2);
        }
    }

    public final void c(Drawable drawable) {
        la4 la4Var = (la4) this.f;
        la4Var.b();
        la4Var.c(1.0f);
        this.c = null;
        Drawable drawable2 = (Drawable) this.b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (!((poa) this.h).R) {
                ((zn0) this.e).a(false, false);
            }
        }
        d();
        invalidate();
    }

    public final void d() {
        poa poaVar = (poa) this.h;
        setBackground(ave.d0(poaVar.w0, 1, -1));
        Drawable drawable = (Drawable) this.b;
        if (drawable instanceof ze0) {
            ((ze0) drawable).a(poaVar.u0);
            ((ze0) ((Drawable) this.b)).b(poaVar.v0);
        } else if (drawable instanceof r57) {
            ((r57) drawable).j = poaVar.u0;
        } else if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(poaVar.u0, PorterDuff.Mode.SRC_IN));
        }
        ((Drawable) this.d).setColorFilter(new PorterDuffColorFilter(poaVar.v0, PorterDuff.Mode.SRC_IN));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Matrix matrix = (Matrix) this.c;
                matrix.reset();
                matrix.postTranslate(pm.M(14.0f), 0.0f);
                matrix.postScale((getWidth() - pm.M(28.0f)) / 255.0f, 1.0f);
                LinearGradient linearGradient = (LinearGradient) this.b;
                linearGradient.setLocalMatrix(matrix);
                Paint paint = (Paint) this.d;
                paint.setShader(linearGradient);
                ore oreVar = (ore) this.f;
                float M = oreVar.c + pm.M(30.0f);
                Paint paint2 = (Paint) this.e;
                paint2.setColor(ave.u0(ave.X6, (wue) this.h));
                canvas.drawRect(pm.M(24.0f), (getHeight() / 2.0f) - 1.0f, ((getWidth() - M) / 2.0f) - pm.M(8.0f), getHeight() / 2.0f, paint2);
                canvas.drawRect(pm.M(8.0f) + ((getWidth() + M) / 2.0f), (getHeight() / 2.0f) - 1.0f, getWidth() - pm.M(24.0f), getHeight() / 2.0f, paint2);
                RectF rectF = pm.P;
                rectF.set((getWidth() - M) / 2.0f, 0.0f, (getWidth() + M) / 2.0f, getHeight());
                canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                ((ore) this.f).c((getWidth() - oreVar.c) / 2.0f, getHeight() / 2.0f, 1.0f, -1, canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int c;
        int[] iArr;
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                float f3 = ((zn0) this.e).e;
                float f4 = ((la4) this.f).f;
                Drawable drawable = (Drawable) this.c;
                if (drawable != null && f4 < 0.5f) {
                    f = width;
                    a(canvas, drawable, f, height, loa.B(f4, 2.0f, 1.0f, 1.0f - f3), 0.0f);
                } else {
                    Drawable drawable2 = (Drawable) this.b;
                    if (drawable2 != null && f3 < 1.0f) {
                        float f5 = 1.0f - f3;
                        float f6 = (f4 - 0.5f) * 2.0f;
                        if (drawable == null) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        f = width;
                        a(canvas, drawable2, f, height, Math.min(1.0f, f6 + f2) * f5, f3 * (-90.0f));
                    } else {
                        f = width;
                    }
                }
                if (f3 > 0.0f) {
                    a(canvas, (Drawable) obj, f, height, f3, (1.0f - f3) * 90.0f);
                    return;
                }
                return;
            case 1:
            default:
                super.onDraw(canvas);
                return;
            case 2:
                Paint paint = (Paint) this.c;
                RectF rectF = (RectF) obj;
                Drawable drawable3 = (Drawable) this.b;
                i0g i0gVar = (i0g) this.h;
                if (((ore) this.e) != null) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    c0g c0gVar = i0gVar.H;
                    yzf yzfVar = c0gVar.b;
                    float[] fArr = (float[]) c0gVar.h.b;
                    if (yzfVar != null) {
                        int[][] iArr2 = yzfVar.H;
                        int[] iArr3 = iArr2[0];
                        if (iArr3 == null) {
                            c = yzf.o0[3];
                        } else if (fArr != null && (iArr = iArr2[1]) != null) {
                            c = en2.f(yzf.c(fArr[8]), iArr3[3], iArr[3]);
                        } else {
                            c = iArr3[3];
                        }
                    } else {
                        c = p1g.c(-16745754, fArr);
                    }
                    paint.setColor(en2.p(en2.f(0.28235292f, c, p1g.c(-16767562, i0gVar.f0)), 217));
                    canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                    float height2 = getHeight() / 2.0f;
                    int M = pm.M(12.0f);
                    float M2 = pm.M(7.0f);
                    int i = (int) M2;
                    int i2 = (int) (height2 - (M / 2.0f));
                    drawable3.setBounds(i, i2, i + M, i2 + M);
                    drawable3.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                    drawable3.draw(canvas);
                    float M3 = pm.M(4.0f) + M + M2;
                    ((ore) this.e).c(M3, height2, 1.0f, -1, canvas);
                    if (((ore) this.f) != null) {
                        float M4 = ((ore) this.e).c + pm.M(4.0f) + M3;
                        ore oreVar = (ore) this.f;
                        float[] fArr2 = i0gVar.f0;
                        int i3 = -7868417;
                        if (fArr2 != null) {
                            i3 = en2.f(fArr2[8], p1g.q(-7868417, 0, fArr2), p1g.q(-7868417, 3, fArr2));
                        }
                        oreVar.c(M4, height2, 1.0f, en2.f(0.3f, i3, -1), canvas);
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
                float M = pm.M(23.0f);
                ore oreVar = (ore) this.e;
                if (oreVar == null) {
                    f = 0.0f;
                } else {
                    f = oreVar.c;
                }
                float M2 = M + f + pm.M(8.0f);
                if (((ore) this.f) != null) {
                    M2 += pm.M(4.0f) + ((ore) this.f).c;
                }
                setMeasuredDimension((int) Math.ceil(M2), pm.M(18.0f));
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
                ((poa) this.h).invalidate();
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
                ((poa) this.h).invalidate();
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

    public moa(i0g i0gVar, Context context) {
        super(context);
        this.h = i0gVar;
        this.c = new Paint(1);
        this.d = new RectF();
        this.b = c50.e(context, 2131231131);
    }

    public moa(poa poaVar, Context context) {
        super(context);
        this.h = poaVar;
        t43 t43Var = t43.h;
        this.e = new zn0(0, this, t43Var, 380L, false);
        this.f = new la4(1, this, t43Var, 380L, 1.0f);
        this.d = context.getDrawable(2131231250).mutate();
        d();
    }
}
