package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class h43 extends FrameLayout {
    public final tta a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public h43(int i, nvb nvbVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        ttaVar.setTextSize(16);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ttaVar.setGravity(i2);
        int i3 = svb.o6;
        qwb.W(ttaVar, i3, nvbVar);
        ttaVar.setTag(Integer.valueOf(i3));
        addView(ttaVar);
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
            canvas.drawLine(ul.M(this.d), getMeasuredHeight() - 1, ul.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), svb.j0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        tta ttaVar = this.a;
        int textHeight = ((i4 - i2) - ttaVar.getTextHeight()) / 2;
        boolean z2 = fg6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - ttaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f2 = this.d;
            } else {
                f2 = 25.0f;
            }
            M = measuredWidth2 - ul.M(f2);
        } else {
            if (imageView.getVisibility() == 0) {
                f = this.d;
            } else {
                f = 25.0f;
            }
            M = ul.M(f);
        }
        ttaVar.layout(M, textHeight, ttaVar.getMeasuredWidth() + M, ttaVar.getMeasuredHeight() + textHeight);
        if (!fg6.a0) {
            measuredWidth = (ul.M(this.d) - imageView.getMeasuredWidth()) / 2;
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - ul.M(25.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = ul.a;
        this.a.measure(er8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), 1073741824));
        setMeasuredDimension(size, ul.M(50.0f));
    }
}
