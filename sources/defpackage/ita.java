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
public final class ita extends View implements kc4 {
    public final byte a = 1;
    public Object b;
    public Object c;
    public final Object d;
    public Object e;
    public Object f;
    public final Object h;

    public ita(Context context, wie wieVar) {
        super(context);
        this.h = wieVar;
        this.b = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{-1135603, -404714}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.c = new Matrix();
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new qfe(ki6.M0(2131744489, null), 14.16f, nm.o());
    }

    public static void a(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = nm.M(24.0f);
            intrinsicHeight = intrinsicWidth;
        }
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.setAlpha((int) (255.0f * f3));
        canvas.save();
        canvas.rotate(f4, f, f2);
        float V1 = nm.V1(0.6f, 1.0f, f3);
        canvas.scale(V1, V1, f, f2);
        g59.m(intrinsicHeight, 2.0f, f2, f - (intrinsicWidth / 2.0f), canvas);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        invalidate();
    }

    @Override
    public final void a0(float f, int i) {
        if (i == 1 && f == 1.0f) {
            this.c = null;
        }
    }

    public final void b(boolean z, boolean z2) {
        float f;
        fo0 fo0Var = (fo0) this.e;
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            if (z) {
                fo0Var.a(true, false);
            }
        } else if (drawable instanceof ff0) {
            ff0 ff0Var = (ff0) drawable;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ff0Var.c(z2, f);
        } else {
            fo0Var.a(z, z2);
        }
    }

    public final void c(Drawable drawable) {
        lc4 lc4Var = (lc4) this.f;
        lc4Var.b();
        lc4Var.c(1.0f);
        this.c = null;
        Drawable drawable2 = (Drawable) this.b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (!((mta) this.h).R) {
                ((fo0) this.e).a(false, false);
            }
        }
        d();
        invalidate();
    }

    public final void d() {
        mta mtaVar = (mta) this.h;
        setBackground(aje.d0(mtaVar.w0, 1, -1));
        Drawable drawable = (Drawable) this.b;
        if (drawable instanceof ff0) {
            ((ff0) drawable).a(mtaVar.u0);
            ((ff0) ((Drawable) this.b)).b(mtaVar.v0);
        } else if (drawable instanceof l87) {
            ((l87) drawable).j = mtaVar.u0;
        } else if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(mtaVar.u0, PorterDuff.Mode.SRC_IN));
        }
        ((Drawable) this.d).setColorFilter(new PorterDuffColorFilter(mtaVar.v0, PorterDuff.Mode.SRC_IN));
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Matrix matrix = (Matrix) this.c;
                matrix.reset();
                matrix.postTranslate(nm.M(14.0f), 0.0f);
                matrix.postScale((getWidth() - nm.M(28.0f)) / 255.0f, 1.0f);
                LinearGradient linearGradient = (LinearGradient) this.b;
                linearGradient.setLocalMatrix(matrix);
                Paint paint = (Paint) this.d;
                paint.setShader(linearGradient);
                qfe qfeVar = (qfe) this.f;
                float M = qfeVar.c + nm.M(30.0f);
                Paint paint2 = (Paint) this.e;
                paint2.setColor(aje.u0(aje.X6, (wie) this.h));
                canvas.drawRect(nm.M(24.0f), (getHeight() / 2.0f) - 1.0f, ((getWidth() - M) / 2.0f) - nm.M(8.0f), getHeight() / 2.0f, paint2);
                canvas.drawRect(nm.M(8.0f) + ((getWidth() + M) / 2.0f), (getHeight() / 2.0f) - 1.0f, getWidth() - nm.M(24.0f), getHeight() / 2.0f, paint2);
                RectF rectF = nm.P;
                rectF.set((getWidth() - M) / 2.0f, 0.0f, (getWidth() + M) / 2.0f, getHeight());
                canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                ((qfe) this.f).c((getWidth() - qfeVar.c) / 2.0f, getHeight() / 2.0f, 1.0f, -1, canvas);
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
                float f3 = ((fo0) this.e).e;
                float f4 = ((lc4) this.f).f;
                Drawable drawable = (Drawable) this.c;
                if (drawable != null && f4 < 0.5f) {
                    f = width;
                    a(canvas, drawable, f, height, emb.B(f4, 2.0f, 1.0f, 1.0f - f3), 0.0f);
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
                oof oofVar = (oof) this.h;
                if (((qfe) this.e) != null) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    iof iofVar = oofVar.H;
                    eof eofVar = iofVar.b;
                    float[] fArr = (float[]) iofVar.h.b;
                    if (eofVar != null) {
                        int[][] iArr2 = eofVar.H;
                        int[] iArr3 = iArr2[0];
                        if (iArr3 == null) {
                            c = eof.o0[3];
                        } else if (fArr != null && (iArr = iArr2[1]) != null) {
                            c = ro2.f(eof.c(fArr[8]), iArr3[3], iArr[3]);
                        } else {
                            c = iArr3[3];
                        }
                    } else {
                        c = vpf.c(-16745754, fArr);
                    }
                    paint.setColor(ro2.p(ro2.f(0.28235292f, c, vpf.c(-16767562, oofVar.f0)), 217));
                    canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                    float height2 = getHeight() / 2.0f;
                    int M = nm.M(12.0f);
                    float M2 = nm.M(7.0f);
                    int i = (int) M2;
                    int i2 = (int) (height2 - (M / 2.0f));
                    drawable3.setBounds(i, i2, i + M, i2 + M);
                    drawable3.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                    drawable3.draw(canvas);
                    float M3 = nm.M(4.0f) + M + M2;
                    ((qfe) this.e).c(M3, height2, 1.0f, -1, canvas);
                    if (((qfe) this.f) != null) {
                        float M4 = ((qfe) this.e).c + nm.M(4.0f) + M3;
                        qfe qfeVar = (qfe) this.f;
                        float[] fArr2 = oofVar.f0;
                        int i3 = -7868417;
                        if (fArr2 != null) {
                            i3 = ro2.f(fArr2[8], vpf.q(-7868417, 0, fArr2), vpf.q(-7868417, 3, fArr2));
                        }
                        qfeVar.c(M4, height2, 1.0f, ro2.f(0.3f, i3, -1), canvas);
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
                float M = nm.M(23.0f);
                qfe qfeVar = (qfe) this.e;
                if (qfeVar == null) {
                    f = 0.0f;
                } else {
                    f = qfeVar.c;
                }
                float M2 = M + f + nm.M(8.0f);
                if (((qfe) this.f) != null) {
                    M2 += nm.M(4.0f) + ((qfe) this.f).c;
                }
                setMeasuredDimension((int) Math.ceil(M2), nm.M(18.0f));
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
                ((mta) this.h).invalidate();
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
                ((mta) this.h).invalidate();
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

    public ita(oof oofVar, Context context) {
        super(context);
        this.h = oofVar;
        this.c = new Paint(1);
        this.d = new RectF();
        this.b = h50.e(context, 2131231131);
    }

    public ita(mta mtaVar, Context context) {
        super(context);
        this.h = mtaVar;
        h63 h63Var = h63.h;
        this.e = new fo0(0, this, h63Var, 380L, false);
        this.f = new lc4(1, this, h63Var, 380L, 1.0f);
        this.d = context.getDrawable(2131231250).mutate();
        d();
    }
}
