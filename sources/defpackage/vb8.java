package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Components.Switch;
public final class vb8 extends FrameLayout {
    public TextView a;
    public TextView b;
    public ImageView c;
    public Switch d;
    public boolean e;

    @Override
    public final void invalidate() {
        super.invalidate();
        Switch r0 = this.d;
        if (r0 != null) {
            r0.invalidate();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.e) {
            if (ue6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ue6.a0) {
                i = gl.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, zsb.j0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = gl.M(13.0f) + this.a.getMeasuredHeight();
        TextView textView = this.b;
        textView.layout(textView.getLeft(), M, textView.getRight(), textView.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextView textView = this.a;
        measureChildWithMargins(textView, i, 0, i2, 0);
        TextView textView2 = this.b;
        measureChildWithMargins(textView2, i, 0, i2, 0);
        measureChildWithMargins(this.c, i, 0, i2, 0);
        Switch r7 = this.d;
        if (r7 != null) {
            measureChildWithMargins(r7, i, 0, i2, 0);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), rw6.e(20.0f, textView2.getMeasuredHeight() + textView.getMeasuredHeight(), gl.M(64.0f)) + (this.e ? 1 : 0));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.d;
        if (r1 != null) {
            r1.c(z, true);
        }
    }
}
