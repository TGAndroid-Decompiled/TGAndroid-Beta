package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.PasscodeActivity;
public final class l05 extends cqa {
    public final byte a0;
    public final Object b0;
    public final Object c0;

    public l05(Context context, ot0 ot0Var) {
        super(context, null);
        this.a0 = (byte) 2;
        this.c0 = ot0Var;
        this.b0 = new oh2((byte) 20);
    }

    @Override
    public final boolean H() {
        switch (this.a0) {
            case 0:
            case 2:
                return false;
            case 1:
            default:
                return super.H();
        }
    }

    @Override
    public final boolean I() {
        switch (this.a0) {
            case 0:
            case 2:
                return false;
            case 1:
            default:
                return super.I();
        }
    }

    @Override
    public final void M(Drawable drawable) {
        Bitmap bitmap;
        float f;
        float f2;
        float f3;
        float f4;
        switch (this.a0) {
            case 0:
                q05 q05Var = (q05) this.c0;
                b45 c = q05Var.l1.c(drawable);
                q05Var.m1.a = c;
                oca M0 = ave.M0((wue) this.b0);
                oca ocaVar = q05Var.o1;
                ocaVar.i(1).c.a(M0.i(1).c.b);
                ocaVar.i(2).c.a(M0.i(2).c.b);
                if (c instanceof f45) {
                    bitmap = ((f45) c).f;
                } else {
                    bitmap = null;
                }
                if (bitmap == null) {
                    ocaVar.h(null, null);
                    ocaVar.f(1, null, 255);
                    ocaVar.f(2, null, 255);
                    return;
                }
                ocaVar.h(bitmap, ((f45) c).d);
                if (drawable instanceof p82) {
                    drawable = ((p82) drawable).c(false);
                }
                boolean o = ave.I.o();
                ColorMatrix colorMatrix = new ColorMatrix();
                colorMatrix.setSaturation(1.6f);
                if (drawable instanceof vk7) {
                    if (o) {
                        f3 = 0.97f;
                    } else {
                        f3 = 0.92f;
                    }
                    pm.p2(colorMatrix, f3);
                    if (o) {
                        f4 = 0.12f;
                    } else {
                        f4 = -0.06f;
                    }
                    pm.h(colorMatrix, f4);
                } else {
                    if (o) {
                        f = 0.9f;
                    } else {
                        f = 0.84f;
                    }
                    pm.p2(colorMatrix, f);
                    if (o) {
                        f2 = -0.04f;
                    } else {
                        f2 = 0.06f;
                    }
                    pm.h(colorMatrix, f2);
                }
                ocaVar.f(1, colorMatrix, 255);
                ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                pm.i(colorMatrix2, 0.26f);
                pm.p2(colorMatrix2, 0.92f);
                ocaVar.f(2, colorMatrix2, 255);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        byte b = this.a0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                q05 q05Var = (q05) obj;
                if (view == this.P) {
                    b45 b45Var = q05Var.m1.a;
                    if (b45Var instanceof f45) {
                        f45 f45Var = (f45) b45Var;
                        int width = getWidth();
                        int height = getHeight();
                        f45Var.h = width;
                        f45Var.n = height;
                    }
                    q05Var.m1.f(0.0f, 0.0f, getWidth(), getHeight(), canvas);
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 1:
            default:
                return super.drawChild(canvas, view, j);
            case 2:
                if (view == ((ot0) obj)) {
                    canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.save();
                    RectF rectF = pm.P;
                    rectF.set(0.0f, 0.0f, pm.M(45.0f), getHeight());
                    ((oh2) this.b0).l(canvas, rectF, 0, 1.0f);
                    canvas.restore();
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final Drawable getNewDrawable() {
        switch (this.a0) {
            case 0:
                Drawable drawable = ((q05) this.c0).x1;
                if (drawable == null) {
                    return super.getNewDrawable();
                }
                return drawable;
            default:
                return super.getNewDrawable();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        View m0;
        byte b = this.a0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((q05) obj).y0();
                return;
            case 1:
                FrameLayout frameLayout = (FrameLayout) this.b0;
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (passcodeActivity.w.getVisibility() != 8 && J() >= pm.M(20.0f)) {
                    if (passcodeActivity.v0()) {
                        int measuredWidth = getMeasuredWidth();
                        measuredHeight = J() + (getMeasuredHeight() - pm.M(230.0f));
                        frameLayout.layout(0, 0, measuredWidth, measuredHeight);
                    } else {
                        int measuredWidth2 = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight();
                        frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
                    }
                } else if (passcodeActivity.w.getVisibility() != 8) {
                    int measuredWidth3 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight() - pm.M(230.0f);
                    frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
                } else {
                    int measuredWidth4 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                    frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
                }
                if (PasscodeActivity.k0(passcodeActivity) != null) {
                    m0 = PasscodeActivity.l0(passcodeActivity);
                } else {
                    m0 = PasscodeActivity.m0(passcodeActivity);
                }
                if (m0 != null && m0.getParent() == this) {
                    m0.layout(0, 0, m0.getMeasuredWidth(), m0.getMeasuredHeight());
                }
                passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), pm.M(230.0f) + measuredHeight);
                K();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        View p0;
        byte b = this.a0;
        Object obj = this.c0;
        switch (b) {
            case 1:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (passcodeActivity.w.getVisibility() != 8 && J() < pm.M(20.0f)) {
                    i3 = size2 - pm.M(230.0f);
                } else {
                    i3 = size2;
                }
                ((FrameLayout) this.b0).measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(230.0f), 1073741824));
                if (PasscodeActivity.n0(passcodeActivity) != null) {
                    p0 = PasscodeActivity.o0(passcodeActivity);
                } else {
                    p0 = PasscodeActivity.p0(passcodeActivity);
                }
                if (p0 != null && p0.getParent() == this) {
                    p0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                    return;
                }
                return;
            case 2:
                super.onMeasure(i, i2);
                ot0 ot0Var = (ot0) obj;
                ot0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.q.x, 1073741824), i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ot0Var.getMeasuredHeight() + pm.M(24.0f));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public l05(Object obj, Context context, Object obj2, byte b) {
        super(context, null);
        this.a0 = b;
        this.c0 = obj;
        this.b0 = obj2;
    }
}
