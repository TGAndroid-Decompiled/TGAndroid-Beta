package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class b43 extends FrameLayout {
    public final bwa a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public b43(int i, ule uleVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        bwaVar.setTextSize(16);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        bwaVar.setGravity(i2);
        int i3 = yle.i6;
        ane.W(bwaVar, i3, uleVar);
        bwaVar.setTag(Integer.valueOf(i3));
        addView(bwaVar);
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
            canvas.drawLine(nm.M(this.d), getMeasuredHeight() - 1, nm.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), yle.h0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        bwa bwaVar = this.a;
        int textHeight = ((i4 - i2) - bwaVar.getTextHeight()) / 2;
        boolean z2 = fj6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - bwaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f2 = this.d;
            } else {
                f2 = 25.0f;
            }
            M = measuredWidth2 - nm.M(f2);
        } else {
            if (imageView.getVisibility() == 0) {
                f = this.d;
            } else {
                f = 25.0f;
            }
            M = nm.M(f);
        }
        bwaVar.layout(M, textHeight, bwaVar.getMeasuredWidth() + M, bwaVar.getMeasuredHeight() + textHeight);
        if (!fj6.a0) {
            measuredWidth = (nm.M(this.d) - imageView.getMeasuredWidth()) / 2;
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - nm.M(25.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = nm.a;
        this.a.measure(nu8.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
        setMeasuredDimension(size, nm.M(50.0f));
    }
}
