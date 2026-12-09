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
public final class v67 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final w67 e;

    public v67(w67 w67Var, Context context) {
        super(context);
        this.e = w67Var;
        this.a = new GestureDetector(getContext(), new eo3(this, (byte) 1));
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
        w67 w67Var = this.e;
        int i5 = w67Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = w67Var.f;
        int i6 = w67Var.b;
        int c = (height - w67Var.c()) / 2;
        int width = getWidth();
        p19 p19Var = w67Var.h;
        int measuredWidth = (width - p19Var.getMeasuredWidth()) / 2;
        p19Var.layout(measuredWidth, c, p19Var.getMeasuredWidth() + measuredWidth, p19Var.getMeasuredHeight() + c);
        t67 t67Var = w67Var.n;
        t67Var.layout(p19Var.getLeft(), p19Var.getTop(), p19Var.getRight(), t67Var.getMeasuredHeight() + p19Var.getTop());
        int w = op9.w(12.0f, p19Var.getMeasuredHeight(), c);
        TextView textView = w67Var.d;
        textView.layout(bm.M(16.0f) + p19Var.getLeft(), w, p19Var.getRight() - bm.M(16.0f), textView.getMeasuredHeight() + w);
        int measuredHeight = textView.getMeasuredHeight() + w;
        TextView textView2 = w67Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int M = bm.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = bm.M(12.0f) + measuredHeight;
        w67Var.c.setBounds(p19Var.getLeft() - i6, p19Var.getTop() - i5, p19Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((p19Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, p19Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int M3 = bm.M(6.0f);
        RectF rectF = this.c;
        rectF.set(p19Var.getLeft(), p19Var.getTop(), p19Var.getRight(), p19Var.getTop() + (M3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, p19Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (bm.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        w67 w67Var = this.e;
        p19 p19Var = w67Var.h;
        p19Var.measure(makeMeasureSpec, makeMeasureSpec);
        w67Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (bm.M(16.0f) << 1), 1073741824);
        w67Var.d.measure(makeMeasureSpec2, 0);
        w67Var.e.measure(makeMeasureSpec2, 0);
        w67Var.f.measure(View.MeasureSpec.makeMeasureSpec(p19Var.getMeasuredWidth() + (w67Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = bm.q;
        int i5 = point.x;
        int i6 = point.y;
        w67 w67Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                w67Var.f();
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
