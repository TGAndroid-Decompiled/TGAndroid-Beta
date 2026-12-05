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
public final class l57 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final m57 e;

    public l57(m57 m57Var, Context context) {
        super(context);
        this.e = m57Var;
        this.a = new GestureDetector(getContext(), new vn3(this, (byte) 1));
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
        m57 m57Var = this.e;
        int i5 = m57Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = m57Var.f;
        int i6 = m57Var.b;
        int c = (height - m57Var.c()) / 2;
        int width = getWidth();
        wz8 wz8Var = m57Var.h;
        int measuredWidth = (width - wz8Var.getMeasuredWidth()) / 2;
        wz8Var.layout(measuredWidth, c, wz8Var.getMeasuredWidth() + measuredWidth, wz8Var.getMeasuredHeight() + c);
        j57 j57Var = m57Var.n;
        j57Var.layout(wz8Var.getLeft(), wz8Var.getTop(), wz8Var.getRight(), j57Var.getMeasuredHeight() + wz8Var.getTop());
        int v = io9.v(12.0f, wz8Var.getMeasuredHeight(), c);
        TextView textView = m57Var.d;
        textView.layout(pl.M(16.0f) + wz8Var.getLeft(), v, wz8Var.getRight() - pl.M(16.0f), textView.getMeasuredHeight() + v);
        int measuredHeight = textView.getMeasuredHeight() + v;
        TextView textView2 = m57Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int M = pl.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = pl.M(12.0f) + measuredHeight;
        m57Var.c.setBounds(wz8Var.getLeft() - i6, wz8Var.getTop() - i5, wz8Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((wz8Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, wz8Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int M3 = pl.M(6.0f);
        RectF rectF = this.c;
        rectF.set(wz8Var.getLeft(), wz8Var.getTop(), wz8Var.getRight(), wz8Var.getTop() + (M3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, wz8Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (pl.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        m57 m57Var = this.e;
        wz8 wz8Var = m57Var.h;
        wz8Var.measure(makeMeasureSpec, makeMeasureSpec);
        m57Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (pl.M(16.0f) << 1), 1073741824);
        m57Var.d.measure(makeMeasureSpec2, 0);
        m57Var.e.measure(makeMeasureSpec2, 0);
        m57Var.f.measure(View.MeasureSpec.makeMeasureSpec(wz8Var.getMeasuredWidth() + (m57Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = pl.q;
        int i5 = point.x;
        int i6 = point.y;
        m57 m57Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                m57Var.f();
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
