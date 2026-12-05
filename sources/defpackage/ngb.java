package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class ngb extends FrameLayout {
    public final um a;
    public float b;
    private final Path c;
    public final fhb d;

    public ngb(fhb fhbVar, Context context) {
        super(context);
        this.d = fhbVar;
        this.a = new um(250L, this, j63.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float paddingTop;
        float y;
        fhb fhbVar = this.d;
        View[] viewPages = fhbVar.h1.getViewPages();
        float f3 = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                ahb ahbVar = (ahb) view;
                float i2 = Utilities.i(1.0f - Math.abs(ahbVar.getTranslationX() / ahbVar.getMeasuredWidth()), 1.0f, f3);
                float f4 = this.b;
                td9 td9Var = ahbVar.f;
                FrameLayout frameLayout = ahbVar.e;
                g96 g96Var = ahbVar.h;
                if (!g96Var.t && ahbVar.a != 0) {
                    f2 = f3;
                } else {
                    f2 = pl.q.y;
                }
                for (int i3 = 0; i3 < td9Var.getChildCount(); i3++) {
                    View childAt = td9Var.getChildAt(i3);
                    if (g96Var.t) {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f2) {
                            f2 = pl.T1(f2, y2, alpha);
                        }
                    } else if (ahbVar.a == 0) {
                        if (!(childAt instanceof zgb)) {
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
                if (ahbVar.getVisibility() == 0) {
                    ahbVar.k();
                }
            }
            i++;
            f3 = 0.0f;
        }
        if (this.b <= pl.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float max = Math.max(pl.m, this.b) - (pl.m * e);
        this.b = max;
        RectF rectF = pl.P;
        rectF.set(fhbVar.s0, max, getWidth() - fhbVar.s0, pl.M(8.0f) + getHeight());
        float W1 = pl.W1(e, pl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, W1, W1, fhbVar.H1);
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
