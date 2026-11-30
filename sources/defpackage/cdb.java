package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class cdb extends FrameLayout {
    public final mm a;
    public float b;
    private final Path c;
    public final udb d;

    public cdb(udb udbVar, Context context) {
        super(context);
        this.d = udbVar;
        this.a = new mm(250L, this, v43.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float paddingTop;
        float y;
        udb udbVar = this.d;
        View[] viewPages = udbVar.l1.getViewPages();
        float f3 = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                pdb pdbVar = (pdb) view;
                float i2 = Utilities.i(1.0f - Math.abs(pdbVar.getTranslationX() / pdbVar.getMeasuredWidth()), 1.0f, f3);
                float f4 = this.b;
                ra9 ra9Var = pdbVar.f;
                FrameLayout frameLayout = pdbVar.e;
                e76 e76Var = pdbVar.h;
                if (!e76Var.t && pdbVar.a != 0) {
                    f2 = f3;
                } else {
                    f2 = hl.q.y;
                }
                for (int i3 = 0; i3 < ra9Var.getChildCount(); i3++) {
                    View childAt = ra9Var.getChildAt(i3);
                    if (e76Var.t) {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f2) {
                            f2 = hl.S1(f2, y2, alpha);
                        }
                    } else if (pdbVar.a == 0) {
                        if (!(childAt instanceof odb)) {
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
                if (pdbVar.getVisibility() == 0) {
                    pdbVar.k();
                }
            }
            i++;
            f3 = 0.0f;
        }
        if (this.b <= hl.m) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.a.e(false, f);
        float max = Math.max(hl.m, this.b) - (hl.m * e);
        this.b = max;
        RectF rectF = hl.P;
        rectF.set(udbVar.u0, max, getWidth() - udbVar.u0, hl.M(8.0f) + getHeight());
        float V1 = hl.V1(e, hl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, udbVar.L1);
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
