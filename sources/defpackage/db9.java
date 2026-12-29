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
public final class db9 extends FrameLayout implements rle {
    public final sd0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final ki2 e;
    private final Path f;
    public final Paint h;
    public final ule n;
    public final int[] r;
    public boolean s;

    public db9(Context context, ule uleVar) {
        super(context);
        float f;
        float f2;
        float f3;
        float f4;
        this.a = new sd0((ule) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = uleVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        ane.X(textView, yle.A6, uleVar);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 16.0f);
        boolean z = fj6.a0;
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
        addView(textView, euh.d(-1, -2.0f, 7, f, 10.33f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        ane.X(textView2, yle.t6, uleVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = fj6.a0;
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
        addView(textView2, euh.d(-1, -2.0f, 7, f3, 32.0f, f4, 0.0f));
        ki2 ki2Var = new ki2(21, uleVar, getContext());
        this.e = ki2Var;
        ki2Var.b(-1, yle.X5, yle.e7);
        ki2Var.setDrawUnchecked(false);
        ki2Var.setDrawBackgroundAsArc(3);
        addView(ki2Var, euh.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (fj6.a0) {
            M = getMeasuredWidth() - nm.M(65.0f);
        } else {
            M = nm.M(9.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(f2, nm.M(11.33f), nm.M(56.0f), nm.M(56.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint V0 = yle.V0(this.n);
            if (V0 == null) {
                V0 = yle.h0;
            }
            Paint paint = V0;
            float f3 = 78.0f;
            if (fj6.a0) {
                f = 0.0f;
            } else {
                f = 78.0f;
            }
            float M2 = nm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!fj6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - nm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float measuredWidth;
        int i3;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(78.0f) + (this.s ? 1 : 0), 1073741824));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(nm.O(1.66f));
        paint.setColor(yle.q1(0.85f, yle.u0(yle.t6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (fj6.a0) {
            measuredWidth = nm.O(29.66f);
        } else {
            measuredWidth = getMeasuredWidth() - nm.O(24.33f);
        }
        this.f.moveTo(measuredWidth, measuredHeight - nm.O(5.66f));
        Path path = this.f;
        if (fj6.a0) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        path.lineTo((nm.O(5.33f) * i3) + measuredWidth, measuredHeight);
        this.f.lineTo(measuredWidth, nm.O(5.66f) + measuredHeight);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setColor(yle.q1(0.85f, yle.u0(yle.t6, this.n)));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
