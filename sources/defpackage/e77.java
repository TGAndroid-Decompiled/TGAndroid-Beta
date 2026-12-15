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
public final class e77 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final f77 e;

    public e77(f77 f77Var, Context context) {
        super(context);
        this.e = f77Var;
        this.a = new GestureDetector(getContext(), new qo3(this, (byte) 1));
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
        f77 f77Var = this.e;
        int i5 = f77Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = f77Var.f;
        int i6 = f77Var.b;
        int c = (height - f77Var.c()) / 2;
        int width = getWidth();
        h29 h29Var = f77Var.h;
        int measuredWidth = (width - h29Var.getMeasuredWidth()) / 2;
        h29Var.layout(measuredWidth, c, h29Var.getMeasuredWidth() + measuredWidth, h29Var.getMeasuredHeight() + c);
        c77 c77Var = f77Var.n;
        c77Var.layout(h29Var.getLeft(), h29Var.getTop(), h29Var.getRight(), c77Var.getMeasuredHeight() + h29Var.getTop());
        int v = ms9.v(12.0f, h29Var.getMeasuredHeight(), c);
        TextView textView = f77Var.d;
        textView.layout(bm.M(16.0f) + h29Var.getLeft(), v, h29Var.getRight() - bm.M(16.0f), textView.getMeasuredHeight() + v);
        int measuredHeight = textView.getMeasuredHeight() + v;
        TextView textView2 = f77Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int M = bm.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = bm.M(12.0f) + measuredHeight;
        f77Var.c.setBounds(h29Var.getLeft() - i6, h29Var.getTop() - i5, h29Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((h29Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, h29Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int M3 = bm.M(6.0f);
        RectF rectF = this.c;
        rectF.set(h29Var.getLeft(), h29Var.getTop(), h29Var.getRight(), h29Var.getTop() + (M3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, h29Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (bm.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        f77 f77Var = this.e;
        h29 h29Var = f77Var.h;
        h29Var.measure(makeMeasureSpec, makeMeasureSpec);
        f77Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (bm.M(16.0f) << 1), 1073741824);
        f77Var.d.measure(makeMeasureSpec2, 0);
        f77Var.e.measure(makeMeasureSpec2, 0);
        f77Var.f.measure(View.MeasureSpec.makeMeasureSpec(h29Var.getMeasuredWidth() + (f77Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = bm.q;
        int i5 = point.x;
        int i6 = point.y;
        f77 f77Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                f77Var.f();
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
