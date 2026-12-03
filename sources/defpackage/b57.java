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
public final class b57 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final c57 e;

    public b57(c57 c57Var, Context context) {
        super(context);
        this.e = c57Var;
        this.a = new GestureDetector(getContext(), new wn3(this, (byte) 1));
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
        c57 c57Var = this.e;
        int i5 = c57Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c57Var.f;
        int i6 = c57Var.b;
        int c = (height - c57Var.c()) / 2;
        int width = getWidth();
        py8 py8Var = c57Var.h;
        int measuredWidth = (width - py8Var.getMeasuredWidth()) / 2;
        py8Var.layout(measuredWidth, c, py8Var.getMeasuredWidth() + measuredWidth, py8Var.getMeasuredHeight() + c);
        z47 z47Var = c57Var.n;
        z47Var.layout(py8Var.getLeft(), py8Var.getTop(), py8Var.getRight(), z47Var.getMeasuredHeight() + py8Var.getTop());
        int v = ep9.v(12.0f, py8Var.getMeasuredHeight(), c);
        TextView textView = c57Var.d;
        textView.layout(pl.M(16.0f) + py8Var.getLeft(), v, py8Var.getRight() - pl.M(16.0f), textView.getMeasuredHeight() + v);
        int measuredHeight = textView.getMeasuredHeight() + v;
        TextView textView2 = c57Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int M = pl.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = pl.M(12.0f) + measuredHeight;
        c57Var.c.setBounds(py8Var.getLeft() - i6, py8Var.getTop() - i5, py8Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((py8Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, py8Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int M3 = pl.M(6.0f);
        RectF rectF = this.c;
        rectF.set(py8Var.getLeft(), py8Var.getTop(), py8Var.getRight(), py8Var.getTop() + (M3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, py8Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (pl.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        c57 c57Var = this.e;
        py8 py8Var = c57Var.h;
        py8Var.measure(makeMeasureSpec, makeMeasureSpec);
        c57Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (pl.M(16.0f) << 1), 1073741824);
        c57Var.d.measure(makeMeasureSpec2, 0);
        c57Var.e.measure(makeMeasureSpec2, 0);
        c57Var.f.measure(View.MeasureSpec.makeMeasureSpec(py8Var.getMeasuredWidth() + (c57Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = pl.q;
        int i5 = point.x;
        int i6 = point.y;
        c57 c57Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                c57Var.f();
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
