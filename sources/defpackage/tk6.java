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
public final class tk6 extends ViewGroup {
    public int H;
    public boolean I;
    public final uk6 J;
    public final long a;
    public boolean b;
    public long c;
    public final ImageReceiver d;
    public final TextView e;
    public final vt3 f;
    public final Paint h;
    public final hn n;
    public final hn r;
    public final RectF s;
    private final Path w;
    public int x;
    public int y;

    public tk6(uk6 uk6Var, Context context, long j) {
        super(context);
        this.J = uk6Var;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        Paint paint = new Paint(1);
        this.h = paint;
        i83 i83Var = i83.h;
        this.n = new hn(this, 0L, 320L, i83Var);
        this.r = new hn(this, 0L, 320L, i83Var);
        this.s = new RectF();
        this.w = new Path();
        this.a = j;
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setIncludeFontPadding(false);
        addView(textView);
        vt3 vt3Var = new vt3(textView);
        this.f = vt3Var;
        vt3Var.c(-9717249, -1, true);
        imageReceiver.p0(cm.M(11.0f));
        paint.setColor(-13946053);
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = false;
        float e = this.n.e(false, this.y);
        float e2 = this.r.e(false, this.H);
        RectF rectF = this.s;
        float f = 0.0f;
        rectF.set(0.0f, 0.0f, e, e2);
        this.w.rewind();
        this.w.addRoundRect(rectF, cm.M(14.0f), cm.M(14.0f), Path.Direction.CW);
        canvas.drawPath(this.w, this.h);
        if (Build.VERSION.SDK_INT >= 29) {
            uk6 uk6Var = this.J;
            if (uk6Var.b != null && canvas.isHardwareAccelerated()) {
                View view = this;
                float f2 = 0.0f;
                while (true) {
                    if (view != uk6Var.d) {
                        f += view.getX();
                        f2 += view.getY();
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
                    canvas.translate(-f, -f2);
                    float f3 = uk6Var.c;
                    canvas.scale(f3, f3);
                    canvas.drawRenderNode(uk6Var.b);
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
        int M = cm.M(19.0f);
        int i5 = 0;
        if (layout != null && layout.getLineCount() > 0) {
            i5 = layout.getLineBaseline(0);
        }
        int i6 = M - i5;
        textView.layout(cm.M(32.0f), i6, textView.getMeasuredWidth() + cm.M(32.0f), textView.getMeasuredHeight() + i6);
        this.d.h0(cm.M(4.0f), cm.M(3.0f), cm.M(22.0f), cm.M(22.0f));
        setPivotX(0.0f);
        setPivotY(i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, size - cm.M(44.0f)), Integer.MIN_VALUE);
        TextView textView = this.e;
        textView.measure(makeMeasureSpec, 0);
        this.y = cm.M(44.0f) + textView.getMeasuredWidth();
        int c = ny6.c(8.0f, textView.getMeasuredHeight(), cm.M(28.0f));
        this.H = c;
        setMeasuredDimension(size, c);
        if (!this.I) {
            this.I = true;
            this.n.e(true, this.y);
            this.r.e(true, this.H);
        }
        invalidate();
    }
}
