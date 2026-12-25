package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class fsb extends FrameLayout {
    public final io a;
    public float b;
    private final Path c;
    public final ysb d;

    public fsb(ysb ysbVar, Context context) {
        super(context);
        this.d = ysbVar;
        this.a = new io(250L, this, k93.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float paddingTop;
        float y;
        ysb ysbVar = this.d;
        View[] viewPages = ysbVar.k1.getViewPages();
        float f3 = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                ssb ssbVar = (ssb) view;
                float i2 = Utilities.i(1.0f - Math.abs(ssbVar.getTranslationX() / ssbVar.getMeasuredWidth()), 1.0f, f3);
                float f4 = this.b;
                un9 un9Var = ssbVar.f;
                FrameLayout frameLayout = ssbVar.e;
                bi6 bi6Var = ssbVar.h;
                if (!bi6Var.t && ssbVar.a != 0) {
                    f2 = f3;
                } else {
                    f2 = cn.q.y;
                }
                for (int i3 = 0; i3 < un9Var.getChildCount(); i3++) {
                    View childAt = un9Var.getChildAt(i3);
                    if (bi6Var.t) {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f2) {
                            f2 = cn.V1(f2, y2, alpha);
                        }
                    } else if (ssbVar.a == 0) {
                        if (!(childAt instanceof rsb)) {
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
                if (ssbVar.getVisibility() == 0) {
                    ssbVar.k();
                }
            }
            i++;
            f3 = 0.0f;
        }
        if (this.b <= cn.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f5 = this.a.f(false, f);
        float max = Math.max(cn.m, this.b) - (cn.m * f5);
        this.b = max;
        RectF rectF = cn.P;
        rectF.set(ysbVar.v0, max, getWidth() - ysbVar.v0, cn.M(8.0f) + getHeight());
        float Y1 = cn.Y1(f5, cn.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, ysbVar.K1);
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
