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
public final class ad7 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final bd7 e;

    public ad7(bd7 bd7Var, Context context) {
        super(context);
        this.e = bd7Var;
        this.a = new GestureDetector(getContext(), new fr3(this, (byte) 1));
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
        bd7 bd7Var = this.e;
        int i5 = bd7Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = bd7Var.f;
        int i6 = bd7Var.b;
        int c = (height - bd7Var.c()) / 2;
        int width = getWidth();
        f99 f99Var = bd7Var.h;
        int measuredWidth = (width - f99Var.getMeasuredWidth()) / 2;
        f99Var.layout(measuredWidth, c, f99Var.getMeasuredWidth() + measuredWidth, f99Var.getMeasuredHeight() + c);
        yc7 yc7Var = bd7Var.n;
        yc7Var.layout(f99Var.getLeft(), f99Var.getTop(), f99Var.getRight(), yc7Var.getMeasuredHeight() + f99Var.getTop());
        int w = le9.w(12.0f, f99Var.getMeasuredHeight(), c);
        TextView textView = bd7Var.d;
        textView.layout(cm.M(16.0f) + f99Var.getLeft(), w, f99Var.getRight() - cm.M(16.0f), textView.getMeasuredHeight() + w);
        int measuredHeight = textView.getMeasuredHeight() + w;
        TextView textView2 = bd7Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int M = cm.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = cm.M(12.0f) + measuredHeight;
        bd7Var.c.setBounds(f99Var.getLeft() - i6, f99Var.getTop() - i5, f99Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((f99Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, f99Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int M3 = cm.M(6.0f);
        RectF rectF = this.c;
        rectF.set(f99Var.getLeft(), f99Var.getTop(), f99Var.getRight(), f99Var.getTop() + (M3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, f99Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (cm.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        bd7 bd7Var = this.e;
        f99 f99Var = bd7Var.h;
        f99Var.measure(makeMeasureSpec, makeMeasureSpec);
        bd7Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (cm.M(16.0f) << 1), 1073741824);
        bd7Var.d.measure(makeMeasureSpec2, 0);
        bd7Var.e.measure(makeMeasureSpec2, 0);
        bd7Var.f.measure(View.MeasureSpec.makeMeasureSpec(f99Var.getMeasuredWidth() + (bd7Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = cm.q;
        int i5 = point.x;
        int i6 = point.y;
        bd7 bd7Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                bd7Var.f();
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
