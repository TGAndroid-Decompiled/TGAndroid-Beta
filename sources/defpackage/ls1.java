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
public final class ls1 extends View {
    public final byte a = 4;
    public final Object b;
    public Object c;
    public Object d;

    public ls1(tp4 tp4Var, Activity activity) {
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
                int measuredWidth = getMeasuredWidth();
                gw1 gw1Var = (gw1) this.d;
                int backgroundSizeY = gw1Var.m1.getBackgroundSizeY();
                float x = getX();
                float j7 = gw1Var.j7(getY());
                xha xhaVar = (xha) this.c;
                xhaVar.c(measuredWidth, backgroundSizeY, x, j7);
                canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), xhaVar.b(1.0f, 1));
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
                hf5 hf5Var = (hf5) this.d;
                Matrix matrix = hf5Var.f;
                if (hf5Var.h > 0.0f && hf5Var.d != null) {
                    matrix.reset();
                    float width = getWidth() / hf5Var.c.getWidth();
                    matrix.postScale(width, width);
                    hf5Var.e.setLocalMatrix(matrix);
                    hf5Var.d.setAlpha((int) (hf5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), hf5Var.d);
                } else {
                    canvas2 = canvas;
                }
                if (wbVar.isAttachedToWindow() && wbVar.getAlpha() > 0.5f) {
                    wbVar.getLocationInWindow(iArr);
                } else {
                    hf5Var.dismiss();
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - wbVar.getScaleX()) * wbVar.getMeasuredWidth()), iArr[1] - ((1.0f - wbVar.getScaleY()) * wbVar.getMeasuredHeight()));
                if (((if5) wbVar.b).a(canvas2, wbVar.getMeasuredWidth(), hf5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                return;
            case 3:
                super.dispatchDraw(canvas);
                int M = bm.M(48.0f);
                bj5 bj5Var = (bj5) this.d;
                int i = M + ((int) bj5Var.b.f);
                Paint paint = (Paint) this.c;
                paint.setColor(bj5Var.getThemedColor(cyb.m8));
                RectF rectF2 = (RectF) obj;
                rectF2.set(0.0f, 0.0f, getMeasuredWidth(), bj5.g0(bj5Var).getMeasuredHeight() + i);
                bj5Var.o0(canvas, rectF2, paint);
                return;
            case 5:
                mbc mbcVar = (mbc) this.d;
                io ioVar = mbcVar.e;
                float i2 = ioVar.i();
                if (i2 > 0.0f) {
                    float U1 = bm.U1(0.6f, 1.0f, i2);
                    float max = Math.max(bm.M(16.66f), ioVar.c() + bm.M(10.0f));
                    RectF rectF3 = bm.P;
                    rectF3.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(U1, U1, rectF3.centerX(), rectF3.centerY());
                    rn rnVar = (rn) obj;
                    rnVar.setColor(rnVar.b.a(cyb.u0(mbcVar.J, rnVar.a), false));
                    rnVar.setColor(hp2.f(mbcVar.G, rnVar.getColor(), mbc.a(mbcVar)));
                    rnVar.setAlpha((int) (rnVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, bm.M(8.33f), bm.M(8.33f), rnVar);
                    ioVar.p(rectF3);
                    ioVar.C = (int) (i2 * 255.0f);
                    ioVar.u(cyb.u0(cyb.Q8, (yxb) this.c));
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
                viewTreeObserver.addOnDrawListener((iv4) this.c);
                return;
            case 7:
                super.onAttachedToWindow();
                if (((u79) this.c) != null) {
                    postDelayed((roc) this.d, 200L);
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
                    ((ViewTreeObserver) this.d).removeOnDrawListener((iv4) this.c);
                }
                this.d = null;
                return;
            case 7:
                super.onDetachedFromWindow();
                roc rocVar = (roc) this.d;
                removeCallbacks(rocVar);
                rocVar.run();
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
                float f2 = ((on0) obj).e;
                au3.b(canvas, (Drawable) this.c, 1.0f - f2);
                au3.b(canvas, (Drawable) this.d, f2);
                return;
            case 6:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((qh9) obj).iterator();
                    while (it.hasNext()) {
                        ((d45) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 7:
                v79 v79Var = (v79) obj;
                v79Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (v79Var.o < 1.0f || v79Var.l > 0) {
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(bm.M(16.66f), ((mbc) this.d).e.d + bm.M(10.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(16.66f), 1073741824));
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
                au3.d((Drawable) this.c, f, f2, 17);
                au3.d((Drawable) this.d, f, f2, 17);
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
                if (((mbc) this.d).e != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public ls1(Activity activity) {
        super(activity);
        this.b = new on0(320L, this, f73.h);
        this.c = activity.getResources().getDrawable(2131232516).mutate();
        this.d = activity.getResources().getDrawable(2131231511).mutate();
    }

    public ls1(bj5 bj5Var, Context context) {
        super(context);
        this.d = bj5Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public ls1(Context context) {
        super(context);
        this.b = new qh9(0, false);
        this.c = new iv4(this, (byte) 1);
    }

    public ls1(mbc mbcVar, Context context, yxb yxbVar) {
        super(context);
        this.d = mbcVar;
        this.c = yxbVar;
        this.b = new rn(this, yxbVar);
        mbcVar.e.setCallback(this);
    }

    public ls1(Context context, u79 u79Var) {
        super(context);
        v79 v79Var = new v79();
        this.b = v79Var;
        this.d = new roc(this, (byte) 27);
        if (v79Var.y != -16777216 || v79Var.z == null) {
            v79Var.y = -16777216;
            v79Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = u79Var;
    }

    public ls1(gw1 gw1Var, Context context) {
        super(context);
        this.d = gw1Var;
        this.b = new RectF();
        this.c = new xha(gw1Var.Ga);
    }

    public ls1(hf5 hf5Var, LaunchActivity launchActivity, wb wbVar) {
        super(launchActivity);
        this.d = hf5Var;
        this.c = wbVar;
        this.b = new int[2];
    }
}
