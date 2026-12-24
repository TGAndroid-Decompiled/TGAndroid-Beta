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
public final class jgc extends FrameLayout implements h0c {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final qgc d;

    public jgc(qgc qgcVar, Context context) {
        super(context);
        this.d = qgcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(p0c.u0(p0c.b5, qgcVar.H0));
        p0c.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int s;
        qgc qgcVar = this.d;
        boolean z2 = true;
        float C0 = qgcVar.C0(true);
        float Y1 = bm.Y1(u7f.a(C0 / bm.O(24.0f), 0.0f, 1.0f), 0, bm.M(12.0f));
        qgcVar.s1.setTranslationY(Math.max(bm.m, C0));
        if (C0 <= bm.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = qgcVar.getWindow();
            if (z) {
                s = p0c.u0(p0c.b5, qgcVar.H0);
            } else {
                s = p0c.s(p0c.u0(p0c.m8, qgcVar.H0), 855638016);
            }
            if (bm.B(s) <= 0.721f) {
                z2 = false;
            }
            bm.r3(window, z2);
        }
        FrameLayout frameLayout = qgcVar.E;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - qgcVar.E.getHeight());
        int i = bm.m;
        frameLayout.setTranslationY(Math.max(qgcVar.E.getHeight() + bm.M(56.0f) + i, C0) + translationY);
        this.a.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, C0, getWidth(), getHeight() + Y1);
        this.a.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        qgc qgcVar = this.d;
        bzb bzbVar = qgcVar.F1;
        qyb qybVar = qgcVar.E1;
        if (qybVar != null && bzbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + qybVar.w());
            }
            if (qybVar.w() && bzbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = bzbVar.b(motionEvent);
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
        setTag(2131296353, new a00((byte) 16));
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
        qgc qgcVar = this.d;
        FrameLayout frameLayout = qgcVar.E;
        frameLayout.setTranslationY(Math.max(qgcVar.E.getHeight() + bm.M(56.0f) + bm.m, qgcVar.C0(true)) + ((-frameLayout.getTop()) - qgcVar.E.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(p0c.u0(p0c.b5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
