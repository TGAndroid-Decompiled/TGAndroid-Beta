package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class gaf extends FrameLayout implements tue {
    private Path a;
    public final Paint b;
    public final gc c;
    public Boolean d;
    public final paf e;

    public gaf(paf pafVar, Context context) {
        super(context);
        this.e = pafVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new gc(this, (byte) 12);
        paint.setColor(ave.u0(ave.b5, pafVar.K0));
        ave.m(paint);
    }

    public final void a() {
        paf pafVar = this.e;
        if (pafVar.H != null) {
            float max = ((Math.max(pafVar.H.getHeight() + (pm.M(56.0f) + pm.m), pafVar.C0(true)) + getY()) - pafVar.H.getTop()) - pafVar.H.getHeight();
            if (Math.abs(pafVar.H.getTranslationY() - max) > 0.5f) {
                pafVar.H.setTranslationY(max);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int s;
        paf pafVar = this.e;
        boolean z2 = true;
        float C0 = pafVar.C0(true);
        float Y1 = pm.Y1(o3i.a(C0 / pm.O(24.0f), 0.0f, 1.0f), 0, pm.M(12.0f));
        pafVar.v1.setTranslationY(Math.max(pm.m, C0));
        if (C0 <= pm.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            this.d = Boolean.valueOf(z);
            Window window = pafVar.getWindow();
            if (z) {
                s = ave.u0(ave.b5, pafVar.K0);
            } else {
                s = ave.s(ave.u0(ave.m8, pafVar.K0), 855638016);
            }
            if (pm.B(s) <= 0.721f) {
                z2 = false;
            }
            pm.s3(window, z2);
        }
        a();
        this.a.rewind();
        RectF rectF = pm.P;
        rectF.set(0.0f, C0, getWidth(), getHeight() + Y1);
        this.a.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        paf pafVar = this.e;
        lte lteVar = pafVar.I1;
        ate ateVar = pafVar.H1;
        if (ateVar != null && lteVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + ateVar.w());
            }
            if (ateVar.w() && lteVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = lteVar.b(motionEvent);
            if (motionEvent.getAction() == 1) {
                Log.d("TA2", "checkOnTap=" + b);
            }
            if (b) {
                motionEvent.setAction(3);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.c);
        setTag(2131296353, new k00((byte) 17));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.c);
        setTag(2131296353, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        a();
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(ave.u0(ave.b5, this.e.K0));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
