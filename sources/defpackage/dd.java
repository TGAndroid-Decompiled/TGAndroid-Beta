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
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
import org.telegram.ui.Components.l;
import org.telegram.ui.LaunchActivity;
public final class dd extends View {
    public final byte a = 6;
    public Object b;
    public final Object c;
    public Object d;

    public dd(mu4 mu4Var, Activity activity) {
        super(activity);
        this.d = mu4Var;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(an.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(an.M(2.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                gra graVar = (gra) obj;
                ord.H1(this, ((rx1) this.d).q1, graVar);
                canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), graVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                return;
            case 2:
            case 3:
            case 6:
            default:
                super.dispatchDraw(canvas);
                return;
            case 4:
                int[] iArr = (int[]) obj;
                wb wbVar = (wb) this.b;
                cl5 cl5Var = (cl5) this.d;
                Matrix matrix = cl5Var.f;
                if (cl5Var.h > 0.0f && cl5Var.d != null) {
                    matrix.reset();
                    float width = getWidth() / cl5Var.c.getWidth();
                    matrix.postScale(width, width);
                    cl5Var.e.setLocalMatrix(matrix);
                    cl5Var.d.setAlpha((int) (cl5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), cl5Var.d);
                } else {
                    canvas2 = canvas;
                }
                if (wbVar.isAttachedToWindow() && wbVar.getAlpha() > 0.5f) {
                    wbVar.getLocationInWindow(iArr);
                } else {
                    cl5Var.dismiss();
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - wbVar.getScaleX()) * wbVar.getMeasuredWidth()), iArr[1] - ((1.0f - wbVar.getScaleY()) * wbVar.getMeasuredHeight()));
                if (((dl5) wbVar.b).a(canvas2, wbVar.getMeasuredWidth(), cl5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                return;
            case 5:
                super.dispatchDraw(canvas);
                int M = an.M(48.0f);
                vo5 vo5Var = (vo5) this.d;
                int i = M + ((int) vo5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(vo5Var.getThemedColor(ord.m8));
                RectF rectF2 = (RectF) this.b;
                rectF2.set(0.0f, 0.0f, getMeasuredWidth(), vo5.n0(vo5Var).getMeasuredHeight() + i);
                vo5Var.v0(canvas, rectF2, paint);
                return;
            case 7:
                h5e h5eVar = (h5e) this.d;
                hp hpVar = h5eVar.e;
                float i2 = hpVar.i();
                if (i2 > 0.0f) {
                    float V1 = an.V1(0.6f, 1.0f, i2);
                    float max = Math.max(an.M(16.66f), hpVar.c() + an.M(10.0f));
                    RectF rectF3 = an.P;
                    rectF3.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(V1, V1, rectF3.centerX(), rectF3.centerY());
                    ro roVar = (ro) obj;
                    roVar.setColor(roVar.b.a(ord.u0(h5eVar.M, roVar.a), false));
                    roVar.setColor(gr2.f(h5eVar.J, roVar.getColor(), h5e.a(h5eVar)));
                    roVar.setAlpha((int) (roVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, an.M(8.33f), an.M(8.33f), roVar);
                    hpVar.p(rectF3);
                    hpVar.C = (int) (i2 * 255.0f);
                    hpVar.u(ord.u0(ord.Q8, (krd) this.b));
                    hpVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 8:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((l05) this.b);
                return;
            case 9:
                super.onAttachedToWindow();
                if (((fg9) this.b) != null) {
                    postDelayed((mre) this.d, 200L);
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
            case 8:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((l05) this.b);
                }
                this.d = null;
                return;
            case 9:
                super.onDetachedFromWindow();
                mre mreVar = (mre) this.d;
                removeCallbacks(mreVar);
                mreVar.run();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        Canvas canvas2;
        byte b = this.a;
        float f = 1.0f;
        Object obj = this.c;
        switch (b) {
            case 0:
                RectF rectF = (RectF) this.b;
                Paint paint = (Paint) obj;
                paint.setColor(ord.q1((((((float) Math.sin(SystemClock.elapsedRealtime() / 220.0d)) * 0.5f) + 0.5f) * 0.05f) + 0.06f, ord.u0(ord.y8, ((fd) this.d).d)));
                if (qo6.a0) {
                    M = getWidth() - an.M(16.0f);
                } else {
                    M = an.M(16.0f);
                }
                float f2 = M;
                if (qo6.a0) {
                    f = -1.0f;
                }
                rectF.set(Math.min(f2, (an.M(110.0f) * f) + f2), an.M(11.0f), Math.max(f2, (an.M(110.0f) * f) + f2), an.M(23.0f));
                canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint);
                rectF.set(Math.min(f2, (an.M(170.0f) * f) + f2), an.M(32.0f), Math.max(f2, (f * an.M(170.0f)) + f2), an.M(42.0f));
                canvas.drawRoundRect(rectF, an.M(5.0f), an.M(5.0f), paint);
                invalidate();
                return;
            case 1:
            case 4:
            case 5:
            case 7:
            default:
                super.onDraw(canvas);
                return;
            case 2:
                int[] iArr = (int[]) this.b;
                int[] iArr2 = (int[]) obj;
                l lVar = (l) this.d;
                if (lVar.P != null && lVar.getVisibility() == 0) {
                    lVar.getLocationInWindow(iArr2);
                    getLocationInWindow(iArr);
                    lVar.P.d(canvas, iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                    return;
                }
                return;
            case 3:
                int width = getWidth();
                float M2 = an.M(10.0f);
                float M3 = (width - M2) - an.M(10.0f);
                float height = getHeight() - an.M(8.0f);
                mu4 mu4Var = (mu4) this.d;
                float f3 = mu4Var.N;
                if (f3 != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M2, height, (f3 * M3) + M2, height, (Paint) this.b);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M2, height, (M3 * mu4Var.M) + M2, height, (Paint) obj);
                return;
            case 6:
                super.onDraw(canvas);
                float f4 = ((bp0) obj).e;
                sx3.b(canvas, (Drawable) this.b, 1.0f - f4);
                sx3.b(canvas, (Drawable) this.d, f4);
                return;
            case 8:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((bq9) obj).iterator();
                    while (it.hasNext()) {
                        ((w95) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 9:
                gg9 gg9Var = (gg9) obj;
                gg9Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (gg9Var.o < 1.0f || gg9Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(an.M(16.66f), ((h5e) this.d).e.d + an.M(10.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(16.66f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 6:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                sx3.d((Drawable) this.b, f, f2, 17);
                sx3.d((Drawable) this.d, f, f2, 17);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 7:
                if (((h5e) this.d).e != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public dd(Activity activity) {
        super(activity);
        this.c = new bp0(320L, this, d93.h);
        this.b = activity.getResources().getDrawable(2131232521).mutate();
        this.d = activity.getResources().getDrawable(2131231514).mutate();
    }

    public dd(fd fdVar, Context context) {
        super(context);
        this.d = fdVar;
        this.c = new Paint(1);
        this.b = new RectF();
    }

    public dd(vo5 vo5Var, Context context) {
        super(context);
        this.d = vo5Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public dd(Context context) {
        super(context);
        this.c = new bq9(0, false);
        this.b = new l05(this, (byte) 1);
    }

    public dd(h5e h5eVar, Context context, krd krdVar) {
        super(context);
        this.d = h5eVar;
        this.b = krdVar;
        this.c = new ro(this, krdVar);
        h5eVar.e.setCallback(this);
    }

    public dd(l lVar, Context context) {
        super(context);
        this.d = lVar;
        this.c = new int[2];
        this.b = new int[2];
    }

    public dd(Context context, fg9 fg9Var) {
        super(context);
        gg9 gg9Var = new gg9();
        this.c = gg9Var;
        this.d = new mre(this, (byte) 12);
        if (gg9Var.y != -16777216 || gg9Var.z == null) {
            gg9Var.y = -16777216;
            gg9Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.b = fg9Var;
    }

    public dd(rx1 rx1Var, Context context) {
        super(context);
        this.d = rx1Var;
        this.b = new RectF();
        this.c = new gra(rx1Var.Na);
    }

    public dd(cl5 cl5Var, LaunchActivity launchActivity, wb wbVar) {
        super(launchActivity);
        this.d = cl5Var;
        this.b = wbVar;
        this.c = new int[2];
    }
}
