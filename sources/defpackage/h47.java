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
public final class h47 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final i47 e;

    public h47(i47 i47Var, Context context) {
        super(context);
        this.e = i47Var;
        this.a = new GestureDetector(getContext(), new dn3(this, (byte) 1));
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
        i47 i47Var = this.e;
        int i5 = i47Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = i47Var.f;
        int i6 = i47Var.b;
        int c = (height - i47Var.c()) / 2;
        int width = getWidth();
        wx8 wx8Var = i47Var.h;
        int measuredWidth = (width - wx8Var.getMeasuredWidth()) / 2;
        wx8Var.layout(measuredWidth, c, wx8Var.getMeasuredWidth() + measuredWidth, wx8Var.getMeasuredHeight() + c);
        f47 f47Var = i47Var.n;
        f47Var.layout(wx8Var.getLeft(), wx8Var.getTop(), wx8Var.getRight(), f47Var.getMeasuredHeight() + wx8Var.getTop());
        int v = mm9.v(12.0f, wx8Var.getMeasuredHeight(), c);
        TextView textView = i47Var.d;
        textView.layout(gl.M(16.0f) + wx8Var.getLeft(), v, wx8Var.getRight() - gl.M(16.0f), textView.getMeasuredHeight() + v);
        int measuredHeight = textView.getMeasuredHeight() + v;
        TextView textView2 = i47Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int M = gl.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = gl.M(12.0f) + measuredHeight;
        i47Var.c.setBounds(wx8Var.getLeft() - i6, wx8Var.getTop() - i5, wx8Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((wx8Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, wx8Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int M3 = gl.M(6.0f);
        RectF rectF = this.c;
        rectF.set(wx8Var.getLeft(), wx8Var.getTop(), wx8Var.getRight(), wx8Var.getTop() + (M3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, wx8Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (gl.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        i47 i47Var = this.e;
        wx8 wx8Var = i47Var.h;
        wx8Var.measure(makeMeasureSpec, makeMeasureSpec);
        i47Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (gl.M(16.0f) << 1), 1073741824);
        i47Var.d.measure(makeMeasureSpec2, 0);
        i47Var.e.measure(makeMeasureSpec2, 0);
        i47Var.f.measure(View.MeasureSpec.makeMeasureSpec(wx8Var.getMeasuredWidth() + (i47Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = gl.q;
        int i5 = point.x;
        int i6 = point.y;
        i47 i47Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                i47Var.f();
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
