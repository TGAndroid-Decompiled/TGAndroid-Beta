package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class cb4 extends ViewGroup implements jr7 {
    public static final int e = 0;
    public final ysb a;
    public final TextView b;
    public final int c;
    public ArrayList d;

    public cb4(int i, ysb ysbVar, Context context) {
        super(context);
        this.a = ysbVar;
        this.c = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setText(ve6.M0(2131747981, null));
        textView.setTextSize(13.0f);
        textView.setTypeface(gl.o());
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        aub.X(textView, ctb.G6, ysbVar);
        addView(textView);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        for (int i3 = 1; i3 < getChildCount(); i3++) {
            getChildAt(i3).invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.e().b(this, nr7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        nr7.e().n(this, nr7.l4);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(gl.M(14.0f), getHeight() - 1, getWidth() - gl.M(14.0f), getHeight() - 1, ctb.j0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        this.b.layout(gl.M(14.0f), gl.M(11.0f), getWidth() - gl.M(14.0f), gl.M(31.0f));
        int width = getWidth() - gl.M(28.0f);
        int childCount = getChildCount();
        int M = gl.M(36.0f);
        for (int i7 = 1; i7 < childCount; i7 = i5) {
            int i8 = 0;
            i5 = i7;
            while (i5 < childCount) {
                int measuredWidth = getChildAt(i5).getMeasuredWidth();
                if (i8 != 0) {
                    measuredWidth = mm9.v(5.0f, i8, measuredWidth);
                }
                if (i8 > 0 && measuredWidth > width) {
                    break;
                }
                i5++;
                i8 = measuredWidth;
            }
            int width2 = (getWidth() - i8) / 2;
            for (int i9 = i7; i9 < i5; i9++) {
                if (ve6.a0) {
                    i6 = ((i7 + i5) - 1) - i9;
                } else {
                    i6 = i9;
                }
                View childAt = getChildAt(i6);
                childAt.layout(width2, M, childAt.getMeasuredWidth() + width2, gl.M(28.0f) + M);
                width2 = mm9.v(5.0f, childAt.getMeasuredWidth(), width2);
            }
            M += gl.M(34.0f);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - gl.M(28.0f);
        this.b.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        int M2 = gl.M(36.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 1; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(28.0f), 1073741824));
            if (i4 > 0 && childAt.getMeasuredWidth() + i4 > M) {
                M2 = gl.M(34.0f) + M2;
                i4 = 0;
            }
            i4 = mm9.v(5.0f, childAt.getMeasuredWidth(), i4);
        }
        if (getChildCount() > 1) {
            i3 = gl.M(28.0f);
        }
        setMeasuredDimension(size, gl.M(13.0f) + M2 + i3);
    }
}
