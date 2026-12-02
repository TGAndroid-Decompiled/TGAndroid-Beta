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
public final class oo4 extends View {
    public final byte a = 3;
    public final Object b;
    public Object c;
    public Object d;

    public oo4(qo4 qo4Var, Activity activity) {
        super(activity);
        this.d = qo4Var;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(ol.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(ol.M(2.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                int[] iArr = (int[]) obj;
                tb tbVar = (tb) this.c;
                qc5 qc5Var = (qc5) this.d;
                Matrix matrix = qc5Var.f;
                if (qc5Var.h > 0.0f && qc5Var.d != null) {
                    matrix.reset();
                    float width = getWidth() / qc5Var.c.getWidth();
                    matrix.postScale(width, width);
                    qc5Var.e.setLocalMatrix(matrix);
                    qc5Var.d.setAlpha((int) (qc5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), qc5Var.d);
                } else {
                    canvas2 = canvas;
                }
                if (tbVar.isAttachedToWindow() && tbVar.getAlpha() > 0.5f) {
                    tbVar.getLocationInWindow(iArr);
                } else {
                    qc5Var.dismiss();
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - tbVar.getScaleX()) * tbVar.getMeasuredWidth()), iArr[1] - ((1.0f - tbVar.getScaleY()) * tbVar.getMeasuredHeight()));
                if (((sc5) tbVar.b).a(canvas2, tbVar.getMeasuredWidth(), qc5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                return;
            case 2:
                super.dispatchDraw(canvas);
                int M = ol.M(48.0f);
                mg5 mg5Var = (mg5) this.d;
                int i = M + ((int) mg5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(mg5Var.getThemedColor(xtb.s8));
                RectF rectF = (RectF) this.c;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), mg5.f0(mg5Var).getMeasuredHeight() + i);
                mg5Var.n0(canvas, rectF, paint);
                return;
            case 3:
            default:
                super.dispatchDraw(canvas);
                return;
            case 4:
                e7c e7cVar = (e7c) this.d;
                tn tnVar = e7cVar.e;
                float i2 = tnVar.i();
                if (i2 > 0.0f) {
                    float S1 = ol.S1(0.6f, 1.0f, i2);
                    float max = Math.max(ol.M(16.66f), tnVar.c() + ol.M(10.0f));
                    RectF rectF2 = ol.P;
                    rectF2.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(S1, S1, rectF2.centerX(), rectF2.centerY());
                    en enVar = (en) obj;
                    enVar.setColor(enVar.b.a(xtb.v0(e7cVar.J, enVar.a), false));
                    enVar.setColor(lo2.f(e7cVar.G, enVar.getColor(), e7c.a(e7cVar)));
                    enVar.setAlpha((int) (enVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF2, ol.M(8.33f), ol.M(8.33f), enVar);
                    tnVar.p(rectF2);
                    tnVar.C = (int) (i2 * 255.0f);
                    tnVar.u(xtb.v0(xtb.W8, (stb) this.c));
                    tnVar.draw(canvas);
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
                viewTreeObserver.addOnDrawListener((cu4) this.c);
                return;
            case 6:
                super.onAttachedToWindow();
                if (((a49) this.c) != null) {
                    postDelayed((iqc) this.d, 200L);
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
                    ((ViewTreeObserver) this.d).removeOnDrawListener((cu4) this.c);
                }
                this.d = null;
                return;
            case 6:
                super.onDetachedFromWindow();
                iqc iqcVar = (iqc) this.d;
                removeCallbacks(iqcVar);
                iqcVar.run();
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
                float M = ol.M(10.0f);
                float M2 = (width - M) - ol.M(10.0f);
                float height = getHeight() - ol.M(8.0f);
                qo4 qo4Var = (qo4) this.d;
                float f = qo4Var.M;
                if (f != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f * M2) + M, height, (Paint) this.c);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * qo4Var.L) + M, height, (Paint) obj);
                return;
            case 1:
            case 2:
            case 4:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                super.onDraw(canvas);
                float f2 = ((cn0) obj).e;
                ct3.b(canvas, (Drawable) this.c, 1.0f - f2);
                ct3.b(canvas, (Drawable) this.d, f2);
                return;
            case 5:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((be9) obj).iterator();
                    while (it.hasNext()) {
                        ((v15) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 6:
                b49 b49Var = (b49) obj;
                b49Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (b49Var.o < 1.0f || b49Var.l > 0) {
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(ol.M(16.66f), ((e7c) this.d).e.d + ol.M(10.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(16.66f), 1073741824));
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
                ct3.d((Drawable) this.c, f, f2, 17);
                ct3.d((Drawable) this.d, f, f2, 17);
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
                if (((e7c) this.d).e != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public oo4(Activity activity) {
        super(activity);
        this.b = new cn0(320L, this, j63.h);
        this.c = activity.getResources().getDrawable(2131232510).mutate();
        this.d = activity.getResources().getDrawable(2131231511).mutate();
    }

    public oo4(mg5 mg5Var, Context context) {
        super(context);
        this.d = mg5Var;
        this.c = new RectF();
        this.b = new Paint(1);
    }

    public oo4(Context context) {
        super(context);
        this.b = new be9(0, false);
        this.c = new cu4(this, (byte) 1);
    }

    public oo4(e7c e7cVar, Context context, stb stbVar) {
        super(context);
        this.d = e7cVar;
        this.c = stbVar;
        this.b = new en(this, stbVar);
        e7cVar.e.setCallback(this);
    }

    public oo4(Context context, a49 a49Var) {
        super(context);
        b49 b49Var = new b49();
        this.b = b49Var;
        this.d = new iqc(this, (byte) 14);
        if (b49Var.y != -16777216 || b49Var.z == null) {
            b49Var.y = -16777216;
            b49Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = a49Var;
    }

    public oo4(qc5 qc5Var, LaunchActivity launchActivity, tb tbVar) {
        super(launchActivity);
        this.d = qc5Var;
        this.c = tbVar;
        this.b = new int[2];
    }
}
