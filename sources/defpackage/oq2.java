package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class oq2 extends FrameLayout {
    public final zm a;
    public float b;
    private final Path c;
    public final sq2 d;

    public oq2(sq2 sq2Var, Context context) {
        super(context);
        this.d = sq2Var;
        this.a = new zm(250L, this, n63.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        sq2 sq2Var = this.d;
        View[] viewPages = sq2Var.j1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                qq2 qq2Var = (qq2) view;
                this.b = (qq2Var.b() * Utilities.i(1.0f - Math.abs(qq2Var.getTranslationX() / qq2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (qq2Var.getVisibility() == 0) {
                    qq2Var.c();
                }
            }
        }
        if (this.b <= ul.m) {
            f = 1.0f;
        }
        float e = this.a.e(false, f);
        float max = (Math.max(ul.m, this.b) - (ul.m * e)) - (ul.M(10.0f) * Math.max(sq2Var.h1.e, sq2Var.i1.e));
        this.b = max;
        RectF rectF = ul.P;
        rectF.set(sq2Var.s0, max, getWidth() - sq2Var.s0, ul.M(8.0f) + getHeight());
        float W1 = ul.W1(e, ul.M(14.0f), 0);
        canvas.drawRoundRect(rectF, W1, W1, sq2Var.F1);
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
