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
public final class vg9 extends FrameLayout implements c6c {
    public final ld0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final ck2 e;
    private final Path f;
    public final Paint h;
    public final f6c n;
    public final int[] r;
    public boolean s;

    public vg9(Context context, f6c f6cVar) {
        super(context);
        float f;
        float f2;
        float f3;
        float f4;
        this.a = new ld0((f6c) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = f6cVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        m7c.X(textView, j6c.A6, f6cVar);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 16.0f);
        boolean z = on6.a0;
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
        addView(textView, zdf.d(-1, -2.0f, 7, f, 10.33f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        m7c.X(textView2, j6c.t6, f6cVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = on6.a0;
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
        addView(textView2, zdf.d(-1, -2.0f, 7, f3, 32.0f, f4, 0.0f));
        ck2 ck2Var = new ck2(21, f6cVar, getContext());
        this.e = ck2Var;
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(3);
        addView(ck2Var, zdf.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (on6.a0) {
            M = getMeasuredWidth() - cm.M(65.0f);
        } else {
            M = cm.M(9.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(f2, cm.M(11.33f), cm.M(56.0f), cm.M(56.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint T0 = j6c.T0(this.n);
            if (T0 == null) {
                T0 = j6c.h0;
            }
            Paint paint = T0;
            float f3 = 78.0f;
            if (on6.a0) {
                f = 0.0f;
            } else {
                f = 78.0f;
            }
            float M2 = cm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!on6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - cm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float measuredWidth;
        int i3;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(78.0f) + (this.s ? 1 : 0), 1073741824));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(cm.O(1.66f));
        paint.setColor(j6c.p1(0.85f, j6c.u0(j6c.t6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (on6.a0) {
            measuredWidth = cm.O(29.66f);
        } else {
            measuredWidth = getMeasuredWidth() - cm.O(24.33f);
        }
        this.f.moveTo(measuredWidth, measuredHeight - cm.O(5.66f));
        Path path = this.f;
        if (on6.a0) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        path.lineTo((cm.O(5.33f) * i3) + measuredWidth, measuredHeight);
        this.f.lineTo(measuredWidth, cm.O(5.66f) + measuredHeight);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setColor(j6c.p1(0.85f, j6c.u0(j6c.t6, this.n)));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
