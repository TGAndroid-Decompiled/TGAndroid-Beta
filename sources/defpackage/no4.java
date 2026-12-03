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
public final class no4 extends View {
    public final byte a = 3;
    public final Object b;
    public Object c;
    public Object d;

    public no4(po4 po4Var, Activity activity) {
        super(activity);
        this.d = po4Var;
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
                pc5 pc5Var = (pc5) this.d;
                Matrix matrix = pc5Var.f;
                if (pc5Var.h > 0.0f && pc5Var.d != null) {
                    matrix.reset();
                    float width = getWidth() / pc5Var.c.getWidth();
                    matrix.postScale(width, width);
                    pc5Var.e.setLocalMatrix(matrix);
                    pc5Var.d.setAlpha((int) (pc5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), pc5Var.d);
                } else {
                    canvas2 = canvas;
                }
                if (tbVar.isAttachedToWindow() && tbVar.getAlpha() > 0.5f) {
                    tbVar.getLocationInWindow(iArr);
                } else {
                    pc5Var.dismiss();
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - tbVar.getScaleX()) * tbVar.getMeasuredWidth()), iArr[1] - ((1.0f - tbVar.getScaleY()) * tbVar.getMeasuredHeight()));
                if (((rc5) tbVar.b).a(canvas2, tbVar.getMeasuredWidth(), pc5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                return;
            case 2:
                super.dispatchDraw(canvas);
                int M = ol.M(48.0f);
                lg5 lg5Var = (lg5) this.d;
                int i = M + ((int) lg5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(lg5Var.getThemedColor(wtb.s8));
                RectF rectF = (RectF) this.c;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), lg5.f0(lg5Var).getMeasuredHeight() + i);
                lg5Var.n0(canvas, rectF, paint);
                return;
            case 3:
            default:
                super.dispatchDraw(canvas);
                return;
            case 4:
                d7c d7cVar = (d7c) this.d;
                tn tnVar = d7cVar.e;
                float i2 = tnVar.i();
                if (i2 > 0.0f) {
                    float S1 = ol.S1(0.6f, 1.0f, i2);
                    float max = Math.max(ol.M(16.66f), tnVar.c() + ol.M(10.0f));
                    RectF rectF2 = ol.P;
                    rectF2.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(S1, S1, rectF2.centerX(), rectF2.centerY());
                    en enVar = (en) obj;
                    enVar.setColor(enVar.b.a(wtb.v0(d7cVar.J, enVar.a), false));
                    enVar.setColor(lo2.f(d7cVar.G, enVar.getColor(), d7c.a(d7cVar)));
                    enVar.setAlpha((int) (enVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF2, ol.M(8.33f), ol.M(8.33f), enVar);
                    tnVar.p(rectF2);
                    tnVar.C = (int) (i2 * 255.0f);
                    tnVar.u(wtb.v0(wtb.W8, (rtb) this.c));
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
                viewTreeObserver.addOnDrawListener((bu4) this.c);
                return;
            case 6:
                super.onAttachedToWindow();
                if (((z39) this.c) != null) {
                    postDelayed((hqc) this.d, 200L);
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
                    ((ViewTreeObserver) this.d).removeOnDrawListener((bu4) this.c);
                }
                this.d = null;
                return;
            case 6:
                super.onDetachedFromWindow();
                hqc hqcVar = (hqc) this.d;
                removeCallbacks(hqcVar);
                hqcVar.run();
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
                po4 po4Var = (po4) this.d;
                float f = po4Var.M;
                if (f != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f * M2) + M, height, (Paint) this.c);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * po4Var.L) + M, height, (Paint) obj);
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
                    Iterator it = ((ae9) obj).iterator();
                    while (it.hasNext()) {
                        ((u15) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 6:
                a49 a49Var = (a49) obj;
                a49Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (a49Var.o < 1.0f || a49Var.l > 0) {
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(ol.M(16.66f), ((d7c) this.d).e.d + ol.M(10.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(16.66f), 1073741824));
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
                if (((d7c) this.d).e != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public no4(Activity activity) {
        super(activity);
        this.b = new cn0(320L, this, j63.h);
        this.c = activity.getResources().getDrawable(2131232510).mutate();
        this.d = activity.getResources().getDrawable(2131231511).mutate();
    }

    public no4(lg5 lg5Var, Context context) {
        super(context);
        this.d = lg5Var;
        this.c = new RectF();
        this.b = new Paint(1);
    }

    public no4(Context context) {
        super(context);
        this.b = new ae9(0, false);
        this.c = new bu4(this, (byte) 1);
    }

    public no4(d7c d7cVar, Context context, rtb rtbVar) {
        super(context);
        this.d = d7cVar;
        this.c = rtbVar;
        this.b = new en(this, rtbVar);
        d7cVar.e.setCallback(this);
    }

    public no4(Context context, z39 z39Var) {
        super(context);
        a49 a49Var = new a49();
        this.b = a49Var;
        this.d = new hqc(this, (byte) 14);
        if (a49Var.y != -16777216 || a49Var.z == null) {
            a49Var.y = -16777216;
            a49Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = z39Var;
    }

    public no4(pc5 pc5Var, LaunchActivity launchActivity, tb tbVar) {
        super(launchActivity);
        this.d = pc5Var;
        this.c = tbVar;
        this.b = new int[2];
    }
}
