package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class c43 extends FrameLayout {
    public final gta a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public c43(int i, hvb hvbVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        gta gtaVar = new gta(context);
        this.a = gtaVar;
        gtaVar.setTextSize(16);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        gtaVar.setGravity(i2);
        int i3 = lvb.o6;
        jwb.W(gtaVar, i3, hvbVar);
        gtaVar.setTag(Integer.valueOf(i3));
        addView(gtaVar);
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
            canvas.drawLine(pl.M(this.d), getMeasuredHeight() - 1, pl.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), lvb.j0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        gta gtaVar = this.a;
        int textHeight = ((i4 - i2) - gtaVar.getTextHeight()) / 2;
        boolean z2 = ag6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - gtaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f2 = this.d;
            } else {
                f2 = 25.0f;
            }
            M = measuredWidth2 - pl.M(f2);
        } else {
            if (imageView.getVisibility() == 0) {
                f = this.d;
            } else {
                f = 25.0f;
            }
            M = pl.M(f);
        }
        gtaVar.layout(M, textHeight, gtaVar.getMeasuredWidth() + M, gtaVar.getMeasuredHeight() + textHeight);
        if (!ag6.a0) {
            measuredWidth = (pl.M(this.d) - imageView.getMeasuredWidth()) / 2;
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - pl.M(25.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = pl.a;
        this.a.measure(xq8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
        setMeasuredDimension(size, pl.M(50.0f));
    }
}
