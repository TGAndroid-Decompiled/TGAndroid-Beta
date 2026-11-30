package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class p23 extends FrameLayout {
    public final xpa a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public p23(int i, trb trbVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        xpaVar.setTextSize(16);
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        xpaVar.setGravity(i2);
        int i3 = xrb.o6;
        vsb.W(xpaVar, i3, trbVar);
        xpaVar.setTag(Integer.valueOf(i3));
        addView(xpaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.c) {
            canvas.drawLine(hl.M(this.d), getMeasuredHeight() - 1, hl.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), xrb.j0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        xpa xpaVar = this.a;
        int textHeight = ((i4 - i2) - xpaVar.getTextHeight()) / 2;
        boolean z2 = xd6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - xpaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f2 = this.d;
            } else {
                f2 = 25.0f;
            }
            M = measuredWidth2 - hl.M(f2);
        } else {
            if (imageView.getVisibility() == 0) {
                f = this.d;
            } else {
                f = 25.0f;
            }
            M = hl.M(f);
        }
        xpaVar.layout(M, textHeight, xpaVar.getMeasuredWidth() + M, xpaVar.getMeasuredHeight() + textHeight);
        if (!xd6.a0) {
            measuredWidth = (hl.M(this.d) - imageView.getMeasuredWidth()) / 2;
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - hl.M(25.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = hl.a;
        this.a.measure(tn8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), 1073741824));
        setMeasuredDimension(size, hl.M(50.0f));
    }
}
