package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class geb extends FrameLayout {
    public final lm a;
    public float b;
    private final Path c;
    public final zeb d;

    public geb(zeb zebVar, Context context) {
        super(context);
        this.d = zebVar;
        this.a = new lm(250L, this, q53.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float paddingTop;
        float y;
        zeb zebVar = this.d;
        View[] viewPages = zebVar.h1.getViewPages();
        float f3 = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                ueb uebVar = (ueb) view;
                float i2 = Utilities.i(1.0f - Math.abs(uebVar.getTranslationX() / uebVar.getMeasuredWidth()), 1.0f, f3);
                float f4 = this.b;
                ub9 ub9Var = uebVar.f;
                FrameLayout frameLayout = uebVar.e;
                a86 a86Var = uebVar.h;
                if (!a86Var.t && uebVar.a != 0) {
                    f2 = f3;
                } else {
                    f2 = gl.q.y;
                }
                for (int i3 = 0; i3 < ub9Var.getChildCount(); i3++) {
                    View childAt = ub9Var.getChildAt(i3);
                    if (a86Var.t) {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f2) {
                            f2 = gl.S1(f2, y2, alpha);
                        }
                    } else if (uebVar.a == 0) {
                        if (!(childAt instanceof teb)) {
                            f2 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f2);
                        }
                    } else {
                        if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 33) {
                            paddingTop = childAt.getBottom() + frameLayout.getPaddingTop();
                            y = childAt.getTranslationY();
                        } else if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                            paddingTop = frameLayout.getPaddingTop();
                            y = childAt.getY();
                        }
                        f2 = y + paddingTop;
                        break;
                    }
                }
                this.b = (f2 * i2) + f4;
                if (uebVar.getVisibility() == 0) {
                    uebVar.k();
                }
            }
            i++;
            f3 = 0.0f;
        }
        if (this.b <= gl.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float max = Math.max(gl.m, this.b) - (gl.m * e);
        this.b = max;
        RectF rectF = gl.P;
        rectF.set(zebVar.s0, max, getWidth() - zebVar.s0, gl.M(8.0f) + getHeight());
        float V1 = gl.V1(e, gl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, zebVar.H1);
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
