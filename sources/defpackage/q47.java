package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class q47 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final r47 e;

    public q47(r47 r47Var, Context context) {
        super(context);
        this.e = r47Var;
        this.a = new GestureDetector(getContext(), new nn3(this, (byte) 1));
        this.b = new Path();
        this.c = new RectF();
        this.d = true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.b);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.e.c.draw(canvas);
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int height = getHeight();
        r47 r47Var = this.e;
        int i5 = r47Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r47Var.f;
        int i6 = r47Var.b;
        int c = (height - r47Var.c()) / 2;
        int width = getWidth();
        ey8 ey8Var = r47Var.h;
        int measuredWidth = (width - ey8Var.getMeasuredWidth()) / 2;
        ey8Var.layout(measuredWidth, c, ey8Var.getMeasuredWidth() + measuredWidth, ey8Var.getMeasuredHeight() + c);
        o47 o47Var = r47Var.n;
        o47Var.layout(ey8Var.getLeft(), ey8Var.getTop(), ey8Var.getRight(), o47Var.getMeasuredHeight() + ey8Var.getTop());
        int v = dd8.v(12.0f, ey8Var.getMeasuredHeight(), c);
        TextView textView = r47Var.d;
        textView.layout(pm.M(16.0f) + ey8Var.getLeft(), v, ey8Var.getRight() - pm.M(16.0f), textView.getMeasuredHeight() + v);
        int measuredHeight = textView.getMeasuredHeight() + v;
        TextView textView2 = r47Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int M = pm.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = pm.M(12.0f) + measuredHeight;
        r47Var.c.setBounds(ey8Var.getLeft() - i6, ey8Var.getTop() - i5, ey8Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((ey8Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, ey8Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int M3 = pm.M(6.0f);
        RectF rectF = this.c;
        rectF.set(ey8Var.getLeft(), ey8Var.getTop(), ey8Var.getRight(), ey8Var.getTop() + (M3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, ey8Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (pm.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        r47 r47Var = this.e;
        ey8 ey8Var = r47Var.h;
        ey8Var.measure(makeMeasureSpec, makeMeasureSpec);
        r47Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (pm.M(16.0f) << 1), 1073741824);
        r47Var.d.measure(makeMeasureSpec2, 0);
        r47Var.e.measure(makeMeasureSpec2, 0);
        r47Var.f.measure(View.MeasureSpec.makeMeasureSpec(ey8Var.getMeasuredWidth() + (r47Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = pm.q;
        int i5 = point.x;
        int i6 = point.y;
        r47 r47Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                r47Var.f();
            }
            this.d = false;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.onTouchEvent(motionEvent);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.e.c && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
