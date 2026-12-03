package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
public final class lk2 extends NestedScrollView {
    public boolean W;
    public final pk2 a0;

    public lk2(pk2 pk2Var, Activity activity) {
        super(activity);
        this.a0 = pk2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        pk2 pk2Var = this.a0;
        int scrollY = (int) ((getScrollY() + (pk2Var.m1 - pk2Var.r0)) - getTranslationY());
        Drawable drawable = pk2Var.h1;
        drawable.setBounds(0, scrollY, getMeasuredWidth(), pl.M(19.0f) + pk2Var.j1.getMeasuredHeight() + scrollY + pk2Var.r0);
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            pk2 pk2Var = this.a0;
            if (pk2Var.m1 != 0 && motionEvent.getY() < pk2Var.m1) {
                pk2Var.dismiss();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lk2.onMeasure(int, int):void");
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
