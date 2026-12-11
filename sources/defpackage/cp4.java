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
public final class cp4 extends View {
    public final byte a = 3;
    public final Object b;
    public Object c;
    public Object d;

    public cp4(ep4 ep4Var, Activity activity) {
        super(activity);
        this.d = ep4Var;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(am.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(am.M(2.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                int[] iArr = (int[]) obj;
                vb vbVar = (vb) this.c;
                ke5 ke5Var = (ke5) this.d;
                Matrix matrix = ke5Var.f;
                if (ke5Var.h > 0.0f && ke5Var.d != null) {
                    matrix.reset();
                    float width = getWidth() / ke5Var.c.getWidth();
                    matrix.postScale(width, width);
                    ke5Var.e.setLocalMatrix(matrix);
                    ke5Var.d.setAlpha((int) (ke5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ke5Var.d);
                } else {
                    canvas2 = canvas;
                }
                if (vbVar.isAttachedToWindow() && vbVar.getAlpha() > 0.5f) {
                    vbVar.getLocationInWindow(iArr);
                } else {
                    ke5Var.dismiss();
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - vbVar.getScaleX()) * vbVar.getMeasuredWidth()), iArr[1] - ((1.0f - vbVar.getScaleY()) * vbVar.getMeasuredHeight()));
                if (((le5) vbVar.b).a(canvas2, vbVar.getMeasuredWidth(), ke5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                return;
            case 2:
                super.dispatchDraw(canvas);
                int M = am.M(48.0f);
                ei5 ei5Var = (ei5) this.d;
                int i = M + ((int) ei5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(ei5Var.getThemedColor(jwb.s8));
                RectF rectF = (RectF) this.c;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), ei5.g0(ei5Var).getMeasuredHeight() + i);
                ei5Var.o0(canvas, rectF, paint);
                return;
            case 3:
            default:
                super.dispatchDraw(canvas);
                return;
            case 4:
                m9c m9cVar = (m9c) this.d;
                ho hoVar = m9cVar.e;
                float i2 = hoVar.i();
                if (i2 > 0.0f) {
                    float U1 = am.U1(0.6f, 1.0f, i2);
                    float max = Math.max(am.M(16.66f), hoVar.c() + am.M(10.0f));
                    RectF rectF2 = am.P;
                    rectF2.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(U1, U1, rectF2.centerX(), rectF2.centerY());
                    qn qnVar = (qn) obj;
                    qnVar.setColor(qnVar.b.a(jwb.w0(m9cVar.J, qnVar.a), false));
                    qnVar.setColor(vo2.f(m9cVar.G, qnVar.getColor(), m9c.a(m9cVar)));
                    qnVar.setAlpha((int) (qnVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF2, am.M(8.33f), am.M(8.33f), qnVar);
                    hoVar.p(rectF2);
                    hoVar.C = (int) (i2 * 255.0f);
                    hoVar.u(jwb.w0(jwb.W8, (ewb) this.c));
                    hoVar.draw(canvas);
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
                viewTreeObserver.addOnDrawListener((su4) this.c);
                return;
            case 6:
                super.onAttachedToWindow();
                if (((q69) this.c) != null) {
                    postDelayed((jnc) this.d, 200L);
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
                    ((ViewTreeObserver) this.d).removeOnDrawListener((su4) this.c);
                }
                this.d = null;
                return;
            case 6:
                super.onDetachedFromWindow();
                jnc jncVar = (jnc) this.d;
                removeCallbacks(jncVar);
                jncVar.run();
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
                float M = am.M(10.0f);
                float M2 = (width - M) - am.M(10.0f);
                float height = getHeight() - am.M(8.0f);
                ep4 ep4Var = (ep4) this.d;
                float f = ep4Var.M;
                if (f != 0.0f) {
                    canvas2 = canvas;
                    canvas2.drawLine(M, height, (f * M2) + M, height, (Paint) this.c);
                } else {
                    canvas2 = canvas;
                }
                canvas2.drawLine(M, height, (M2 * ep4Var.L) + M, height, (Paint) obj);
                return;
            case 1:
            case 2:
            case 4:
            default:
                super.onDraw(canvas);
                return;
            case 3:
                super.onDraw(canvas);
                float f2 = ((on0) obj).e;
                kt3.b(canvas, (Drawable) this.c, 1.0f - f2);
                kt3.b(canvas, (Drawable) this.d, f2);
                return;
            case 5:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((lg9) obj).iterator();
                    while (it.hasNext()) {
                        ((p35) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 6:
                r69 r69Var = (r69) obj;
                r69Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (r69Var.o < 1.0f || r69Var.l > 0) {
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(am.M(16.66f), ((m9c) this.d).e.d + am.M(10.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(16.66f), 1073741824));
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
                kt3.d((Drawable) this.c, f, f2, 17);
                kt3.d((Drawable) this.d, f, f2, 17);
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
                if (((m9c) this.d).e != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public cp4(Activity activity) {
        super(activity);
        this.b = new on0(320L, this, r63.h);
        this.c = activity.getResources().getDrawable(2131232516).mutate();
        this.d = activity.getResources().getDrawable(2131231511).mutate();
    }

    public cp4(ei5 ei5Var, Context context) {
        super(context);
        this.d = ei5Var;
        this.c = new RectF();
        this.b = new Paint(1);
    }

    public cp4(Context context) {
        super(context);
        this.b = new lg9(0, false);
        this.c = new su4(this, (byte) 1);
    }

    public cp4(m9c m9cVar, Context context, ewb ewbVar) {
        super(context);
        this.d = m9cVar;
        this.c = ewbVar;
        this.b = new qn(this, ewbVar);
        m9cVar.e.setCallback(this);
    }

    public cp4(Context context, q69 q69Var) {
        super(context);
        r69 r69Var = new r69();
        this.b = r69Var;
        this.d = new jnc(this, (byte) 24);
        if (r69Var.y != -16777216 || r69Var.z == null) {
            r69Var.y = -16777216;
            r69Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.c = q69Var;
    }

    public cp4(ke5 ke5Var, LaunchActivity launchActivity, vb vbVar) {
        super(launchActivity);
        this.d = ke5Var;
        this.c = vbVar;
        this.b = new int[2];
    }
}
