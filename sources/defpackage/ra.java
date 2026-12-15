package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ra extends FrameLayout {
    public final sva a;
    public final ImageView b;

    public ra(Context context, rxb rxbVar) {
        super(context);
        int i;
        sva svaVar = new sva(context);
        this.a = svaVar;
        svaVar.setTextSize(16);
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        svaVar.setGravity(i);
        int i2 = vxb.F6;
        xyb.W(svaVar, i2, rxbVar);
        svaVar.setTag(Integer.valueOf(i2));
        addView(svaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        svaVar.l(fi6.M0(2131753590, null), false);
        Drawable drawable = getResources().getDrawable(2131232585);
        Drawable drawable2 = getResources().getDrawable(2131232586);
        int i3 = vxb.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xyb.x(this, drawable, i3, rxbVar, mode);
        xyb.x(this, drawable2, vxb.e7, rxbVar, mode);
        imageView.setImageDrawable(new lp2(drawable, drawable2));
        xyb.h(vxb.b5, rxbVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        sva svaVar = this.a;
        int textHeight = ((i4 - i2) - svaVar.getTextHeight()) / 2;
        boolean z2 = fi6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - svaVar.getMeasuredWidth();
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
        svaVar.layout(M, textHeight, svaVar.getMeasuredWidth() + M, svaVar.getMeasuredHeight() + textHeight);
        if (!fi6.a0) {
            measuredWidth = bm.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - bm.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(zs8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
        setMeasuredDimension(size, bm.M(50.0f));
    }
}
