package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ra extends FrameLayout {
    public final kpa a;
    public final ImageView b;

    public ra(Context context, wue wueVar) {
        super(context);
        int i;
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        kpaVar.setTextSize(16);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kpaVar.setGravity(i);
        int i2 = ave.F6;
        bwe.W(kpaVar, i2, wueVar);
        kpaVar.setTag(Integer.valueOf(i2));
        addView(kpaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        kpaVar.l(rf6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(2131232590);
        Drawable drawable2 = getResources().getDrawable(2131232591);
        int i3 = ave.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.x(this, drawable, i3, wueVar, mode);
        bwe.x(this, drawable2, ave.e7, wueVar, mode);
        imageView.setImageDrawable(new in2(drawable, drawable2));
        bwe.h(ave.b5, wueVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        kpa kpaVar = this.a;
        int textHeight = ((i4 - i2) - kpaVar.getTextHeight()) / 2;
        boolean z2 = rf6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - kpaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = measuredWidth2 - pm.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = pm.M(f);
        }
        kpaVar.layout(M, textHeight, kpaVar.getMeasuredWidth() + M, kpaVar.getMeasuredHeight() + textHeight);
        if (!rf6.a0) {
            measuredWidth = pm.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - pm.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(qp8.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), 1073741824));
        setMeasuredDimension(size, pm.M(50.0f));
    }
}
