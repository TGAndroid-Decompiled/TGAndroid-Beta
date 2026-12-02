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
public final class a57 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final b57 e;

    public a57(b57 b57Var, Context context) {
        super(context);
        this.e = b57Var;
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
        b57 b57Var = this.e;
        int i5 = b57Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = b57Var.f;
        int i6 = b57Var.b;
        int c = (height - b57Var.c()) / 2;
        int width = getWidth();
        oy8 oy8Var = b57Var.h;
        int measuredWidth = (width - oy8Var.getMeasuredWidth()) / 2;
        oy8Var.layout(measuredWidth, c, oy8Var.getMeasuredWidth() + measuredWidth, oy8Var.getMeasuredHeight() + c);
        y47 y47Var = b57Var.n;
        y47Var.layout(oy8Var.getLeft(), oy8Var.getTop(), oy8Var.getRight(), y47Var.getMeasuredHeight() + oy8Var.getTop());
        int w = dn9.w(12.0f, oy8Var.getMeasuredHeight(), c);
        TextView textView = b57Var.d;
        textView.layout(ol.M(16.0f) + oy8Var.getLeft(), w, oy8Var.getRight() - ol.M(16.0f), textView.getMeasuredHeight() + w);
        int measuredHeight = textView.getMeasuredHeight() + w;
        TextView textView2 = b57Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int M = ol.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = ol.M(12.0f) + measuredHeight;
        b57Var.c.setBounds(oy8Var.getLeft() - i6, oy8Var.getTop() - i5, oy8Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((oy8Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, oy8Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int M3 = ol.M(6.0f);
        RectF rectF = this.c;
        rectF.set(oy8Var.getLeft(), oy8Var.getTop(), oy8Var.getRight(), oy8Var.getTop() + (M3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, oy8Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (ol.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        b57 b57Var = this.e;
        oy8 oy8Var = b57Var.h;
        oy8Var.measure(makeMeasureSpec, makeMeasureSpec);
        b57Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (ol.M(16.0f) << 1), 1073741824);
        b57Var.d.measure(makeMeasureSpec2, 0);
        b57Var.e.measure(makeMeasureSpec2, 0);
        b57Var.f.measure(View.MeasureSpec.makeMeasureSpec(oy8Var.getMeasuredWidth() + (b57Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = ol.q;
        int i5 = point.x;
        int i6 = point.y;
        b57 b57Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                b57Var.f();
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
