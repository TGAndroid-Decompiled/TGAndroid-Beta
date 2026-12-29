package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class pa extends FrameLayout {
    public final bwa a;
    public final ImageView b;

    public pa(Context context, ule uleVar) {
        super(context);
        int i;
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        bwaVar.setTextSize(16);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        bwaVar.setGravity(i);
        int i2 = yle.F6;
        ane.W(bwaVar, i2, uleVar);
        bwaVar.setTag(Integer.valueOf(i2));
        addView(bwaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        bwaVar.l(fj6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(2131232590);
        Drawable drawable2 = getResources().getDrawable(2131232591);
        int i3 = yle.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.x(this, drawable, i3, uleVar, mode);
        ane.x(this, drawable2, yle.e7, uleVar, mode);
        imageView.setImageDrawable(new wo2(drawable, drawable2));
        ane.h(yle.b5, uleVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        bwa bwaVar = this.a;
        int textHeight = ((i4 - i2) - bwaVar.getTextHeight()) / 2;
        boolean z2 = fj6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - bwaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = measuredWidth2 - nm.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = nm.M(f);
        }
        bwaVar.layout(M, textHeight, bwaVar.getMeasuredWidth() + M, bwaVar.getMeasuredHeight() + textHeight);
        if (!fj6.a0) {
            measuredWidth = nm.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - nm.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(nu8.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
        setMeasuredDimension(size, nm.M(50.0f));
    }
}
