package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class brb extends FrameLayout {
    public final hn a;
    public float b;
    private final Path c;
    public final urb d;

    public brb(urb urbVar, Context context) {
        super(context);
        this.d = urbVar;
        this.a = new hn(250L, this, i83.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float paddingTop;
        float y;
        urb urbVar = this.d;
        View[] viewPages = urbVar.k1.getViewPages();
        float f3 = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                prb prbVar = (prb) view;
                float i2 = Utilities.i(1.0f - Math.abs(prbVar.getTranslationX() / prbVar.getMeasuredWidth()), 1.0f, f3);
                float f4 = this.b;
                bn9 bn9Var = prbVar.f;
                FrameLayout frameLayout = prbVar.e;
                ug6 ug6Var = prbVar.h;
                if (!ug6Var.t && prbVar.a != 0) {
                    f2 = f3;
                } else {
                    f2 = cm.q.y;
                }
                for (int i3 = 0; i3 < bn9Var.getChildCount(); i3++) {
                    View childAt = bn9Var.getChildAt(i3);
                    if (ug6Var.t) {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f2) {
                            f2 = cm.U1(f2, y2, alpha);
                        }
                    } else if (prbVar.a == 0) {
                        if (!(childAt instanceof orb)) {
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
                if (prbVar.getVisibility() == 0) {
                    prbVar.k();
                }
            }
            i++;
            f3 = 0.0f;
        }
        if (this.b <= cm.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float max = Math.max(cm.m, this.b) - (cm.m * e);
        this.b = max;
        RectF rectF = cm.P;
        rectF.set(urbVar.v0, max, getWidth() - urbVar.v0, cm.M(8.0f) + getHeight());
        float X1 = cm.X1(e, cm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, urbVar.K1);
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
