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
public final class qbc extends FrameLayout implements bwb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final xbc d;

    public qbc(xbc xbcVar, Context context) {
        super(context);
        this.d = xbcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(jwb.w0(jwb.h5, xbcVar.H0));
        jwb.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v;
        xbc xbcVar = this.d;
        boolean z2 = true;
        float B0 = xbcVar.B0(true);
        float X1 = am.X1(i2f.a(B0 / am.O(24.0f), 0.0f, 1.0f), 0, am.M(12.0f));
        xbcVar.s1.setTranslationY(Math.max(am.m, B0));
        if (B0 <= am.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = xbcVar.getWindow();
            if (z) {
                v = jwb.w0(jwb.h5, xbcVar.H0);
            } else {
                v = jwb.v(jwb.w0(jwb.s8, xbcVar.H0), 855638016);
            }
            if (am.B(v) <= 0.721f) {
                z2 = false;
            }
            am.q3(window, z2);
        }
        FrameLayout frameLayout = xbcVar.E;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - xbcVar.E.getHeight());
        int i = am.m;
        frameLayout.setTranslationY(Math.max(xbcVar.E.getHeight() + am.M(56.0f) + i, B0) + translationY);
        this.a.rewind();
        RectF rectF = am.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + X1);
        this.a.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xbc xbcVar = this.d;
        wub wubVar = xbcVar.F1;
        lub lubVar = xbcVar.E1;
        if (lubVar != null && wubVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + lubVar.w());
            }
            if (lubVar.w() && wubVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = wubVar.b(motionEvent);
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
        setTag(2131296353, new yz((byte) 17));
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
        xbc xbcVar = this.d;
        FrameLayout frameLayout = xbcVar.E;
        frameLayout.setTranslationY(Math.max(xbcVar.E.getHeight() + am.M(56.0f) + am.m, xbcVar.B0(true)) + ((-frameLayout.getTop()) - xbcVar.E.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(jwb.w0(jwb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
