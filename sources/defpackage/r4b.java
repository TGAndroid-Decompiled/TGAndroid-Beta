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
public final class r4b extends View implements hg4 {
    public final byte a = 1;
    public Object b;
    public Object c;
    public final Object d;
    public Object e;
    public Object f;
    public final Object h;

    public r4b(Context context, h8c h8cVar) {
        super(context);
        this.h = h8cVar;
        this.b = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{-1135603, -404714}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.c = new Matrix();
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new z4c(xo6.M0(2131744486, null), 14.16f, cn.o());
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
        dg9.n(intrinsicHeight, 2.0f, f2, f - (intrinsicWidth / 2.0f), canvas);
        drawable.draw(canvas);
        canvas.restore();
    }

    public final void b(boolean z, boolean z2) {
        float f;
        fp0 fp0Var = (fp0) this.e;
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            if (z) {
                fp0Var.a(true, false);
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
            fp0Var.a(z, z2);
        }
    }

    public final void c(Drawable drawable) {
        ig4 ig4Var = (ig4) this.f;
        ig4Var.b();
        ig4Var.c(1.0f);
        this.c = null;
        Drawable drawable2 = (Drawable) this.b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (!((v4b) this.h).R) {
                ((fp0) this.e).a(false, false);
            }
        }
        d();
        invalidate();
    }

    public final void d() {
        v4b v4bVar = (v4b) this.h;
        setBackground(l8c.d0(v4bVar.w0, 1, -1));
        Drawable drawable = (Drawable) this.b;
        if (drawable instanceof ag0) {
            ((ag0) drawable).a(v4bVar.u0);
            ((ag0) ((Drawable) this.b)).b(v4bVar.v0);
        } else if (drawable instanceof sf7) {
            ((sf7) drawable).j = v4bVar.u0;
        } else if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(v4bVar.u0, PorterDuff.Mode.SRC_IN));
        }
        ((Drawable) this.d).setColorFilter(new PorterDuffColorFilter(v4bVar.v0, PorterDuff.Mode.SRC_IN));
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
                z4c z4cVar = (z4c) this.f;
                float M = z4cVar.c + cn.M(30.0f);
                Paint paint2 = (Paint) this.e;
                paint2.setColor(l8c.u0(l8c.X6, (h8c) this.h));
                canvas.drawRect(cn.M(24.0f), (getHeight() / 2.0f) - 1.0f, ((getWidth() - M) / 2.0f) - cn.M(8.0f), getHeight() / 2.0f, paint2);
                canvas.drawRect(cn.M(8.0f) + ((getWidth() + M) / 2.0f), (getHeight() / 2.0f) - 1.0f, getWidth() - cn.M(24.0f), getHeight() / 2.0f, paint2);
                RectF rectF = cn.P;
                rectF.set((getWidth() - M) / 2.0f, 0.0f, (getWidth() + M) / 2.0f, getHeight());
                canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                ((z4c) this.f).c((getWidth() - z4cVar.c) / 2.0f, getHeight() / 2.0f, 1.0f, -1, canvas);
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
                float f3 = ((fp0) this.e).e;
                float f4 = ((ig4) this.f).f;
                Drawable drawable = (Drawable) this.c;
                if (drawable != null && f4 < 0.5f) {
                    f = width;
                    a(canvas, drawable, f, height, xyb.B(f4, 2.0f, 1.0f, 1.0f - f3), 0.0f);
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
                ved vedVar = (ved) this.h;
                if (((z4c) this.e) != null) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    oed oedVar = vedVar.H;
                    ked kedVar = oedVar.b;
                    float[] fArr = (float[]) oedVar.h.b;
                    if (kedVar != null) {
                        int[][] iArr2 = kedVar.H;
                        int[] iArr3 = iArr2[0];
                        if (iArr3 == null) {
                            c = ked.o0[3];
                        } else if (fArr != null && (iArr = iArr2[1]) != null) {
                            c = or2.f(ked.c(fArr[8]), iArr3[3], iArr[3]);
                        } else {
                            c = iArr3[3];
                        }
                    } else {
                        c = bgd.c(-16745754, fArr);
                    }
                    paint.setColor(or2.p(or2.f(0.28235292f, c, bgd.c(-16767562, vedVar.f0)), 217));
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
                    ((z4c) this.e).c(M3, height2, 1.0f, -1, canvas);
                    if (((z4c) this.f) != null) {
                        float M4 = ((z4c) this.e).c + cn.M(4.0f) + M3;
                        z4c z4cVar = (z4c) this.f;
                        float[] fArr2 = vedVar.f0;
                        int i3 = -7868417;
                        if (fArr2 != null) {
                            i3 = or2.f(fArr2[8], bgd.q(-7868417, 0, fArr2), bgd.q(-7868417, 3, fArr2));
                        }
                        z4cVar.c(M4, height2, 1.0f, or2.f(0.3f, i3, -1), canvas);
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
                z4c z4cVar = (z4c) this.e;
                if (z4cVar == null) {
                    f = 0.0f;
                } else {
                    f = z4cVar.c;
                }
                float M2 = M + f + cn.M(8.0f);
                if (((z4c) this.f) != null) {
                    M2 += cn.M(4.0f) + ((z4c) this.f).c;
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
                ((v4b) this.h).invalidate();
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
                ((v4b) this.h).invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    @Override
    public final void v0(float f, int i) {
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
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        invalidate();
    }

    public r4b(ved vedVar, Context context) {
        super(context);
        this.h = vedVar;
        this.c = new Paint(1);
        this.d = new RectF();
        this.b = y50.e(context, 2131231131);
    }

    public r4b(v4b v4bVar, Context context) {
        super(context);
        this.h = v4bVar;
        m93 m93Var = m93.h;
        this.e = new fp0(0, this, m93Var, 380L, false);
        this.f = new ig4(1, this, m93Var, 380L, 1.0f);
        this.d = context.getDrawable(2131231250).mutate();
        d();
    }
}
