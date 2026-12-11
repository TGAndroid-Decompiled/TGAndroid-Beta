package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class qa extends FrameLayout {
    public final kua a;
    public final ImageView b;

    public qa(Context context, ewb ewbVar) {
        super(context);
        int i;
        kua kuaVar = new kua(context);
        this.a = kuaVar;
        kuaVar.setTextSize(16);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kuaVar.setGravity(i);
        int i2 = jwb.L6;
        hxb.W(kuaVar, i2, ewbVar);
        kuaVar.setTag(Integer.valueOf(i2));
        addView(kuaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        kuaVar.l(jh6.M0(2131753590, null), false);
        Drawable drawable = getResources().getDrawable(2131232585);
        Drawable drawable2 = getResources().getDrawable(2131232586);
        int i3 = jwb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.x(this, drawable, i3, ewbVar, mode);
        hxb.x(this, drawable2, jwb.k7, ewbVar, mode);
        imageView.setImageDrawable(new zo2(drawable, drawable2));
        hxb.h(jwb.h5, ewbVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        kua kuaVar = this.a;
        int textHeight = ((i4 - i2) - kuaVar.getTextHeight()) / 2;
        boolean z2 = jh6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - kuaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = measuredWidth2 - am.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = am.M(f);
        }
        kuaVar.layout(M, textHeight, kuaVar.getMeasuredWidth() + M, kuaVar.getMeasuredHeight() + textHeight);
        if (!jh6.a0) {
            measuredWidth = am.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - am.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(zr8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), 1073741824));
        setMeasuredDimension(size, am.M(50.0f));
    }
}
