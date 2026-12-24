package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import org.telegram.ui.o;
public final class sx extends HorizontalScrollView {
    public final iv5 a;
    public final tx b;

    public sx(tx txVar, Activity activity, iv5 iv5Var) {
        super(activity);
        this.b = txVar;
        this.a = iv5Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        this.b.e.getMeasuredWidth();
        getMeasuredWidth();
        Typeface typeface = cn.a;
        return onInterceptTouchEvent;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        k3c k3cVar = this.b.e;
        k3cVar.measure(View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight(), 0), i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), k3cVar.getMeasuredHeight());
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        iv5 iv5Var = this.a;
        if (iv5Var.d != null) {
            iv5Var.d = null;
            iv5Var.f = null;
        }
        this.b.a();
        m6c m6cVar = ((o) iv5Var).T0;
        if (m6cVar != null && m6cVar.w()) {
            m6cVar.v();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.b.e.getMeasuredWidth() <= getMeasuredWidth() - cn.M(36.0f)) {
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
