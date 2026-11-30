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
public final class j49 extends FrameLayout implements qrb {
    public final rb0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final yg2 e;
    private final Path f;
    public final Paint h;
    public final trb n;
    public final int[] r;
    public boolean s;

    public j49(Context context, trb trbVar) {
        super(context);
        float f;
        float f2;
        float f3;
        float f4;
        this.a = new rb0((trb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = trbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        vsb.X(textView, xrb.G6, trbVar);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 16.0f);
        boolean z = xd6.a0;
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
        addView(textView, rwe.d(-1, -2.0f, 7, f, 10.33f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        vsb.X(textView2, xrb.z6, trbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = xd6.a0;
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
        addView(textView2, rwe.d(-1, -2.0f, 7, f3, 32.0f, f4, 0.0f));
        yg2 yg2Var = new yg2(21, trbVar, getContext());
        this.e = yg2Var;
        yg2Var.b(-1, xrb.d6, xrb.k7);
        yg2Var.setDrawUnchecked(false);
        yg2Var.setDrawBackgroundAsArc(3);
        addView(yg2Var, rwe.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (xd6.a0) {
            M = getMeasuredWidth() - hl.M(65.0f);
        } else {
            M = hl.M(9.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, hl.M(11.33f), hl.M(56.0f), hl.M(56.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint U0 = xrb.U0("paintDivider", this.n);
            if (U0 == null) {
                U0 = xrb.j0;
            }
            Paint paint = U0;
            float f3 = 78.0f;
            if (xd6.a0) {
                f = 0.0f;
            } else {
                f = 78.0f;
            }
            float M2 = hl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!xd6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - hl.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float measuredWidth;
        int i3;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(78.0f) + (this.s ? 1 : 0), 1073741824));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(hl.O(1.66f));
        paint.setColor(xrb.p1(0.85f, xrb.v0(xrb.z6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (xd6.a0) {
            measuredWidth = hl.O(29.66f);
        } else {
            measuredWidth = getMeasuredWidth() - hl.O(24.33f);
        }
        this.f.moveTo(measuredWidth, measuredHeight - hl.O(5.66f));
        Path path = this.f;
        if (xd6.a0) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        path.lineTo((hl.O(5.33f) * i3) + measuredWidth, measuredHeight);
        this.f.lineTo(measuredWidth, hl.O(5.66f) + measuredHeight);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setColor(xrb.p1(0.85f, xrb.v0(xrb.z6, this.n)));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
