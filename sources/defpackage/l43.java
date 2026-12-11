package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class l43 extends FrameLayout {
    public final kua a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public l43(int i, ewb ewbVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        kua kuaVar = new kua(context);
        this.a = kuaVar;
        kuaVar.setTextSize(16);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        kuaVar.setGravity(i2);
        int i3 = jwb.o6;
        hxb.W(kuaVar, i3, ewbVar);
        kuaVar.setTag(Integer.valueOf(i3));
        addView(kuaVar);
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
            canvas.drawLine(am.M(this.d), getMeasuredHeight() - 1, am.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), jwb.j0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        kua kuaVar = this.a;
        int textHeight = ((i4 - i2) - kuaVar.getTextHeight()) / 2;
        boolean z2 = jh6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - kuaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f2 = this.d;
            } else {
                f2 = 25.0f;
            }
            M = measuredWidth2 - am.M(f2);
        } else {
            if (imageView.getVisibility() == 0) {
                f = this.d;
            } else {
                f = 25.0f;
            }
            M = am.M(f);
        }
        kuaVar.layout(M, textHeight, kuaVar.getMeasuredWidth() + M, kuaVar.getMeasuredHeight() + textHeight);
        if (!jh6.a0) {
            measuredWidth = (am.M(this.d) - imageView.getMeasuredWidth()) / 2;
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - am.M(25.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = am.a;
        this.a.measure(zr8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), 1073741824));
        setMeasuredDimension(size, am.M(50.0f));
    }
}
