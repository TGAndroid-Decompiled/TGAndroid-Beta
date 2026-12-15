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
public final class h77 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final i77 e;

    public h77(i77 i77Var, Context context) {
        super(context);
        this.e = i77Var;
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
        i77 i77Var = this.e;
        int i5 = i77Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = i77Var.f;
        int i6 = i77Var.b;
        int c = (height - i77Var.c()) / 2;
        int width = getWidth();
        k29 k29Var = i77Var.h;
        int measuredWidth = (width - k29Var.getMeasuredWidth()) / 2;
        k29Var.layout(measuredWidth, c, k29Var.getMeasuredWidth() + measuredWidth, k29Var.getMeasuredHeight() + c);
        f77 f77Var = i77Var.n;
        f77Var.layout(k29Var.getLeft(), k29Var.getTop(), k29Var.getRight(), f77Var.getMeasuredHeight() + k29Var.getTop());
        int v = ps9.v(12.0f, k29Var.getMeasuredHeight(), c);
        TextView textView = i77Var.d;
        textView.layout(bm.M(16.0f) + k29Var.getLeft(), v, k29Var.getRight() - bm.M(16.0f), textView.getMeasuredHeight() + v);
        int measuredHeight = textView.getMeasuredHeight() + v;
        TextView textView2 = i77Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int M = bm.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = bm.M(12.0f) + measuredHeight;
        i77Var.c.setBounds(k29Var.getLeft() - i6, k29Var.getTop() - i5, k29Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((k29Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, k29Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int M3 = bm.M(6.0f);
        RectF rectF = this.c;
        rectF.set(k29Var.getLeft(), k29Var.getTop(), k29Var.getRight(), k29Var.getTop() + (M3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, k29Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (bm.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        i77 i77Var = this.e;
        k29 k29Var = i77Var.h;
        k29Var.measure(makeMeasureSpec, makeMeasureSpec);
        i77Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (bm.M(16.0f) << 1), 1073741824);
        i77Var.d.measure(makeMeasureSpec2, 0);
        i77Var.e.measure(makeMeasureSpec2, 0);
        i77Var.f.measure(View.MeasureSpec.makeMeasureSpec(k29Var.getMeasuredWidth() + (i77Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = bm.q;
        int i5 = point.x;
        int i6 = point.y;
        i77 i77Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                i77Var.f();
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
