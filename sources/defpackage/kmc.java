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
public final class kmc extends FrameLayout implements c6c {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final rmc d;

    public kmc(rmc rmcVar, Context context) {
        super(context);
        this.d = rmcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(j6c.u0(j6c.b5, rmcVar.K0));
        j6c.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int s;
        rmc rmcVar = this.d;
        boolean z2 = true;
        float B0 = rmcVar.B0(true);
        float X1 = cm.X1(dff.a(B0 / cm.O(24.0f), 0.0f, 1.0f), 0, cm.M(12.0f));
        rmcVar.v1.setTranslationY(Math.max(cm.m, B0));
        if (B0 <= cm.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = rmcVar.getWindow();
            if (z) {
                s = j6c.u0(j6c.b5, rmcVar.K0);
            } else {
                s = j6c.s(j6c.u0(j6c.m8, rmcVar.K0), 855638016);
            }
            if (cm.B(s) <= 0.721f) {
                z2 = false;
            }
            cm.q3(window, z2);
        }
        FrameLayout frameLayout = rmcVar.H;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - rmcVar.H.getHeight());
        int i = cm.m;
        frameLayout.setTranslationY(Math.max(rmcVar.H.getHeight() + cm.M(56.0f) + i, B0) + translationY);
        this.a.rewind();
        RectF rectF = cm.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + X1);
        this.a.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        rmc rmcVar = this.d;
        v4c v4cVar = rmcVar.I1;
        k4c k4cVar = rmcVar.H1;
        if (k4cVar != null && v4cVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + k4cVar.w());
            }
            if (k4cVar.w() && v4cVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = v4cVar.b(motionEvent);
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
        setTag(2131296353, new f00((byte) 17));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        rmc rmcVar = this.d;
        FrameLayout frameLayout = rmcVar.H;
        frameLayout.setTranslationY(Math.max(rmcVar.H.getHeight() + cm.M(56.0f) + cm.m, rmcVar.B0(true)) + ((-frameLayout.getTop()) - rmcVar.H.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(j6c.u0(j6c.b5, this.d.K0));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
