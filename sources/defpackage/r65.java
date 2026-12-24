package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class r65 extends FrameLayout {
    public final byte a = 0;
    public float b;
    public final KeyEvent.Callback c;

    public r65(Context context, LinearLayout linearLayout) {
        super(context);
        this.b = 1.0f;
        this.c = linearLayout;
        addView(linearLayout);
    }

    public final void a(float f) {
        this.b = f;
        setAlpha(Math.max(0.0f, Math.min(1.0f, (Math.max(0.0f, Math.min(1.0f, f)) - 0.15f) / 0.7f)));
        requestLayout();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 0:
                float f = this.b;
                if (f >= 1.0f) {
                    return super.drawChild(canvas, view, j);
                }
                float max = Math.max(0.01f, f);
                canvas.save();
                canvas.scale(max, max, view.getLeft(), getHeight() / 2.0f);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 1:
                super.onAttachedToWindow();
                w51.a(((vlb) this.c).c, new k00(this, (byte) 22));
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 1:
                super.onDetachedFromWindow();
                w51.h(((vlb) this.c).c);
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                int round = Math.round(cn.M(4.0f) * this.b);
                LinearLayout linearLayout = (LinearLayout) this.c;
                linearLayout.layout(round, 0, linearLayout.getMeasuredWidth() + round, linearLayout.getMeasuredHeight());
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                LinearLayout linearLayout = (LinearLayout) this.c;
                linearLayout.measure(0, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                setMeasuredDimension(Math.round((cn.M(4.0f) + linearLayout.getMeasuredWidth()) * this.b), View.MeasureSpec.getSize(i2));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public r65(vlb vlbVar, Context context, float f) {
        super(context);
        this.c = vlbVar;
        this.b = f;
    }
}
