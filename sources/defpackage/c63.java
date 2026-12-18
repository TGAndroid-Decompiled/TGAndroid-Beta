package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class c63 extends FrameLayout {
    public final t3b a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public c63(int i, f6c f6cVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        t3bVar.setTextSize(16);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        t3bVar.setGravity(i2);
        int i3 = j6c.i6;
        m7c.W(t3bVar, i3, f6cVar);
        t3bVar.setTag(Integer.valueOf(i3));
        addView(t3bVar);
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
            canvas.drawLine(cm.M(this.d), getMeasuredHeight() - 1, cm.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), j6c.h0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        t3b t3bVar = this.a;
        int textHeight = ((i4 - i2) - t3bVar.getTextHeight()) / 2;
        boolean z2 = on6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - t3bVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f2 = this.d;
            } else {
                f2 = 25.0f;
            }
            M = measuredWidth2 - cm.M(f2);
        } else {
            if (imageView.getVisibility() == 0) {
                f = this.d;
            } else {
                f = 25.0f;
            }
            M = cm.M(f);
        }
        t3bVar.layout(M, textHeight, t3bVar.getMeasuredWidth() + M, t3bVar.getMeasuredHeight() + textHeight);
        if (!on6.a0) {
            measuredWidth = (cm.M(this.d) - imageView.getMeasuredWidth()) / 2;
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - cm.M(25.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = cm.a;
        this.a.measure(wz8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), 1073741824));
        setMeasuredDimension(size, cm.M(50.0f));
    }
}
