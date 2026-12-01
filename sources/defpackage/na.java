package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class na extends FrameLayout {
    public final ara a;
    public final ImageView b;

    public na(Context context, vsb vsbVar) {
        super(context);
        int i;
        ara araVar = new ara(context);
        this.a = araVar;
        araVar.setTextSize(16);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        araVar.setGravity(i);
        int i2 = zsb.L6;
        xtb.W(araVar, i2, vsbVar);
        araVar.setTag(Integer.valueOf(i2));
        addView(araVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        araVar.l(ue6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(2131232578);
        Drawable drawable2 = getResources().getDrawable(2131232579);
        int i3 = zsb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xtb.x(this, drawable, i3, vsbVar, mode);
        xtb.x(this, drawable2, zsb.k7, vsbVar, mode);
        imageView.setImageDrawable(new co2(drawable, drawable2));
        xtb.h(zsb.h5, vsbVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        ara araVar = this.a;
        int textHeight = ((i4 - i2) - araVar.getTextHeight()) / 2;
        boolean z2 = ue6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - araVar.getMeasuredWidth();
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
        araVar.layout(M, textHeight, araVar.getMeasuredWidth() + M, araVar.getMeasuredHeight() + textHeight);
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
        this.a.measure(vo8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
        setMeasuredDimension(size, gl.M(50.0f));
    }
}
