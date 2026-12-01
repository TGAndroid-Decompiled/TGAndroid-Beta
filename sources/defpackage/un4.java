package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
import org.telegram.ui.LaunchActivity;
public final class un4 extends View {
    public final byte a = 3;
    public final Object b;
    public Object c;
    public Object d;

    public un4(wn4 wn4Var, Activity activity) {
        super(activity);
        this.d = wn4Var;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(gl.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(gl.M(2.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                int[] iArr = (int[]) obj;
                sb sbVar = (sb) this.c;
                wb5 wb5Var = (wb5) this.d;
                Matrix matrix = wb5Var.f;
                if (wb5Var.h > 0.0f && wb5Var.d != null) {
                    matrix.reset();
                    float width = getWidth() / wb5Var.c.getWidth();
                    matrix.postScale(width, width);
                    wb5Var.e.setLocalMatrix(matrix);
                    wb5Var.d.setAlpha((int) (wb5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), wb5Var.d);
                } else {
                    canvas2 = canvas;
                }
                if (sbVar.isAttachedToWindow() && sbVar.getAlpha() > 0.5f) {
                    sbVar.getLocationInWindow(iArr);
                } else {
                    wb5Var.dismiss();
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - sbVar.getScaleX()) * sbVar.getMeasuredWidth()), iArr[1] - ((1.0f - sbVar.getScaleY()) * sbVar.getMeasuredHeight()));
                if (((xb5) sbVar.b).a(canvas2, sbVar.getMeasuredWidth(), wb5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                return;
            case 2:
                super.dispatchDraw(canvas);
                int M = gl.M(48.0f);
                rf5 rf5Var = (rf5) this.d;
                int i = M + ((int) rf5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(rf5Var.getThemedColor(zsb.s8));
                RectF rectF = (RectF) this.c;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), rf5.e0(rf5Var).getMeasuredHeight() + i);
                rf5Var.m0(canvas, rectF, paint);
                return;
            case 3:
            default:
                super.dispatchDraw(canvas);
                return;
            case 4:
                g6c g6cVar = (g6c) this.d;
                gn gnVar = g6cVar.e;
                float i2 = gnVar.i();
                if (i2 > 0.0f) {
                    float S1 = gl.S1(0.6f, 1.0f, i2);
                    float max = Math.max(gl.M(16.66f), gnVar.c() + gl.M(10.0f));
                    RectF rectF2 = gl.P;
                    rectF2.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(S1, S1, rectF2.centerX(), rectF2.centerY());
                    rm rmVar = (rm) obj;
                    rmVar.setColor(rmVar.b.a(zsb.v0(g6cVar.J, rmVar.a), false));
                    rmVar.setColor(yn2.f(g6cVar.G, rmVar.getColor(), g6c.a(g6cVar)));
                    rmVar.setAlpha((int) (rmVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF2, gl.M(8.33f), gl.M(8.33f), rmVar);
                    gnVar.p(rectF2);
                    gnVar.C = (int) (i2 * 255.0f);
                    gnVar.u(zsb.v0(zsb.W8, (vsb) this.c));
                    gnVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 5:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((it4) this.c);
                return;
            case 6:
                super.onAttachedToWindow();
                if (((f39) this.c) != null) {
                    postDelayed((gpc) this.d, 200L);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 5:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((it4) this.c);
                }
                this.d = null;
                return;
            case 6:
                super.onDetachedFromWindow();
                gpc gpcVar = (gpc) this.d;
                removeCallbacks(gpcVar);
                gpcVar.run();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                int width = getWidth();
                float M = gl.M(10.0f);
                float M2 = (width - M) - gl.M(10.0f);
                float height = getHeight() - gl.M(8.0f);
                wn4 wn4Var = (wn4) this.d;
                float f = wn4Var.M;
                if (f != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f * M2) + M, height, (Paint) this.c);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * wn4Var.L) + M, height, (Paint) obj);
                return;
            case 1:
            case 2:
            case 4:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                super.onDraw(canvas);
                float f2 = ((qm0) obj).e;
                is3.b(canvas, (Drawable) this.c, 1.0f - f2);
                is3.b(canvas, (Drawable) this.d, f2);
                return;
            case 5:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((hd9) obj).iterator();
                    while (it.hasNext()) {
                        ((a15) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 6:
                g39 g39Var = (g39) obj;
                g39Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (g39Var.o < 1.0f || g39Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(gl.M(16.66f), ((g6c) this.d).e.d + gl.M(10.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(16.66f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                is3.d((Drawable) this.c, f, f2, 17);
                is3.d((Drawable) this.d, f, f2, 17);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 4:
                if (((g6c) this.d).e != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public un4(Activity activity) {
        super(activity);
        this.b = new qm0(320L, this, q53.h);
        this.c = activity.getResources().getDrawable(2131232509).mutate();
        this.d = activity.getResources().getDrawable(2131231511).mutate();
    }

    public un4(rf5 rf5Var, Context context) {
        super(context);
        this.d = rf5Var;
        this.c = new RectF();
        this.b = new Paint(1);
    }

    public un4(Context context) {
        super(context);
        this.b = new hd9(0, false);
        this.c = new it4(this, (byte) 1);
    }

    public un4(g6c g6cVar, Context context, vsb vsbVar) {
        super(context);
        this.d = g6cVar;
        this.c = vsbVar;
        this.b = new rm(this, vsbVar);
        g6cVar.e.setCallback(this);
    }

    public un4(Context context, f39 f39Var) {
        super(context);
        g39 g39Var = new g39();
        this.b = g39Var;
        this.d = new gpc(this, (byte) 15);
        if (g39Var.y != -16777216 || g39Var.z == null) {
            g39Var.y = -16777216;
            g39Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = f39Var;
    }

    public un4(wb5 wb5Var, LaunchActivity launchActivity, sb sbVar) {
        super(launchActivity);
        this.d = wb5Var;
        this.c = sbVar;
        this.b = new int[2];
    }
}
