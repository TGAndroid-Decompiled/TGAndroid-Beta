package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class kq2 extends FrameLayout {
    public final um a;
    public float b;
    private final Path c;
    public final oq2 d;

    public kq2(oq2 oq2Var, Context context) {
        super(context);
        this.d = oq2Var;
        this.a = new um(250L, this, k63.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        oq2 oq2Var = this.d;
        View[] viewPages = oq2Var.j1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                mq2 mq2Var = (mq2) view;
                this.b = (mq2Var.b() * Utilities.i(1.0f - Math.abs(mq2Var.getTranslationX() / mq2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (mq2Var.getVisibility() == 0) {
                    mq2Var.c();
                }
            }
        }
        if (this.b <= pl.m) {
            f = 1.0f;
        }
        float e = this.a.e(false, f);
        float max = (Math.max(pl.m, this.b) - (pl.m * e)) - (pl.M(10.0f) * Math.max(oq2Var.h1.e, oq2Var.i1.e));
        this.b = max;
        RectF rectF = pl.P;
        rectF.set(oq2Var.s0, max, getWidth() - oq2Var.s0, pl.M(8.0f) + getHeight());
        float W1 = pl.W1(e, pl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, W1, W1, oq2Var.F1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.b) {
            this.d.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
