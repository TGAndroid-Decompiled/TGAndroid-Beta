package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class g73 extends FrameLayout {
    public final p5b a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public g73(int i, h8c h8cVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        p5bVar.setTextSize(16);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        p5bVar.setGravity(i2);
        int i3 = l8c.i6;
        n9c.W(p5bVar, i3, h8cVar);
        p5bVar.setTag(Integer.valueOf(i3));
        addView(p5bVar);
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
            canvas.drawLine(cn.M(this.d), getMeasuredHeight() - 1, cn.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), l8c.h0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        p5b p5bVar = this.a;
        int textHeight = ((i4 - i2) - p5bVar.getTextHeight()) / 2;
        boolean z2 = xo6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - p5bVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f2 = this.d;
            } else {
                f2 = 25.0f;
            }
            M = measuredWidth2 - cn.M(f2);
        } else {
            if (imageView.getVisibility() == 0) {
                f = this.d;
            } else {
                f = 25.0f;
            }
            M = cn.M(f);
        }
        p5bVar.layout(M, textHeight, p5bVar.getMeasuredWidth() + M, p5bVar.getMeasuredHeight() + textHeight);
        if (!xo6.a0) {
            measuredWidth = (cn.M(this.d) - imageView.getMeasuredWidth()) / 2;
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - cn.M(25.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = cn.a;
        this.a.measure(j19.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
        setMeasuredDimension(size, cn.M(50.0f));
    }
}
