package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
public final class kk2 extends NestedScrollView {
    public boolean W;
    public final ok2 a0;

    public kk2(ok2 ok2Var, Activity activity) {
        super(activity);
        this.a0 = ok2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ok2 ok2Var = this.a0;
        int scrollY = (int) ((getScrollY() + (ok2Var.m1 - ok2Var.r0)) - getTranslationY());
        Drawable drawable = ok2Var.h1;
        drawable.setBounds(0, scrollY, getMeasuredWidth(), ol.M(19.0f) + ok2Var.j1.getMeasuredHeight() + scrollY + ok2Var.r0);
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ok2 ok2Var = this.a0;
            if (ok2Var.m1 != 0 && motionEvent.getY() < ok2Var.m1) {
                ok2Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a0.y0();
    }

    @Override
    public final void onMeasure(int r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk2.onMeasure(int, int):void");
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.a0.y0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.W) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.a0.y0();
    }
}
