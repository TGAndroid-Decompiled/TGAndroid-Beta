package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class mhb extends FrameLayout {
    public final fn a;
    public float b;
    private final Path c;
    public final eib d;

    public mhb(eib eibVar, Context context) {
        super(context);
        this.d = eibVar;
        this.a = new fn(250L, this, r63.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float paddingTop;
        float y;
        eib eibVar = this.d;
        View[] viewPages = eibVar.h1.getViewPages();
        float f3 = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                zhb zhbVar = (zhb) view;
                float i2 = Utilities.i(1.0f - Math.abs(zhbVar.getTranslationX() / zhbVar.getMeasuredWidth()), 1.0f, f3);
                float f4 = this.b;
                ye9 ye9Var = zhbVar.f;
                FrameLayout frameLayout = zhbVar.e;
                pa6 pa6Var = zhbVar.h;
                if (!pa6Var.t && zhbVar.a != 0) {
                    f2 = f3;
                } else {
                    f2 = am.q.y;
                }
                for (int i3 = 0; i3 < ye9Var.getChildCount(); i3++) {
                    View childAt = ye9Var.getChildAt(i3);
                    if (pa6Var.t) {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f2) {
                            f2 = am.U1(f2, y2, alpha);
                        }
                    } else if (zhbVar.a == 0) {
                        if (!(childAt instanceof yhb)) {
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
                if (zhbVar.getVisibility() == 0) {
                    zhbVar.k();
                }
            }
            i++;
            f3 = 0.0f;
        }
        if (this.b <= am.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float max = Math.max(am.m, this.b) - (am.m * e);
        this.b = max;
        RectF rectF = am.P;
        rectF.set(eibVar.s0, max, getWidth() - eibVar.s0, am.M(8.0f) + getHeight());
        float X1 = am.X1(e, am.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, eibVar.H1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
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
