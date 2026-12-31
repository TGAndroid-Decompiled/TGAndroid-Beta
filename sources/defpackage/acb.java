package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class acb extends FrameLayout {
    public final un a;
    public float b;
    private final Path c;
    public final tcb d;

    public acb(tcb tcbVar, Context context) {
        super(context);
        this.d = tcbVar;
        this.a = new un(250L, this, t43.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float paddingTop;
        float y;
        tcb tcbVar = this.d;
        View[] viewPages = tcbVar.k1.getViewPages();
        float f3 = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                ncb ncbVar = (ncb) view;
                float i2 = Utilities.i(1.0f - Math.abs(ncbVar.getTranslationX() / ncbVar.getMeasuredWidth()), 1.0f, f3);
                float f4 = this.b;
                rb9 rb9Var = ncbVar.f;
                FrameLayout frameLayout = ncbVar.e;
                l86 l86Var = ncbVar.h;
                if (!l86Var.t && ncbVar.a != 0) {
                    f2 = f3;
                } else {
                    f2 = pm.q.y;
                }
                for (int i3 = 0; i3 < rb9Var.getChildCount(); i3++) {
                    View childAt = rb9Var.getChildAt(i3);
                    if (l86Var.t) {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f2) {
                            f2 = pm.V1(f2, y2, alpha);
                        }
                    } else if (ncbVar.a == 0) {
                        if (!(childAt instanceof mcb)) {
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
                if (ncbVar.getVisibility() == 0) {
                    ncbVar.k();
                }
            }
            i++;
            f3 = 0.0f;
        }
        if (this.b <= pm.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f5 = this.a.f(false, f);
        float max = Math.max(pm.m, this.b) - (pm.m * f5);
        this.b = max;
        RectF rectF = pm.P;
        rectF.set(tcbVar.v0, max, getWidth() - tcbVar.v0, pm.M(8.0f) + getHeight());
        float Y1 = pm.Y1(f5, pm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, tcbVar.K1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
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
