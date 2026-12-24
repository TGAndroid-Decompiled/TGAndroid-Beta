package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ra extends FrameLayout {
    public final xxa a;
    public final ImageView b;

    public ra(Context context, k0c k0cVar) {
        super(context);
        int i;
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        xxaVar.setTextSize(16);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xxaVar.setGravity(i);
        int i2 = p0c.F6;
        r1c.W(xxaVar, i2, k0cVar);
        xxaVar.setTag(Integer.valueOf(i2));
        addView(xxaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        xxaVar.l(wi6.M0(2131753590, null), false);
        Drawable drawable = getResources().getDrawable(2131232589);
        Drawable drawable2 = getResources().getDrawable(2131232590);
        int i3 = p0c.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.x(this, drawable, i3, k0cVar, mode);
        r1c.x(this, drawable2, p0c.e7, k0cVar, mode);
        imageView.setImageDrawable(new jp2(drawable, drawable2));
        r1c.h(p0c.b5, k0cVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        xxa xxaVar = this.a;
        int textHeight = ((i4 - i2) - xxaVar.getTextHeight()) / 2;
        boolean z2 = wi6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - xxaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = measuredWidth2 - bm.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = bm.M(f);
        }
        xxaVar.layout(M, textHeight, xxaVar.getMeasuredWidth() + M, xxaVar.getMeasuredHeight() + textHeight);
        if (!wi6.a0) {
            measuredWidth = bm.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - bm.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(vu8.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
        setMeasuredDimension(size, bm.M(50.0f));
    }
}
