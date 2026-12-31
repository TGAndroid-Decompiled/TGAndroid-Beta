package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class n23 extends FrameLayout {
    public final kpa a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public n23(int i, wue wueVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        kpaVar.setTextSize(16);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        kpaVar.setGravity(i2);
        int i3 = ave.i6;
        bwe.W(kpaVar, i3, wueVar);
        kpaVar.setTag(Integer.valueOf(i3));
        addView(kpaVar);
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
            canvas.drawLine(pm.M(this.d), getMeasuredHeight() - 1, pm.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), ave.h0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        kpa kpaVar = this.a;
        int textHeight = ((i4 - i2) - kpaVar.getTextHeight()) / 2;
        boolean z2 = rf6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - kpaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f2 = this.d;
            } else {
                f2 = 25.0f;
            }
            M = measuredWidth2 - pm.M(f2);
        } else {
            if (imageView.getVisibility() == 0) {
                f = this.d;
            } else {
                f = 25.0f;
            }
            M = pm.M(f);
        }
        kpaVar.layout(M, textHeight, kpaVar.getMeasuredWidth() + M, kpaVar.getMeasuredHeight() + textHeight);
        if (!rf6.a0) {
            measuredWidth = (pm.M(this.d) - imageView.getMeasuredWidth()) / 2;
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - pm.M(25.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = pm.a;
        this.a.measure(qp8.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), 1073741824));
        setMeasuredDimension(size, pm.M(50.0f));
    }
}
