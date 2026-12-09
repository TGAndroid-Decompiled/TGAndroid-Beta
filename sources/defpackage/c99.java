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
public final class c99 extends FrameLayout implements fwb {
    public final zc0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final mi2 e;
    private final Path f;
    public final Paint h;
    public final iwb n;
    public final int[] r;
    public boolean s;

    public c99(Context context, iwb iwbVar) {
        super(context);
        float f;
        float f2;
        float f3;
        float f4;
        this.a = new zc0((iwb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = iwbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        lxb.X(textView, nwb.G6, iwbVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        boolean z = kh6.a0;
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
        addView(textView, k1f.d(-1, -2.0f, 7, f, 10.33f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        lxb.X(textView2, nwb.z6, iwbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = kh6.a0;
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
        addView(textView2, k1f.d(-1, -2.0f, 7, f3, 32.0f, f4, 0.0f));
        mi2 mi2Var = new mi2(21, iwbVar, getContext());
        this.e = mi2Var;
        mi2Var.b(-1, nwb.d6, nwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        addView(mi2Var, k1f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (kh6.a0) {
            M = getMeasuredWidth() - bm.M(65.0f);
        } else {
            M = bm.M(9.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, bm.M(11.33f), bm.M(56.0f), bm.M(56.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint V0 = nwb.V0("paintDivider", this.n);
            if (V0 == null) {
                V0 = nwb.j0;
            }
            Paint paint = V0;
            float f3 = 78.0f;
            if (kh6.a0) {
                f = 0.0f;
            } else {
                f = 78.0f;
            }
            float M2 = bm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!kh6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - bm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float measuredWidth;
        int i3;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(78.0f) + (this.s ? 1 : 0), 1073741824));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(bm.O(1.66f));
        paint.setColor(nwb.r1(0.85f, nwb.w0(nwb.z6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (kh6.a0) {
            measuredWidth = bm.O(29.66f);
        } else {
            measuredWidth = getMeasuredWidth() - bm.O(24.33f);
        }
        this.f.moveTo(measuredWidth, measuredHeight - bm.O(5.66f));
        Path path = this.f;
        if (kh6.a0) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        path.lineTo((bm.O(5.33f) * i3) + measuredWidth, measuredHeight);
        this.f.lineTo(measuredWidth, bm.O(5.66f) + measuredHeight);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setColor(nwb.r1(0.85f, nwb.w0(nwb.z6, this.n)));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
