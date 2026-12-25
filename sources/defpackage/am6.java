package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class am6 extends ViewGroup {
    public int H;
    public boolean I;
    public final bm6 J;
    public final long a;
    public boolean b;
    public long c;
    public final ImageReceiver d;
    public final TextView e;
    public final av3 f;
    public final Paint h;
    public final io n;
    public final io r;
    public final RectF s;
    private final Path w;
    public int x;
    public int y;

    public am6(bm6 bm6Var, Context context, long j) {
        super(context);
        this.J = bm6Var;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        Paint paint = new Paint(1);
        this.h = paint;
        k93 k93Var = k93.h;
        this.n = new io(this, 0L, 320L, k93Var);
        this.r = new io(this, 0L, 320L, k93Var);
        this.s = new RectF();
        this.w = new Path();
        this.a = j;
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setIncludeFontPadding(false);
        addView(textView);
        av3 av3Var = new av3(textView);
        this.f = av3Var;
        av3Var.c(-9717249, -1, true);
        imageReceiver.p0(cn.M(11.0f));
        paint.setColor(-13946053);
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = false;
        float f = this.n.f(false, this.y);
        float f2 = this.r.f(false, this.H);
        RectF rectF = this.s;
        float f3 = 0.0f;
        rectF.set(0.0f, 0.0f, f, f2);
        this.w.rewind();
        this.w.addRoundRect(rectF, cn.M(14.0f), cn.M(14.0f), Path.Direction.CW);
        canvas.drawPath(this.w, this.h);
        if (Build.VERSION.SDK_INT >= 29) {
            bm6 bm6Var = this.J;
            if (bm6Var.b != null && canvas.isHardwareAccelerated()) {
                View view = this;
                float f4 = 0.0f;
                while (true) {
                    if (view != bm6Var.d) {
                        f3 += view.getX();
                        f4 += view.getY();
                        ViewParent parent = view.getParent();
                        if (!(parent instanceof View)) {
                            break;
                        }
                        view = (View) parent;
                    } else {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    canvas.save();
                    canvas.clipPath(this.w);
                    canvas.translate(-f3, -f4);
                    float f5 = bm6Var.c;
                    canvas.scale(f5, f5);
                    canvas.drawRenderNode(bm6Var.b);
                    canvas.restore();
                }
            }
        }
        canvas.save();
        canvas.clipPath(this.w);
        super.dispatchDraw(canvas);
        canvas.restore();
        this.d.g(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextView textView = this.e;
        Layout layout = textView.getLayout();
        int M = cn.M(19.0f);
        int i5 = 0;
        if (layout != null && layout.getLineCount() > 0) {
            i5 = layout.getLineBaseline(0);
        }
        int i6 = M - i5;
        textView.layout(cn.M(32.0f), i6, textView.getMeasuredWidth() + cn.M(32.0f), textView.getMeasuredHeight() + i6);
        this.d.h0(cn.M(4.0f), cn.M(3.0f), cn.M(22.0f), cn.M(22.0f));
        setPivotX(0.0f);
        setPivotY(i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, size - cn.M(44.0f)), Integer.MIN_VALUE);
        TextView textView = this.e;
        textView.measure(makeMeasureSpec, 0);
        this.y = cn.M(44.0f) + textView.getMeasuredWidth();
        int d = jz6.d(8.0f, textView.getMeasuredHeight(), cn.M(28.0f));
        this.H = d;
        setMeasuredDimension(size, d);
        if (!this.I) {
            this.I = true;
            this.n.f(true, this.y);
            this.r.f(true, this.H);
        }
        invalidate();
    }
}
