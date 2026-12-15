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
public final class sdc extends FrameLayout implements xxb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final zdc d;

    public sdc(zdc zdcVar, Context context) {
        super(context);
        this.d = zdcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(eyb.u0(eyb.b5, zdcVar.H0));
        eyb.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int s;
        zdc zdcVar = this.d;
        boolean z2 = true;
        float B0 = zdcVar.B0(true);
        float X1 = bm.X1(o4f.a(B0 / bm.O(24.0f), 0.0f, 1.0f), 0, bm.M(12.0f));
        zdcVar.s1.setTranslationY(Math.max(bm.m, B0));
        if (B0 <= bm.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = zdcVar.getWindow();
            if (z) {
                s = eyb.u0(eyb.b5, zdcVar.H0);
            } else {
                s = eyb.s(eyb.u0(eyb.m8, zdcVar.H0), 855638016);
            }
            if (bm.B(s) <= 0.721f) {
                z2 = false;
            }
            bm.q3(window, z2);
        }
        FrameLayout frameLayout = zdcVar.E;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - zdcVar.E.getHeight());
        int i = bm.m;
        frameLayout.setTranslationY(Math.max(zdcVar.E.getHeight() + bm.M(56.0f) + i, B0) + translationY);
        this.a.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + X1);
        this.a.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zdc zdcVar = this.d;
        swb swbVar = zdcVar.F1;
        hwb hwbVar = zdcVar.E1;
        if (hwbVar != null && swbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + hwbVar.w());
            }
            if (hwbVar.w() && swbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = swbVar.b(motionEvent);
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
        setTag(2131296353, new zz((byte) 17));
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
        zdc zdcVar = this.d;
        FrameLayout frameLayout = zdcVar.E;
        frameLayout.setTranslationY(Math.max(zdcVar.E.getHeight() + bm.M(56.0f) + bm.m, zdcVar.B0(true)) + ((-frameLayout.getTop()) - zdcVar.E.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(eyb.u0(eyb.b5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
