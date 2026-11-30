package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import org.telegram.ui.o;
public final class tv extends HorizontalScrollView {
    public final al5 a;
    public final uv b;

    public tv(uv uvVar, Activity activity, al5 al5Var) {
        super(activity);
        this.b = uvVar;
        this.a = al5Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        this.b.e.getMeasuredWidth();
        getMeasuredWidth();
        Typeface typeface = hl.a;
        return onInterceptTouchEvent;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        wmb wmbVar = this.b.e;
        wmbVar.measure(View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight(), 0), i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), wmbVar.getMeasuredHeight());
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        al5 al5Var = this.a;
        if (al5Var.d != null) {
            al5Var.d = null;
            al5Var.f = null;
        }
        this.b.a();
        ypb ypbVar = ((o) al5Var).Q0;
        if (ypbVar != null && ypbVar.w()) {
            ypbVar.v();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.b.e.getMeasuredWidth() <= getMeasuredWidth() - hl.M(36.0f)) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        o.R(this.a);
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }
}
