package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class oa extends FrameLayout {
    public final tra a;
    public final ImageView b;

    public oa(Context context, rtb rtbVar) {
        super(context);
        int i;
        tra traVar = new tra(context);
        this.a = traVar;
        traVar.setTextSize(16);
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        traVar.setGravity(i);
        int i2 = wtb.L6;
        uub.W(traVar, i2, rtbVar);
        traVar.setTag(Integer.valueOf(i2));
        addView(traVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        traVar.l(of6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(2131232579);
        Drawable drawable2 = getResources().getDrawable(2131232580);
        int i3 = wtb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.x(this, drawable, i3, rtbVar, mode);
        uub.x(this, drawable2, wtb.k7, rtbVar, mode);
        imageView.setImageDrawable(new po2(drawable, drawable2));
        uub.h(wtb.h5, rtbVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        tra traVar = this.a;
        int textHeight = ((i4 - i2) - traVar.getTextHeight()) / 2;
        boolean z2 = of6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - traVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = measuredWidth2 - ol.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = ol.M(f);
        }
        traVar.layout(M, textHeight, traVar.getMeasuredWidth() + M, traVar.getMeasuredHeight() + textHeight);
        if (!of6.a0) {
            measuredWidth = ol.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - ol.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(np8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), 1073741824));
        setMeasuredDimension(size, ol.M(50.0f));
    }
}
