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
public final class r3b extends View implements fg4 {
    public final byte a = 1;
    public Object b;
    public Object c;
    public final Object d;
    public Object e;
    public Object f;
    public final Object h;

    public r3b(Context context, z6c z6cVar) {
        super(context);
        this.h = z6cVar;
        this.b = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{-1135603, -404714}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.c = new Matrix();
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new t3c(uo6.M0(2131744489, null), 14.16f, cn.o());
    }

    public static void a(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = cn.M(24.0f);
            intrinsicHeight = intrinsicWidth;
        }
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.setAlpha((int) (255.0f * f3));
        canvas.save();
        canvas.rotate(f4, f, f2);
        float V1 = cn.V1(0.6f, 1.0f, f3);
        canvas.scale(V1, V1, f, f2);
        hd9.m(intrinsicHeight, 2.0f, f2, f - (intrinsicWidth / 2.0f), canvas);
        drawable.draw(canvas);
        canvas.restore();
    }

    public final void b(boolean z, boolean z2) {
        float f;
        ep0 ep0Var = (ep0) this.e;
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            if (z) {
                ep0Var.a(true, false);
            }
        } else if (drawable instanceof ag0) {
            ag0 ag0Var = (ag0) drawable;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ag0Var.c(z2, f);
        } else {
            ep0Var.a(z, z2);
        }
    }

    public final void c(Drawable drawable) {
        gg4 gg4Var = (gg4) this.f;
        gg4Var.b();
        gg4Var.c(1.0f);
        this.c = null;
        Drawable drawable2 = (Drawable) this.b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (!((v3b) this.h).R) {
                ((ep0) this.e).a(false, false);
            }
        }
        d();
        invalidate();
    }

    public final void d() {
        v3b v3bVar = (v3b) this.h;
        setBackground(d7c.d0(v3bVar.w0, 1, -1));
        Drawable drawable = (Drawable) this.b;
        if (drawable instanceof ag0) {
            ((ag0) drawable).a(v3bVar.u0);
            ((ag0) ((Drawable) this.b)).b(v3bVar.v0);
        } else if (drawable instanceof df7) {
            ((df7) drawable).j = v3bVar.u0;
        } else if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(v3bVar.u0, PorterDuff.Mode.SRC_IN));
        }
        ((Drawable) this.d).setColorFilter(new PorterDuffColorFilter(v3bVar.v0, PorterDuff.Mode.SRC_IN));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Matrix matrix = (Matrix) this.c;
                matrix.reset();
                matrix.postTranslate(cn.M(14.0f), 0.0f);
                matrix.postScale((getWidth() - cn.M(28.0f)) / 255.0f, 1.0f);
                LinearGradient linearGradient = (LinearGradient) this.b;
                linearGradient.setLocalMatrix(matrix);
                Paint paint = (Paint) this.d;
                paint.setShader(linearGradient);
                t3c t3cVar = (t3c) this.f;
                float M = t3cVar.c + cn.M(30.0f);
                Paint paint2 = (Paint) this.e;
                paint2.setColor(d7c.u0(d7c.X6, (z6c) this.h));
                canvas.drawRect(cn.M(24.0f), (getHeight() / 2.0f) - 1.0f, ((getWidth() - M) / 2.0f) - cn.M(8.0f), getHeight() / 2.0f, paint2);
                canvas.drawRect(cn.M(8.0f) + ((getWidth() + M) / 2.0f), (getHeight() / 2.0f) - 1.0f, getWidth() - cn.M(24.0f), getHeight() / 2.0f, paint2);
                RectF rectF = cn.P;
                rectF.set((getWidth() - M) / 2.0f, 0.0f, (getWidth() + M) / 2.0f, getHeight());
                canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                ((t3c) this.f).c((getWidth() - t3cVar.c) / 2.0f, getHeight() / 2.0f, 1.0f, -1, canvas);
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
                float f3 = ((ep0) this.e).e;
                float f4 = ((gg4) this.f).f;
                Drawable drawable = (Drawable) this.c;
                if (drawable != null && f4 < 0.5f) {
                    f = width;
                    a(canvas, drawable, f, height, bxb.B(f4, 2.0f, 1.0f, 1.0f - f3), 0.0f);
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
                kdd kddVar = (kdd) this.h;
                if (((t3c) this.e) != null) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    edd eddVar = kddVar.H;
                    add addVar = eddVar.b;
                    float[] fArr = (float[]) eddVar.h.b;
                    if (addVar != null) {
                        int[][] iArr2 = addVar.H;
                        int[] iArr3 = iArr2[0];
                        if (iArr3 == null) {
                            c = add.o0[3];
                        } else if (fArr != null && (iArr = iArr2[1]) != null) {
                            c = mr2.f(add.c(fArr[8]), iArr3[3], iArr[3]);
                        } else {
                            c = iArr3[3];
                        }
                    } else {
                        c = red.c(-16745754, fArr);
                    }
                    paint.setColor(mr2.p(mr2.f(0.28235292f, c, red.c(-16767562, kddVar.f0)), 217));
                    canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                    float height2 = getHeight() / 2.0f;
                    int M = cn.M(12.0f);
                    float M2 = cn.M(7.0f);
                    int i = (int) M2;
                    int i2 = (int) (height2 - (M / 2.0f));
                    drawable3.setBounds(i, i2, i + M, i2 + M);
                    drawable3.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                    drawable3.draw(canvas);
                    float M3 = cn.M(4.0f) + M + M2;
                    ((t3c) this.e).c(M3, height2, 1.0f, -1, canvas);
                    if (((t3c) this.f) != null) {
                        float M4 = ((t3c) this.e).c + cn.M(4.0f) + M3;
                        t3c t3cVar = (t3c) this.f;
                        float[] fArr2 = kddVar.f0;
                        int i3 = -7868417;
                        if (fArr2 != null) {
                            i3 = mr2.f(fArr2[8], red.q(-7868417, 0, fArr2), red.q(-7868417, 3, fArr2));
                        }
                        t3cVar.c(M4, height2, 1.0f, mr2.f(0.3f, i3, -1), canvas);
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
                float M = cn.M(23.0f);
                t3c t3cVar = (t3c) this.e;
                if (t3cVar == null) {
                    f = 0.0f;
                } else {
                    f = t3cVar.c;
                }
                float M2 = M + f + cn.M(8.0f);
                if (((t3c) this.f) != null) {
                    M2 += cn.M(4.0f) + ((t3c) this.f).c;
                }
                setMeasuredDimension((int) Math.ceil(M2), cn.M(18.0f));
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
                ((v3b) this.h).invalidate();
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
                ((v3b) this.h).invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    @Override
    public final void u0(float f, int i) {
        if (i == 1 && f == 1.0f) {
            this.c = null;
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
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        invalidate();
    }

    public r3b(kdd kddVar, Context context) {
        super(context);
        this.h = kddVar;
        this.c = new Paint(1);
        this.d = new RectF();
        this.b = y50.e(context, 2131231131);
    }

    public r3b(v3b v3bVar, Context context) {
        super(context);
        this.h = v3bVar;
        k93 k93Var = k93.h;
        this.e = new ep0(0, this, k93Var, 380L, false);
        this.f = new gg4(1, this, k93Var, 380L, 1.0f);
        this.d = context.getDrawable(2131231250).mutate();
        d();
    }
}
