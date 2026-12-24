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
public final class bg6 extends ViewGroup {
    public int E;
    public boolean F;
    public final cg6 G;
    public final long a;
    public boolean b;
    public long c;
    public final ImageReceiver d;
    public final TextView e;
    public final kr3 f;
    public final Paint h;
    public final gn n;
    public final gn r;
    public final RectF s;
    private final Path w;
    public int x;
    public int y;

    public bg6(cg6 cg6Var, Context context, long j) {
        super(context);
        this.G = cg6Var;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        Paint paint = new Paint(1);
        this.h = paint;
        a73 a73Var = a73.h;
        this.n = new gn(this, 0L, 320L, a73Var);
        this.r = new gn(this, 0L, 320L, a73Var);
        this.s = new RectF();
        this.w = new Path();
        this.a = j;
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setIncludeFontPadding(false);
        addView(textView);
        kr3 kr3Var = new kr3(textView);
        this.f = kr3Var;
        kr3Var.c(-9717249, -1, true);
        imageReceiver.o0(bm.M(11.0f));
        paint.setColor(-13946053);
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = false;
        float f = this.n.f(false, this.y);
        float f2 = this.r.f(false, this.E);
        RectF rectF = this.s;
        float f3 = 0.0f;
        rectF.set(0.0f, 0.0f, f, f2);
        this.w.rewind();
        this.w.addRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), Path.Direction.CW);
        canvas.drawPath(this.w, this.h);
        if (Build.VERSION.SDK_INT >= 29) {
            cg6 cg6Var = this.G;
            if (cg6Var.b != null && canvas.isHardwareAccelerated()) {
                View view = this;
                float f4 = 0.0f;
                while (true) {
                    if (view != cg6Var.d) {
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
                    float f5 = cg6Var.c;
                    canvas.scale(f5, f5);
                    canvas.drawRenderNode(cg6Var.b);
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
        int M = bm.M(19.0f);
        int i5 = 0;
        if (layout != null && layout.getLineCount() > 0) {
            i5 = layout.getLineBaseline(0);
        }
        int i6 = M - i5;
        textView.layout(bm.M(32.0f), i6, textView.getMeasuredWidth() + bm.M(32.0f), textView.getMeasuredHeight() + i6);
        this.d.g0(bm.M(4.0f), bm.M(3.0f), bm.M(22.0f), bm.M(22.0f));
        setPivotX(0.0f);
        setPivotY(i4 - i2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, size - bm.M(44.0f)), Integer.MIN_VALUE);
        TextView textView = this.e;
        textView.measure(makeMeasureSpec, 0);
        this.y = bm.M(44.0f) + textView.getMeasuredWidth();
        int e = j47.e(8.0f, textView.getMeasuredHeight(), bm.M(28.0f));
        this.E = e;
        setMeasuredDimension(size, e);
        if (!this.F) {
            this.F = true;
            this.n.f(true, this.y);
            this.r.f(true, this.E);
        }
        invalidate();
    }
}
