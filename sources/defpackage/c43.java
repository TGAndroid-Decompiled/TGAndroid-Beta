package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class c43 extends FrameLayout {
    public final tra a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public c43(int i, rtb rtbVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        tra traVar = new tra(context);
        this.a = traVar;
        traVar.setTextSize(16);
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        traVar.setGravity(i2);
        int i3 = wtb.o6;
        uub.W(traVar, i3, rtbVar);
        traVar.setTag(Integer.valueOf(i3));
        addView(traVar);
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
            canvas.drawLine(ol.M(this.d), getMeasuredHeight() - 1, ol.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), wtb.j0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        tra traVar = this.a;
        int textHeight = ((i4 - i2) - traVar.getTextHeight()) / 2;
        boolean z2 = of6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - traVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f2 = this.d;
            } else {
                f2 = 25.0f;
            }
            M = measuredWidth2 - ol.M(f2);
        } else {
            if (imageView.getVisibility() == 0) {
                f = this.d;
            } else {
                f = 25.0f;
            }
            M = ol.M(f);
        }
        traVar.layout(M, textHeight, traVar.getMeasuredWidth() + M, traVar.getMeasuredHeight() + textHeight);
        if (!of6.a0) {
            measuredWidth = (ol.M(this.d) - imageView.getMeasuredWidth()) / 2;
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - ol.M(25.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = ol.a;
        this.a.measure(np8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), 1073741824));
        setMeasuredDimension(size, ol.M(50.0f));
    }
}
