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
public final class es1 extends View {
    public final byte a = 4;
    public final Object b;
    public Object c;
    public Object d;

    public es1(tp4 tp4Var, Activity activity) {
        super(activity);
        this.d = tp4Var;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(bm.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(bm.M(2.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                RectF rectF = (RectF) obj;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                nu1 nu1Var = ((zv1) this.d).n1;
                wja wjaVar = (wja) this.c;
                p0c.G1(this, nu1Var, wjaVar);
                canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), wjaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                return;
            case 1:
            case 4:
            default:
                super.dispatchDraw(canvas);
                return;
            case 2:
                int[] iArr = (int[]) obj;
                wb wbVar = (wb) this.c;
                wf5 wf5Var = (wf5) this.d;
                Matrix matrix = wf5Var.f;
                if (wf5Var.h > 0.0f && wf5Var.d != null) {
                    matrix.reset();
                    float width = getWidth() / wf5Var.c.getWidth();
                    matrix.postScale(width, width);
                    wf5Var.e.setLocalMatrix(matrix);
                    wf5Var.d.setAlpha((int) (wf5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), wf5Var.d);
                } else {
                    canvas2 = canvas;
                }
                if (wbVar.isAttachedToWindow() && wbVar.getAlpha() > 0.5f) {
                    wbVar.getLocationInWindow(iArr);
                } else {
                    wf5Var.dismiss();
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - wbVar.getScaleX()) * wbVar.getMeasuredWidth()), iArr[1] - ((1.0f - wbVar.getScaleY()) * wbVar.getMeasuredHeight()));
                if (((xf5) wbVar.b).a(canvas2, wbVar.getMeasuredWidth(), wf5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                return;
            case 3:
                super.dispatchDraw(canvas);
                int M = bm.M(48.0f);
                pj5 pj5Var = (pj5) this.d;
                int i = M + ((int) pj5Var.b.f);
                Paint paint = (Paint) this.c;
                paint.setColor(pj5Var.getThemedColor(p0c.m8));
                RectF rectF2 = (RectF) obj;
                rectF2.set(0.0f, 0.0f, getMeasuredWidth(), pj5.f0(pj5Var).getMeasuredHeight() + i);
                pj5Var.n0(canvas, rectF2, paint);
                return;
            case 5:
                fec fecVar = (fec) this.d;
                io ioVar = fecVar.e;
                float i2 = ioVar.i();
                if (i2 > 0.0f) {
                    float V1 = bm.V1(0.6f, 1.0f, i2);
                    float max = Math.max(bm.M(16.66f), ioVar.c() + bm.M(10.0f));
                    RectF rectF3 = bm.P;
                    rectF3.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(V1, V1, rectF3.centerX(), rectF3.centerY());
                    rn rnVar = (rn) obj;
                    rnVar.setColor(rnVar.b.a(p0c.u0(fecVar.J, rnVar.a), false));
                    rnVar.setColor(fp2.f(fecVar.G, rnVar.getColor(), fec.a(fecVar)));
                    rnVar.setAlpha((int) (rnVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, bm.M(8.33f), bm.M(8.33f), rnVar);
                    ioVar.p(rectF3);
                    ioVar.C = (int) (i2 * 255.0f);
                    ioVar.u(p0c.u0(p0c.Q8, (k0c) this.c));
                    ioVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 6:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((qv4) this.c);
                return;
            case 7:
                super.onAttachedToWindow();
                if (((s99) this.c) != null) {
                    postDelayed((hsc) this.d, 200L);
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
            case 6:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((qv4) this.c);
                }
                this.d = null;
                return;
            case 7:
                super.onDetachedFromWindow();
                hsc hscVar = (hsc) this.d;
                removeCallbacks(hscVar);
                hscVar.run();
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
            case 1:
                int width = getWidth();
                float M = bm.M(10.0f);
                float M2 = (width - M) - bm.M(10.0f);
                float height = getHeight() - bm.M(8.0f);
                tp4 tp4Var = (tp4) this.d;
                float f = tp4Var.M;
                if (f != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f * M2) + M, height, (Paint) this.c);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * tp4Var.L) + M, height, (Paint) obj);
                return;
            case 2:
            case 3:
            case 5:
            default:
                super.onDraw(canvas);
                return;
            case 4:
                super.onDraw(canvas);
                float f2 = ((mn0) obj).e;
                eu3.b(canvas, (Drawable) this.c, 1.0f - f2);
                eu3.b(canvas, (Drawable) this.d, f2);
                return;
            case 6:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((oj9) obj).iterator();
                    while (it.hasNext()) {
                        ((p45) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 7:
                t99 t99Var = (t99) obj;
                t99Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (t99Var.o < 1.0f || t99Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(bm.M(16.66f), ((fec) this.d).e.d + bm.M(10.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(16.66f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                eu3.d((Drawable) this.c, f, f2, 17);
                eu3.d((Drawable) this.d, f, f2, 17);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 5:
                if (((fec) this.d).e != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public es1(Activity activity) {
        super(activity);
        this.b = new mn0(320L, this, a73.h);
        this.c = activity.getResources().getDrawable(2131232520).mutate();
        this.d = activity.getResources().getDrawable(2131231513).mutate();
    }

    public es1(pj5 pj5Var, Context context) {
        super(context);
        this.d = pj5Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public es1(Context context) {
        super(context);
        this.b = new oj9(0, false);
        this.c = new qv4(this, (byte) 1);
    }

    public es1(fec fecVar, Context context, k0c k0cVar) {
        super(context);
        this.d = fecVar;
        this.c = k0cVar;
        this.b = new rn(this, k0cVar);
        fecVar.e.setCallback(this);
    }

    public es1(Context context, s99 s99Var) {
        super(context);
        t99 t99Var = new t99();
        this.b = t99Var;
        this.d = new hsc(this, (byte) 27);
        if (t99Var.y != -16777216 || t99Var.z == null) {
            t99Var.y = -16777216;
            t99Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = s99Var;
    }

    public es1(zv1 zv1Var, Context context) {
        super(context);
        this.d = zv1Var;
        this.b = new RectF();
        this.c = new wja(zv1Var.Ia);
    }

    public es1(wf5 wf5Var, LaunchActivity launchActivity, wb wbVar) {
        super(launchActivity);
        this.d = wf5Var;
        this.c = wbVar;
        this.b = new int[2];
    }
}
