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
public final class a37 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final b37 e;

    public a37(b37 b37Var, Context context) {
        super(context);
        this.e = b37Var;
        this.a = new GestureDetector(getContext(), new fn3(this, (byte) 1));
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
        b37 b37Var = this.e;
        int i5 = b37Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = b37Var.f;
        int i6 = b37Var.b;
        int c = (height - b37Var.c()) / 2;
        int width = getWidth();
        tv8 tv8Var = b37Var.h;
        int measuredWidth = (width - tv8Var.getMeasuredWidth()) / 2;
        tv8Var.layout(measuredWidth, c, tv8Var.getMeasuredWidth() + measuredWidth, tv8Var.getMeasuredHeight() + c);
        y27 y27Var = b37Var.n;
        y27Var.layout(tv8Var.getLeft(), tv8Var.getTop(), tv8Var.getRight(), y27Var.getMeasuredHeight() + tv8Var.getTop());
        int w = mk9.w(12.0f, tv8Var.getMeasuredHeight(), c);
        TextView textView = b37Var.d;
        textView.layout(hm.L(16.0f) + tv8Var.getLeft(), w, tv8Var.getRight() - hm.L(16.0f), textView.getMeasuredHeight() + w);
        int measuredHeight = textView.getMeasuredHeight() + w;
        TextView textView2 = b37Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int L = hm.L(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), L, textView.getRight(), textView2.getMeasuredHeight() + L);
            measuredHeight = textView2.getMeasuredHeight() + L;
        }
        int L2 = hm.L(12.0f) + measuredHeight;
        b37Var.c.setBounds(tv8Var.getLeft() - i6, tv8Var.getTop() - i5, tv8Var.getRight() + i6, i5 + L2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((tv8Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, L2, tv8Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + L2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int L3 = hm.L(6.0f);
        RectF rectF = this.c;
        rectF.set(tv8Var.getLeft(), tv8Var.getTop(), tv8Var.getRight(), tv8Var.getTop() + (L3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = L3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, tv8Var.getTop() + L3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (hm.L(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        b37 b37Var = this.e;
        tv8 tv8Var = b37Var.h;
        tv8Var.measure(makeMeasureSpec, makeMeasureSpec);
        b37Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (hm.L(16.0f) << 1), 1073741824);
        b37Var.d.measure(makeMeasureSpec2, 0);
        b37Var.e.measure(makeMeasureSpec2, 0);
        b37Var.f.measure(View.MeasureSpec.makeMeasureSpec(tv8Var.getMeasuredWidth() + (b37Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = hm.q;
        int i5 = point.x;
        int i6 = point.y;
        b37 b37Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                b37Var.f();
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
