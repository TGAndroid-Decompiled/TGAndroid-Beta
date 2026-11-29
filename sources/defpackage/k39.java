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
public final class k39 extends FrameLayout implements tqb {
    public final rc0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final vh2 e;
    private final Path f;
    public final Paint h;
    public final wqb n;
    public final int[] r;
    public boolean s;

    public k39(Context context, wqb wqbVar) {
        super(context);
        float f;
        float f2;
        float f3;
        float f4;
        this.a = new rc0((wqb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = wqbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        asb.X(textView, brb.G6, wqbVar);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 16.0f);
        boolean z = nd6.a0;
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
        addView(textView, dve.d(-1, -2.0f, 7, f, 10.33f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        asb.X(textView2, brb.z6, wqbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = nd6.a0;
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
        addView(textView2, dve.d(-1, -2.0f, 7, f3, 32.0f, f4, 0.0f));
        vh2 vh2Var = new vh2(21, wqbVar, getContext());
        this.e = vh2Var;
        vh2Var.b(-1, brb.d6, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(3);
        addView(vh2Var, dve.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int L;
        float f;
        if (nd6.a0) {
            L = getMeasuredWidth() - hm.L(65.0f);
        } else {
            L = hm.L(9.0f);
        }
        float f2 = L;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, hm.L(11.33f), hm.L(56.0f), hm.L(56.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint U0 = brb.U0("paintDivider", this.n);
            if (U0 == null) {
                U0 = brb.j0;
            }
            Paint paint = U0;
            float f3 = 78.0f;
            if (nd6.a0) {
                f = 0.0f;
            } else {
                f = 78.0f;
            }
            float L2 = hm.L(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!nd6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(L2, measuredHeight, width - hm.L(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float measuredWidth;
        int i3;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(78.0f) + (this.s ? 1 : 0), 1073741824));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(hm.N(1.66f));
        paint.setColor(brb.p1(0.85f, brb.v0(brb.z6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (nd6.a0) {
            measuredWidth = hm.N(29.66f);
        } else {
            measuredWidth = getMeasuredWidth() - hm.N(24.33f);
        }
        this.f.moveTo(measuredWidth, measuredHeight - hm.N(5.66f));
        Path path = this.f;
        if (nd6.a0) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        path.lineTo((hm.N(5.33f) * i3) + measuredWidth, measuredHeight);
        this.f.lineTo(measuredWidth, hm.N(5.66f) + measuredHeight);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setColor(brb.p1(0.85f, brb.v0(brb.z6, this.n)));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
