package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class rs7 extends FrameLayout {
    public final sn a;
    public final Paint b;
    private final Path c;
    public float d;
    public final ts7 e;

    public rs7(ts7 ts7Var, Context context) {
        super(context);
        this.e = ts7Var;
        this.a = new sn(250L, this, i63.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(yle.u0(yle.b5, ts7Var.K0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        float f;
        ts7 ts7Var = this.e;
        Integer num = ts7Var.o1;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = yle.u0(yle.b5, ts7Var.K0);
        }
        Paint paint = this.b;
        paint.setColor(u0);
        View[] viewPages = ts7Var.k1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof ss7) {
                    ss7 ss7Var = (ss7) view;
                    f = Math.max(0.0f, ss7Var.getHeight() - ss7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f3;
                view.getVisibility();
            }
        }
        if (this.d <= nm.m) {
            f2 = 1.0f;
        }
        float f4 = this.a.f(false, f2);
        float max = Math.max(nm.m, this.d) - (nm.m * f4);
        this.d = max;
        RectF rectF = nm.P;
        rectF.set(ts7Var.v0, max, getWidth() - ts7Var.v0, nm.M(8.0f) + getHeight());
        float Y1 = nm.Y1(f4, nm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        if (ts7Var.H != null) {
            ts7Var.H.setTranslationY(Math.max((ts7Var.b.getY() + this.d) + ts7Var.u0, ts7Var.H.getHeight() + (nm.M(56.0f) + nm.m)) - ts7Var.H.getBottom());
        }
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d) {
            this.e.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ts7 ts7Var = this.e;
        FrameLayout frameLayout = ts7Var.n1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = ts7Var.n1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        ts7Var.k1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
