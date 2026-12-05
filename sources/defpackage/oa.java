package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class oa extends FrameLayout {
    public final gta a;
    public final ImageView b;

    public oa(Context context, hvb hvbVar) {
        super(context);
        int i;
        gta gtaVar = new gta(context);
        this.a = gtaVar;
        gtaVar.setTextSize(16);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        gtaVar.setGravity(i);
        int i2 = lvb.L6;
        jwb.W(gtaVar, i2, hvbVar);
        gtaVar.setTag(Integer.valueOf(i2));
        addView(gtaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        gtaVar.l(ag6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(2131232583);
        Drawable drawable2 = getResources().getDrawable(2131232584);
        int i3 = lvb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.x(this, drawable, i3, hvbVar, mode);
        jwb.x(this, drawable2, lvb.k7, hvbVar, mode);
        imageView.setImageDrawable(new qo2(drawable, drawable2));
        jwb.h(lvb.h5, hvbVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        gta gtaVar = this.a;
        int textHeight = ((i4 - i2) - gtaVar.getTextHeight()) / 2;
        boolean z2 = ag6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - gtaVar.getMeasuredWidth();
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
        gtaVar.layout(M, textHeight, gtaVar.getMeasuredWidth() + M, gtaVar.getMeasuredHeight() + textHeight);
        if (!ag6.a0) {
            measuredWidth = pl.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - pl.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(xq8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
        setMeasuredDimension(size, pl.M(50.0f));
    }
}
