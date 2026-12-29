package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
public final class qk2 extends NestedScrollView {
    public final byte c0;
    public boolean d0;
    public final dz0 e0;

    public qk2(dz0 dz0Var, Context context, byte b) {
        super(context);
        this.c0 = b;
        this.e0 = dz0Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.c0) {
            case 0:
                sk2 sk2Var = (sk2) this.e0;
                int scrollY = (int) ((getScrollY() + (sk2Var.p1 - sk2Var.u0)) - getTranslationY());
                Drawable drawable = sk2Var.k1;
                drawable.setBounds(0, scrollY, getMeasuredWidth(), nm.M(19.0f) + sk2Var.m1.getMeasuredHeight() + scrollY + sk2Var.u0);
                drawable.draw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.c0) {
            case 0:
                sk2 sk2Var = (sk2) this.e0;
                if (motionEvent.getAction() == 0 && sk2Var.p1 != 0 && motionEvent.getY() < sk2Var.p1) {
                    sk2Var.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.c0;
        dz0 dz0Var = this.e0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((sk2) dz0Var).z0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                ((g9f) dz0Var).A0();
                return;
        }
    }

    @Override
    public final void onMeasure(int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk2.onMeasure(int, int):void");
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        byte b = this.c0;
        dz0 dz0Var = this.e0;
        switch (b) {
            case 0:
                super.onScrollChanged(i, i2, i3, i4);
                ((sk2) dz0Var).z0();
                return;
            default:
                super.onScrollChanged(i, i2, i3, i4);
                ((g9f) dz0Var).A0();
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.c0) {
            case 0:
                if (!((sk2) this.e0).L && super.onTouchEvent(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.c0) {
            case 0:
                if (!this.d0) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                if (!this.d0) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.c0) {
            case 0:
                super.setTranslationY(f);
                ((sk2) this.e0).z0();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}
