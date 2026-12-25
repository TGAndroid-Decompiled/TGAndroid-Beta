package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
public final class ph9 extends FrameLayout implements w6c {
    public final le0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final dl2 e;
    private final Path f;
    public final Paint h;
    public final z6c n;
    public final int[] r;
    public boolean s;

    public ph9(Context context, z6c z6cVar) {
        super(context);
        float f;
        float f2;
        float f3;
        float f4;
        this.a = new le0((z6c) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = z6cVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        f8c.X(textView, d7c.A6, z6cVar);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 16.0f);
        boolean z = uo6.a0;
        if (z) {
            f = 40.0f;
        } else {
            f = 78.0f;
        }
        if (z) {
            f2 = 78.0f;
        } else {
            f2 = 40.0f;
        }
        addView(textView, eff.d(-1, -2.0f, 7, f, 10.33f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        f8c.X(textView2, d7c.t6, z6cVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = uo6.a0;
        if (z2) {
            f3 = 40.0f;
        } else {
            f3 = 78.0f;
        }
        if (z2) {
            f4 = 78.0f;
        } else {
            f4 = 40.0f;
        }
        addView(textView2, eff.d(-1, -2.0f, 7, f3, 32.0f, f4, 0.0f));
        dl2 dl2Var = new dl2(21, z6cVar, getContext());
        this.e = dl2Var;
        dl2Var.b(-1, d7c.X5, d7c.e7);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(3);
        addView(dl2Var, eff.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (uo6.a0) {
            M = getMeasuredWidth() - cn.M(65.0f);
        } else {
            M = cn.M(9.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(f2, cn.M(11.33f), cn.M(56.0f), cn.M(56.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint V0 = d7c.V0(this.n);
            if (V0 == null) {
                V0 = d7c.h0;
            }
            Paint paint = V0;
            float f3 = 78.0f;
            if (uo6.a0) {
                f = 0.0f;
            } else {
                f = 78.0f;
            }
            float M2 = cn.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!uo6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - cn.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float measuredWidth;
        int i3;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(78.0f) + (this.s ? 1 : 0), 1073741824));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(cn.O(1.66f));
        paint.setColor(d7c.q1(0.85f, d7c.u0(d7c.t6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (uo6.a0) {
            measuredWidth = cn.O(29.66f);
        } else {
            measuredWidth = getMeasuredWidth() - cn.O(24.33f);
        }
        this.f.moveTo(measuredWidth, measuredHeight - cn.O(5.66f));
        Path path = this.f;
        if (uo6.a0) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        path.lineTo((cn.O(5.33f) * i3) + measuredWidth, measuredHeight);
        this.f.lineTo(measuredWidth, cn.O(5.66f) + measuredHeight);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setColor(d7c.q1(0.85f, d7c.u0(d7c.t6, this.n)));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
