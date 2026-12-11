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
public final class j67 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final k67 e;

    public j67(k67 k67Var, Context context) {
        super(context);
        this.e = k67Var;
        this.a = new GestureDetector(getContext(), new do3(this, (byte) 1));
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
        k67 k67Var = this.e;
        int i5 = k67Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = k67Var.f;
        int i6 = k67Var.b;
        int c = (height - k67Var.c()) / 2;
        int width = getWidth();
        e19 e19Var = k67Var.h;
        int measuredWidth = (width - e19Var.getMeasuredWidth()) / 2;
        e19Var.layout(measuredWidth, c, e19Var.getMeasuredWidth() + measuredWidth, e19Var.getMeasuredHeight() + c);
        h67 h67Var = k67Var.n;
        h67Var.layout(e19Var.getLeft(), e19Var.getTop(), e19Var.getRight(), h67Var.getMeasuredHeight() + e19Var.getTop());
        int w = gp9.w(12.0f, e19Var.getMeasuredHeight(), c);
        TextView textView = k67Var.d;
        textView.layout(am.M(16.0f) + e19Var.getLeft(), w, e19Var.getRight() - am.M(16.0f), textView.getMeasuredHeight() + w);
        int measuredHeight = textView.getMeasuredHeight() + w;
        TextView textView2 = k67Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int M = am.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = am.M(12.0f) + measuredHeight;
        k67Var.c.setBounds(e19Var.getLeft() - i6, e19Var.getTop() - i5, e19Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((e19Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, e19Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int M3 = am.M(6.0f);
        RectF rectF = this.c;
        rectF.set(e19Var.getLeft(), e19Var.getTop(), e19Var.getRight(), e19Var.getTop() + (M3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, e19Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (am.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        k67 k67Var = this.e;
        e19 e19Var = k67Var.h;
        e19Var.measure(makeMeasureSpec, makeMeasureSpec);
        k67Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (am.M(16.0f) << 1), 1073741824);
        k67Var.d.measure(makeMeasureSpec2, 0);
        k67Var.e.measure(makeMeasureSpec2, 0);
        k67Var.f.measure(View.MeasureSpec.makeMeasureSpec(e19Var.getMeasuredWidth() + (k67Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = am.q;
        int i5 = point.x;
        int i6 = point.y;
        k67 k67Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                k67Var.f();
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
