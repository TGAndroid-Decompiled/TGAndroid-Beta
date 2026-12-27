package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ra extends FrameLayout {
    public final i5b a;
    public final ImageView b;

    public ra(Context context, krd krdVar) {
        super(context);
        int i;
        i5b i5bVar = new i5b(context);
        this.a = i5bVar;
        i5bVar.setTextSize(16);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        i5bVar.setGravity(i);
        int i2 = ord.F6;
        qsd.W(i5bVar, i2, krdVar);
        i5bVar.setTag(Integer.valueOf(i2));
        addView(i5bVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        i5bVar.l(qo6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(2131232590);
        Drawable drawable2 = getResources().getDrawable(2131232591);
        int i3 = ord.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.x(this, drawable, i3, krdVar, mode);
        qsd.x(this, drawable2, ord.e7, krdVar, mode);
        imageView.setImageDrawable(new kr2(drawable, drawable2));
        qsd.h(ord.b5, krdVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        i5b i5bVar = this.a;
        int textHeight = ((i4 - i2) - i5bVar.getTextHeight()) / 2;
        boolean z2 = qo6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - i5bVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = measuredWidth2 - an.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = an.M(f);
        }
        i5bVar.layout(M, textHeight, i5bVar.getMeasuredWidth() + M, i5bVar.getMeasuredHeight() + textHeight);
        if (!qo6.a0) {
            measuredWidth = an.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - an.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(g19.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
        setMeasuredDimension(size, an.M(50.0f));
    }
}
