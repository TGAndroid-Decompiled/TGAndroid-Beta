package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class qa extends FrameLayout {
    public final tta a;
    public final ImageView b;

    public qa(Context context, nvb nvbVar) {
        super(context);
        int i;
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        ttaVar.setTextSize(16);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ttaVar.setGravity(i);
        int i2 = svb.L6;
        qwb.W(ttaVar, i2, nvbVar);
        ttaVar.setTag(Integer.valueOf(i2));
        addView(ttaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        ttaVar.l(fg6.M0(2131753589, null), false);
        Drawable drawable = getResources().getDrawable(2131232583);
        Drawable drawable2 = getResources().getDrawable(2131232584);
        int i3 = svb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.x(this, drawable, i3, nvbVar, mode);
        qwb.x(this, drawable2, svb.k7, nvbVar, mode);
        imageView.setImageDrawable(new uo2(drawable, drawable2));
        qwb.h(svb.h5, nvbVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        tta ttaVar = this.a;
        int textHeight = ((i4 - i2) - ttaVar.getTextHeight()) / 2;
        boolean z2 = fg6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - ttaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = measuredWidth2 - ul.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = ul.M(f);
        }
        ttaVar.layout(M, textHeight, ttaVar.getMeasuredWidth() + M, ttaVar.getMeasuredHeight() + textHeight);
        if (!fg6.a0) {
            measuredWidth = ul.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - ul.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(er8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), 1073741824));
        setMeasuredDimension(size, ul.M(50.0f));
    }
}
