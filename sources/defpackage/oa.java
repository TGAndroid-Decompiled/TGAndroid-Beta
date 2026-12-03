package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class oa extends FrameLayout {
    public final ura a;
    public final ImageView b;

    public oa(Context context, stb stbVar) {
        super(context);
        int i;
        ura uraVar = new ura(context);
        this.a = uraVar;
        uraVar.setTextSize(16);
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        uraVar.setGravity(i);
        int i2 = wtb.L6;
        uub.W(uraVar, i2, stbVar);
        uraVar.setTag(Integer.valueOf(i2));
        addView(uraVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        uraVar.l(qf6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(2131232579);
        Drawable drawable2 = getResources().getDrawable(2131232580);
        int i3 = wtb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.x(this, drawable, i3, stbVar, mode);
        uub.x(this, drawable2, wtb.k7, stbVar, mode);
        imageView.setImageDrawable(new qo2(drawable, drawable2));
        uub.h(wtb.h5, stbVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        ura uraVar = this.a;
        int textHeight = ((i4 - i2) - uraVar.getTextHeight()) / 2;
        boolean z2 = qf6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - uraVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = measuredWidth2 - pl.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = pl.M(f);
        }
        uraVar.layout(M, textHeight, uraVar.getMeasuredWidth() + M, uraVar.getMeasuredHeight() + textHeight);
        if (!qf6.a0) {
            measuredWidth = pl.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - pl.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(op8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
        setMeasuredDimension(size, pl.M(50.0f));
    }
}
