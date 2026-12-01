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
public final class n59 extends FrameLayout implements xsb {
    public final bc0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final qh2 e;
    private final Path f;
    public final Paint h;
    public final atb n;
    public final int[] r;
    public boolean s;

    public n59(Context context, atb atbVar) {
        super(context);
        float f;
        float f2;
        float f3;
        float f4;
        this.a = new bc0((atb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = atbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        cub.X(textView, etb.G6, atbVar);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 16.0f);
        boolean z = ue6.a0;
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
        addView(textView, vxe.d(-1, -2.0f, 7, f, 10.33f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        cub.X(textView2, etb.z6, atbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = ue6.a0;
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
        addView(textView2, vxe.d(-1, -2.0f, 7, f3, 32.0f, f4, 0.0f));
        qh2 qh2Var = new qh2(21, atbVar, getContext());
        this.e = qh2Var;
        qh2Var.b(-1, etb.d6, etb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(3);
        addView(qh2Var, vxe.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (ue6.a0) {
            M = getMeasuredWidth() - gl.M(65.0f);
        } else {
            M = gl.M(9.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, gl.M(11.33f), gl.M(56.0f), gl.M(56.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint U0 = etb.U0("paintDivider", this.n);
            if (U0 == null) {
                U0 = etb.j0;
            }
            Paint paint = U0;
            float f3 = 78.0f;
            if (ue6.a0) {
                f = 0.0f;
            } else {
                f = 78.0f;
            }
            float M2 = gl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!ue6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - gl.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float measuredWidth;
        int i3;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(78.0f) + (this.s ? 1 : 0), 1073741824));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(gl.O(1.66f));
        paint.setColor(etb.p1(0.85f, etb.v0(etb.z6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (ue6.a0) {
            measuredWidth = gl.O(29.66f);
        } else {
            measuredWidth = getMeasuredWidth() - gl.O(24.33f);
        }
        this.f.moveTo(measuredWidth, measuredHeight - gl.O(5.66f));
        Path path = this.f;
        if (ue6.a0) {
            i3 = -1;
        } else {
            i3 = 1;
        }
        path.lineTo((gl.O(5.33f) * i3) + measuredWidth, measuredHeight);
        this.f.lineTo(measuredWidth, gl.O(5.66f) + measuredHeight);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setColor(etb.p1(0.85f, etb.v0(etb.z6, this.n)));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
