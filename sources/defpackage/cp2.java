package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class cp2 extends FrameLayout {
    public final mm a;
    public float b;
    private final Path c;
    public final hp2 d;

    public cp2(hp2 hp2Var, Context context) {
        super(context);
        this.d = hp2Var;
        this.a = new mm(250L, this, v43.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hp2 hp2Var = this.d;
        View[] viewPages = hp2Var.n1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                fp2 fp2Var = (fp2) view;
                this.b = (fp2Var.b() * Utilities.i(1.0f - Math.abs(fp2Var.getTranslationX() / fp2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (fp2Var.getVisibility() == 0) {
                    fp2Var.c();
                }
            }
        }
        if (this.b <= hl.m) {
            f = 1.0f;
        }
        float e = this.a.e(false, f);
        float max = (Math.max(hl.m, this.b) - (hl.m * e)) - (hl.M(10.0f) * Math.max(hp2Var.l1.e, hp2Var.m1.e));
        this.b = max;
        RectF rectF = hl.P;
        rectF.set(hp2Var.u0, max, getWidth() - hp2Var.u0, hl.M(8.0f) + getHeight());
        float V1 = hl.V1(e, hl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, hp2Var.J1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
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
