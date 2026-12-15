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
public final class hr7 extends FrameLayout {
    public final gn a;
    public final Paint b;
    private final Path c;
    public float d;
    public final jr7 e;

    public hr7(jr7 jr7Var, Context context) {
        super(context);
        this.e = jr7Var;
        this.a = new gn(250L, this, f73.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(gyb.u0(gyb.b5, jr7Var.H0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        float f;
        jr7 jr7Var = this.e;
        Integer num = jr7Var.l1;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = gyb.u0(gyb.b5, jr7Var.H0);
        }
        Paint paint = this.b;
        paint.setColor(u0);
        View[] viewPages = jr7Var.h1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof ir7) {
                    ir7 ir7Var = (ir7) view;
                    f = Math.max(0.0f, ir7Var.getHeight() - ir7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f3;
                view.getVisibility();
            }
        }
        if (this.d <= bm.m) {
            f2 = 1.0f;
        }
        float e = this.a.e(false, f2);
        float max = Math.max(bm.m, this.d) - (bm.m * e);
        this.d = max;
        RectF rectF = bm.P;
        rectF.set(jr7Var.s0, max, getWidth() - jr7Var.s0, bm.M(8.0f) + getHeight());
        float X1 = bm.X1(e, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, paint);
        if (jr7Var.E != null) {
            jr7Var.E.setTranslationY(Math.max((jr7Var.b.getY() + this.d) + jr7Var.r0, jr7Var.E.getHeight() + (bm.M(56.0f) + bm.m)) - jr7Var.E.getBottom());
        }
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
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
        jr7 jr7Var = this.e;
        FrameLayout frameLayout = jr7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = jr7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        jr7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
