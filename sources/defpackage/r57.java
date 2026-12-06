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
public final class r57 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final s57 e;

    public r57(s57 s57Var, Context context) {
        super(context);
        this.e = s57Var;
        this.a = new GestureDetector(getContext(), new bo3(this, (byte) 1));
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
        s57 s57Var = this.e;
        int i5 = s57Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s57Var.f;
        int i6 = s57Var.b;
        int c = (height - s57Var.c()) / 2;
        int width = getWidth();
        g09 g09Var = s57Var.h;
        int measuredWidth = (width - g09Var.getMeasuredWidth()) / 2;
        g09Var.layout(measuredWidth, c, g09Var.getMeasuredWidth() + measuredWidth, g09Var.getMeasuredHeight() + c);
        p57 p57Var = s57Var.n;
        p57Var.layout(g09Var.getLeft(), g09Var.getTop(), g09Var.getRight(), p57Var.getMeasuredHeight() + g09Var.getTop());
        int w = to9.w(12.0f, g09Var.getMeasuredHeight(), c);
        TextView textView = s57Var.d;
        textView.layout(ul.M(16.0f) + g09Var.getLeft(), w, g09Var.getRight() - ul.M(16.0f), textView.getMeasuredHeight() + w);
        int measuredHeight = textView.getMeasuredHeight() + w;
        TextView textView2 = s57Var.e;
        int i7 = 8;
        if (textView2.getVisibility() != 8) {
            int M = ul.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = ul.M(12.0f) + measuredHeight;
        s57Var.c.setBounds(g09Var.getLeft() - i6, g09Var.getTop() - i5, g09Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((g09Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, g09Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4) {
            i7 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(i7);
        int M3 = ul.M(6.0f);
        RectF rectF = this.c;
        rectF.set(g09Var.getLeft(), g09Var.getTop(), g09Var.getRight(), g09Var.getTop() + (M3 << 1));
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, g09Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (ul.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE);
        s57 s57Var = this.e;
        g09 g09Var = s57Var.h;
        g09Var.measure(makeMeasureSpec, makeMeasureSpec);
        s57Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (ul.M(16.0f) << 1), 1073741824);
        s57Var.d.measure(makeMeasureSpec2, 0);
        s57Var.e.measure(makeMeasureSpec2, 0);
        s57Var.f.measure(View.MeasureSpec.makeMeasureSpec(g09Var.getMeasuredWidth() + (s57Var.b << 1), Integer.MIN_VALUE), 0);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = ul.q;
        int i5 = point.x;
        int i6 = point.y;
        s57 s57Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i != i3 && i2 != i4) {
            if (!this.d) {
                s57Var.f();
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
