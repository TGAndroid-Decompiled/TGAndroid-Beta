package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class na extends FrameLayout {
    public final era a;
    public final ImageView b;

    public na(Context context, atb atbVar) {
        super(context);
        int i;
        era eraVar = new era(context);
        this.a = eraVar;
        eraVar.setTextSize(16);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        eraVar.setGravity(i);
        int i2 = etb.L6;
        cub.W(eraVar, i2, atbVar);
        eraVar.setTag(Integer.valueOf(i2));
        addView(eraVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        eraVar.l(ue6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(2131232579);
        Drawable drawable2 = getResources().getDrawable(2131232580);
        int i3 = etb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.x(this, drawable, i3, atbVar, mode);
        cub.x(this, drawable2, etb.k7, atbVar, mode);
        imageView.setImageDrawable(new co2(drawable, drawable2));
        cub.h(etb.h5, atbVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        era eraVar = this.a;
        int textHeight = ((i4 - i2) - eraVar.getTextHeight()) / 2;
        boolean z2 = ue6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - eraVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = measuredWidth2 - gl.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = gl.M(f);
        }
        eraVar.layout(M, textHeight, eraVar.getMeasuredWidth() + M, eraVar.getMeasuredHeight() + textHeight);
        if (!ue6.a0) {
            measuredWidth = gl.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - gl.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(zo8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
        setMeasuredDimension(size, gl.M(50.0f));
    }
}
