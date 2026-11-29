package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class dcb extends FrameLayout {
    public final mn a;
    public float b;
    private final Path c;
    public final wcb d;

    public dcb(wcb wcbVar, Context context) {
        super(context);
        this.d = wcbVar;
        this.a = new mn(250L, this, r53.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float paddingTop;
        float y;
        wcb wcbVar = this.d;
        View[] viewPages = wcbVar.l1.getViewPages();
        float f3 = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                rcb rcbVar = (rcb) view;
                float i2 = Utilities.i(1.0f - Math.abs(rcbVar.getTranslationX() / rcbVar.getMeasuredWidth()), 1.0f, f3);
                float f4 = this.b;
                u99 u99Var = rcbVar.f;
                FrameLayout frameLayout = rcbVar.e;
                v66 v66Var = rcbVar.h;
                if (!v66Var.t && rcbVar.a != 0) {
                    f2 = f3;
                } else {
                    f2 = hm.q.y;
                }
                for (int i3 = 0; i3 < u99Var.getChildCount(); i3++) {
                    View childAt = u99Var.getChildAt(i3);
                    if (v66Var.t) {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f2) {
                            f2 = hm.R1(f2, y2, alpha);
                        }
                    } else if (rcbVar.a == 0) {
                        if (!(childAt instanceof qcb)) {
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
                if (rcbVar.getVisibility() == 0) {
                    rcbVar.k();
                }
            }
            i++;
            f3 = 0.0f;
        }
        if (this.b <= hm.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float max = Math.max(hm.m, this.b) - (hm.m * e);
        this.b = max;
        RectF rectF = hm.P;
        rectF.set(wcbVar.u0, max, getWidth() - wcbVar.u0, hm.L(8.0f) + getHeight());
        float U1 = hm.U1(e, hm.L(14.0f), 0);
        canvas.drawRoundRect(rectF, U1, U1, wcbVar.L1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, U1, U1, Path.Direction.CW);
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
