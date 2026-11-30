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
public final class g27 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final h27 e;

    public g27(h27 h27Var, Context context) {
        super(context);
        this.e = h27Var;
        this.a = new GestureDetector(getContext(), new im3(this, (byte) 1));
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
        h27 h27Var = this.e;
        int i5 = h27Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = h27Var.f;
        int i6 = h27Var.b;
        int c = (height - h27Var.c()) / 2;
        int width = getWidth();
        kv8 kv8Var = h27Var.h;
        int measuredWidth = (width - kv8Var.getMeasuredWidth()) / 2;
        kv8Var.layout(measuredWidth, c, kv8Var.getMeasuredWidth() + measuredWidth, kv8Var.getMeasuredHeight() + c);
        e27 e27Var = h27Var.n;
        e27Var.layout(kv8Var.getLeft(), kv8Var.getTop(), kv8Var.getRight(), e27Var.getMeasuredHeight() + kv8Var.getTop());
        int w = ck9.w(12.0f, kv8Var.getMeasuredHeight(), c);
        TextView textView = h27Var.d;
        textView.layout(gl.M(16.0f) + kv8Var.getLeft(), w, kv8Var.getRight() - gl.M(16.0f), textView.getMeasuredHeight() + w);
        int measuredHeight = textView.getMeasuredHeight() + w;
        TextView textView2 = h27Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int M = gl.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = gl.M(12.0f) + measuredHeight;
        h27Var.c.setBounds(kv8Var.getLeft() - i6, kv8Var.getTop() - i5, kv8Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((kv8Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, kv8Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int M3 = gl.M(6.0f);
        RectF rectF = this.c;
        rectF.set(kv8Var.getLeft(), kv8Var.getTop(), kv8Var.getRight(), kv8Var.getTop() + (M3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, kv8Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (gl.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        h27 h27Var = this.e;
        kv8 kv8Var = h27Var.h;
        kv8Var.measure(makeMeasureSpec, makeMeasureSpec);
        h27Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (gl.M(16.0f) << 1), 1073741824);
        h27Var.d.measure(makeMeasureSpec2, 0);
        h27Var.e.measure(makeMeasureSpec2, 0);
        h27Var.f.measure(View.MeasureSpec.makeMeasureSpec(kv8Var.getMeasuredWidth() + (h27Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = gl.q;
        int i5 = point.x;
        int i6 = point.y;
        h27 h27Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                h27Var.f();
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
