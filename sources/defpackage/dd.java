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

    public dd(su4 su4Var, Activity activity) {
        super(activity);
        this.d = su4Var;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(cn.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(cn.M(2.0f));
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
                ora oraVar = (ora) obj;
                l8c.H1(this, ((yx1) this.d).q1, oraVar);
                canvas.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), oraVar.b(1.0f, 1));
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
                ll5 ll5Var = (ll5) this.d;
                Matrix matrix = ll5Var.f;
                if (ll5Var.h > 0.0f && ll5Var.d != null) {
                    matrix.reset();
                    float width = getWidth() / ll5Var.c.getWidth();
                    matrix.postScale(width, width);
                    ll5Var.e.setLocalMatrix(matrix);
                    ll5Var.d.setAlpha((int) (ll5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ll5Var.d);
                } else {
                    canvas2 = canvas;
                }
                if (wbVar.isAttachedToWindow() && wbVar.getAlpha() > 0.5f) {
                    wbVar.getLocationInWindow(iArr);
                } else {
                    ll5Var.dismiss();
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - wbVar.getScaleX()) * wbVar.getMeasuredWidth()), iArr[1] - ((1.0f - wbVar.getScaleY()) * wbVar.getMeasuredHeight()));
                if (((ml5) wbVar.b).a(canvas2, wbVar.getMeasuredWidth(), ll5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                return;
            case 5:
                super.dispatchDraw(canvas);
                int M = cn.M(48.0f);
                ep5 ep5Var = (ep5) this.d;
                int i = M + ((int) ep5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(ep5Var.getThemedColor(l8c.m8));
                RectF rectF2 = (RectF) this.b;
                rectF2.set(0.0f, 0.0f, getMeasuredWidth(), ep5.m0(ep5Var).getMeasuredHeight() + i);
                ep5Var.u0(canvas, rectF2, paint);
                return;
            case 7:
                dmc dmcVar = (dmc) this.d;
                jp jpVar = dmcVar.e;
                float i2 = jpVar.i();
                if (i2 > 0.0f) {
                    float V1 = cn.V1(0.6f, 1.0f, i2);
                    float max = Math.max(cn.M(16.66f), jpVar.c() + cn.M(10.0f));
                    RectF rectF3 = cn.P;
                    rectF3.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(V1, V1, rectF3.centerX(), rectF3.centerY());
                    to toVar = (to) obj;
                    toVar.setColor(toVar.b.a(l8c.u0(dmcVar.M, toVar.a), false));
                    toVar.setColor(or2.f(dmcVar.J, toVar.getColor(), dmc.a(dmcVar)));
                    toVar.setAlpha((int) (toVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, cn.M(8.33f), cn.M(8.33f), toVar);
                    jpVar.p(rectF3);
                    jpVar.C = (int) (i2 * 255.0f);
                    jpVar.u(l8c.u0(l8c.Q8, (h8c) this.b));
                    jpVar.draw(canvas);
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
                viewTreeObserver.addOnDrawListener((r05) this.b);
                return;
            case 9:
                super.onAttachedToWindow();
                if (((kg9) this.b) != null) {
                    postDelayed((g8d) this.d, 200L);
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
                    ((ViewTreeObserver) this.d).removeOnDrawListener((r05) this.b);
                }
                this.d = null;
                return;
            case 9:
                super.onDetachedFromWindow();
                g8d g8dVar = (g8d) this.d;
                removeCallbacks(g8dVar);
                g8dVar.run();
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
                paint.setColor(l8c.q1((((((float) Math.sin(SystemClock.elapsedRealtime() / 220.0d)) * 0.5f) + 0.5f) * 0.05f) + 0.06f, l8c.u0(l8c.y8, ((fd) this.d).d)));
                if (xo6.a0) {
                    M = getWidth() - cn.M(16.0f);
                } else {
                    M = cn.M(16.0f);
                }
                float f2 = M;
                if (xo6.a0) {
                    f = -1.0f;
                }
                rectF.set(Math.min(f2, (cn.M(110.0f) * f) + f2), cn.M(11.0f), Math.max(f2, (cn.M(110.0f) * f) + f2), cn.M(23.0f));
                canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
                rectF.set(Math.min(f2, (cn.M(170.0f) * f) + f2), cn.M(32.0f), Math.max(f2, (f * cn.M(170.0f)) + f2), cn.M(42.0f));
                canvas.drawRoundRect(rectF, cn.M(5.0f), cn.M(5.0f), paint);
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
                float M2 = cn.M(10.0f);
                float M3 = (width - M2) - cn.M(10.0f);
                float height = getHeight() - cn.M(8.0f);
                su4 su4Var = (su4) this.d;
                float f3 = su4Var.N;
                if (f3 != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M2, height, (f3 * M3) + M2, height, (Paint) this.b);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M2, height, (M3 * su4Var.M) + M2, height, (Paint) obj);
                return;
            case 6:
                super.onDraw(canvas);
                float f4 = ((fp0) obj).e;
                yx3.b(canvas, (Drawable) this.b, 1.0f - f4);
                yx3.b(canvas, (Drawable) this.d, f4);
                return;
            case 8:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((hq9) obj).iterator();
                    while (it.hasNext()) {
                        ((ca5) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 9:
                lg9 lg9Var = (lg9) obj;
                lg9Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (lg9Var.o < 1.0f || lg9Var.l > 0) {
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(cn.M(16.66f), ((dmc) this.d).e.d + cn.M(10.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(16.66f), 1073741824));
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
                yx3.d((Drawable) this.b, f, f2, 17);
                yx3.d((Drawable) this.d, f, f2, 17);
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
                if (((dmc) this.d).e != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public dd(Activity activity) {
        super(activity);
        this.c = new fp0(320L, this, m93.h);
        this.b = activity.getResources().getDrawable(2131232521).mutate();
        this.d = activity.getResources().getDrawable(2131231514).mutate();
    }

    public dd(fd fdVar, Context context) {
        super(context);
        this.d = fdVar;
        this.c = new Paint(1);
        this.b = new RectF();
    }

    public dd(ep5 ep5Var, Context context) {
        super(context);
        this.d = ep5Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public dd(Context context) {
        super(context);
        this.c = new hq9(0, false);
        this.b = new r05(this, (byte) 1);
    }

    public dd(dmc dmcVar, Context context, h8c h8cVar) {
        super(context);
        this.d = dmcVar;
        this.b = h8cVar;
        this.c = new to(this, h8cVar);
        dmcVar.e.setCallback(this);
    }

    public dd(l lVar, Context context) {
        super(context);
        this.d = lVar;
        this.c = new int[2];
        this.b = new int[2];
    }

    public dd(Context context, kg9 kg9Var) {
        super(context);
        lg9 lg9Var = new lg9();
        this.c = lg9Var;
        this.d = new g8d(this, (byte) 11);
        if (lg9Var.y != -16777216 || lg9Var.z == null) {
            lg9Var.y = -16777216;
            lg9Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.b = kg9Var;
    }

    public dd(yx1 yx1Var, Context context) {
        super(context);
        this.d = yx1Var;
        this.b = new RectF();
        this.c = new ora(yx1Var.Ma);
    }

    public dd(ll5 ll5Var, LaunchActivity launchActivity, wb wbVar) {
        super(launchActivity);
        this.d = ll5Var;
        this.b = wbVar;
        this.c = new int[2];
    }
}
