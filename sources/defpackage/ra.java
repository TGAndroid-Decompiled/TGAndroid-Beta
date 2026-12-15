package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ra extends FrameLayout {
    public final wva a;
    public final ImageView b;

    public ra(Context context, ayb aybVar) {
        super(context);
        int i;
        wva wvaVar = new wva(context);
        this.a = wvaVar;
        wvaVar.setTextSize(16);
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        wvaVar.setGravity(i);
        int i2 = eyb.F6;
        gzb.W(wvaVar, i2, aybVar);
        wvaVar.setTag(Integer.valueOf(i2));
        addView(wvaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        wvaVar.l(ii6.M0(2131753590, null), false);
        Drawable drawable = getResources().getDrawable(2131232585);
        Drawable drawable2 = getResources().getDrawable(2131232586);
        int i3 = eyb.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        gzb.x(this, drawable, i3, aybVar, mode);
        gzb.x(this, drawable2, eyb.e7, aybVar, mode);
        imageView.setImageDrawable(new lp2(drawable, drawable2));
        gzb.h(eyb.b5, aybVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        wva wvaVar = this.a;
        int textHeight = ((i4 - i2) - wvaVar.getTextHeight()) / 2;
        boolean z2 = ii6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - wvaVar.getMeasuredWidth();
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
        wvaVar.layout(M, textHeight, wvaVar.getMeasuredWidth() + M, wvaVar.getMeasuredHeight() + textHeight);
        if (!ii6.a0) {
            measuredWidth = bm.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - bm.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(dt8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
        setMeasuredDimension(size, bm.M(50.0f));
    }
}
