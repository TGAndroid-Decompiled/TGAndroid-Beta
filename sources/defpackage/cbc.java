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
public final class cbc extends FrameLayout implements kvb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final jbc d;

    public cbc(jbc jbcVar, Context context) {
        super(context);
        this.d = jbcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(svb.w0(svb.h5, jbcVar.H0));
        svb.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v;
        jbc jbcVar = this.d;
        boolean z2 = true;
        float B0 = jbcVar.B0(true);
        float W1 = ul.W1(t1f.a(B0 / ul.O(24.0f), 0.0f, 1.0f), 0, ul.M(12.0f));
        jbcVar.s1.setTranslationY(Math.max(ul.m, B0));
        if (B0 <= ul.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = jbcVar.getWindow();
            if (z) {
                v = svb.w0(svb.h5, jbcVar.H0);
            } else {
                v = svb.v(svb.w0(svb.s8, jbcVar.H0), 855638016);
            }
            if (ul.B(v) <= 0.721f) {
                z2 = false;
            }
            ul.p3(window, z2);
        }
        FrameLayout frameLayout = jbcVar.E;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - jbcVar.E.getHeight());
        int i = ul.m;
        frameLayout.setTranslationY(Math.max(jbcVar.E.getHeight() + ul.M(56.0f) + i, B0) + translationY);
        this.a.rewind();
        RectF rectF = ul.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + W1);
        this.a.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        jbc jbcVar = this.d;
        eub eubVar = jbcVar.F1;
        ttb ttbVar = jbcVar.E1;
        if (ttbVar != null && eubVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + ttbVar.w());
            }
            if (ttbVar.w() && eubVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = eubVar.b(motionEvent);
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
        setTag(2131296353, new tz((byte) 17));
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
        jbc jbcVar = this.d;
        FrameLayout frameLayout = jbcVar.E;
        frameLayout.setTranslationY(Math.max(jbcVar.E.getHeight() + ul.M(56.0f) + ul.m, jbcVar.B0(true)) + ((-frameLayout.getTop()) - jbcVar.E.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(svb.w0(svb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
