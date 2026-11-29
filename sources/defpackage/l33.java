package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class l33 extends FrameLayout {
    public final yoa a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public l33(int i, wqb wqbVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        yoaVar.setTextSize(16);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        yoaVar.setGravity(i2);
        int i3 = brb.o6;
        asb.W(yoaVar, i3, wqbVar);
        yoaVar.setTag(Integer.valueOf(i3));
        addView(yoaVar);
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
            canvas.drawLine(hm.L(this.d), getMeasuredHeight() - 1, hm.L(23.0f) + getMeasuredWidth(), getMeasuredHeight(), brb.j0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int L;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        yoa yoaVar = this.a;
        int textHeight = ((i4 - i2) - yoaVar.getTextHeight()) / 2;
        boolean z2 = nd6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - yoaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f2 = this.d;
            } else {
                f2 = 25.0f;
            }
            L = measuredWidth2 - hm.L(f2);
        } else {
            if (imageView.getVisibility() == 0) {
                f = this.d;
            } else {
                f = 25.0f;
            }
            L = hm.L(f);
        }
        yoaVar.layout(L, textHeight, yoaVar.getMeasuredWidth() + L, yoaVar.getMeasuredHeight() + textHeight);
        if (!nd6.a0) {
            measuredWidth = (hm.L(this.d) - imageView.getMeasuredWidth()) / 2;
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - hm.L(25.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = hm.a;
        this.a.measure(um8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), 1073741824));
        setMeasuredDimension(size, hm.L(50.0f));
    }
}
