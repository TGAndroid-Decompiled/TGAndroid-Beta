package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class e73 extends FrameLayout {
    public final q4b a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public e73(int i, z6c z6cVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        q4bVar.setTextSize(16);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        q4bVar.setGravity(i2);
        int i3 = d7c.i6;
        f8c.W(q4bVar, i3, z6cVar);
        q4bVar.setTag(Integer.valueOf(i3));
        addView(q4bVar);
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
            canvas.drawLine(cn.M(this.d), getMeasuredHeight() - 1, cn.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), d7c.h0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        q4b q4bVar = this.a;
        int textHeight = ((i4 - i2) - q4bVar.getTextHeight()) / 2;
        boolean z2 = uo6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - q4bVar.getMeasuredWidth();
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
        q4bVar.layout(M, textHeight, q4bVar.getMeasuredWidth() + M, q4bVar.getMeasuredHeight() + textHeight);
        if (!uo6.a0) {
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
        this.a.measure(k09.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
        setMeasuredDimension(size, cn.M(50.0f));
    }
}
