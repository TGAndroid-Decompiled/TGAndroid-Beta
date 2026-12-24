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
public final class oe7 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final pe7 e;

    public oe7(pe7 pe7Var, Context context) {
        super(context);
        this.e = pe7Var;
        this.a = new GestureDetector(getContext(), new js3(this, (byte) 1));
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
        pe7 pe7Var = this.e;
        int i5 = pe7Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = pe7Var.f;
        int i6 = pe7Var.b;
        int c = (height - pe7Var.c()) / 2;
        int width = getWidth();
        pa9 pa9Var = pe7Var.h;
        int measuredWidth = (width - pa9Var.getMeasuredWidth()) / 2;
        pa9Var.layout(measuredWidth, c, pa9Var.getMeasuredWidth() + measuredWidth, pa9Var.getMeasuredHeight() + c);
        me7 me7Var = pe7Var.n;
        me7Var.layout(pa9Var.getLeft(), pa9Var.getTop(), pa9Var.getRight(), me7Var.getMeasuredHeight() + pa9Var.getTop());
        int w = dg9.w(12.0f, pa9Var.getMeasuredHeight(), c);
        TextView textView = pe7Var.d;
        textView.layout(cn.M(16.0f) + pa9Var.getLeft(), w, pa9Var.getRight() - cn.M(16.0f), textView.getMeasuredHeight() + w);
        int measuredHeight = textView.getMeasuredHeight() + w;
        TextView textView2 = pe7Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int M = cn.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = cn.M(12.0f) + measuredHeight;
        pe7Var.c.setBounds(pa9Var.getLeft() - i6, pa9Var.getTop() - i5, pa9Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((pa9Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, pa9Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int M3 = cn.M(6.0f);
        RectF rectF = this.c;
        rectF.set(pa9Var.getLeft(), pa9Var.getTop(), pa9Var.getRight(), pa9Var.getTop() + (M3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, pa9Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (cn.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        pe7 pe7Var = this.e;
        pa9 pa9Var = pe7Var.h;
        pa9Var.measure(makeMeasureSpec, makeMeasureSpec);
        pe7Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (cn.M(16.0f) << 1), 1073741824);
        pe7Var.d.measure(makeMeasureSpec2, 0);
        pe7Var.e.measure(makeMeasureSpec2, 0);
        pe7Var.f.measure(View.MeasureSpec.makeMeasureSpec(pa9Var.getMeasuredWidth() + (pe7Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = cn.q;
        int i5 = point.x;
        int i6 = point.y;
        pe7 pe7Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                pe7Var.f();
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
