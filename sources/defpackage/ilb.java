package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class ilb extends FrameLayout {
    public final gn a;
    public float b;
    private final Path c;
    public final bmb d;

    public ilb(bmb bmbVar, Context context) {
        super(context);
        this.d = bmbVar;
        this.a = new gn(250L, this, a73.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float paddingTop;
        float y;
        bmb bmbVar = this.d;
        View[] viewPages = bmbVar.h1.getViewPages();
        float f3 = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                vlb vlbVar = (vlb) view;
                float i2 = Utilities.i(1.0f - Math.abs(vlbVar.getTranslationX() / vlbVar.getMeasuredWidth()), 1.0f, f3);
                float f4 = this.b;
                bi9 bi9Var = vlbVar.f;
                FrameLayout frameLayout = vlbVar.e;
                cc6 cc6Var = vlbVar.h;
                if (!cc6Var.t && vlbVar.a != 0) {
                    f2 = f3;
                } else {
                    f2 = bm.q.y;
                }
                for (int i3 = 0; i3 < bi9Var.getChildCount(); i3++) {
                    View childAt = bi9Var.getChildAt(i3);
                    if (cc6Var.t) {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f2) {
                            f2 = bm.V1(f2, y2, alpha);
                        }
                    } else if (vlbVar.a == 0) {
                        if (!(childAt instanceof ulb)) {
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
                if (vlbVar.getVisibility() == 0) {
                    vlbVar.k();
                }
            }
            i++;
            f3 = 0.0f;
        }
        if (this.b <= bm.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f5 = this.a.f(false, f);
        float max = Math.max(bm.m, this.b) - (bm.m * f5);
        this.b = max;
        RectF rectF = bm.P;
        rectF.set(bmbVar.s0, max, getWidth() - bmbVar.s0, bm.M(8.0f) + getHeight());
        float Y1 = bm.Y1(f5, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, bmbVar.H1);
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
