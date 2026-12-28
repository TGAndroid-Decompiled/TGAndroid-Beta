package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class pa extends FrameLayout {
    public final hua a;
    public final ImageView b;

    public pa(Context context, wie wieVar) {
        super(context);
        int i;
        hua huaVar = new hua(context);
        this.a = huaVar;
        huaVar.setTextSize(16);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        huaVar.setGravity(i);
        int i2 = aje.F6;
        cke.W(huaVar, i2, wieVar);
        huaVar.setTag(Integer.valueOf(i2));
        addView(huaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        huaVar.l(ki6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(2131232590);
        Drawable drawable2 = getResources().getDrawable(2131232591);
        int i3 = aje.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.x(this, drawable, i3, wieVar, mode);
        cke.x(this, drawable2, aje.e7, wieVar, mode);
        imageView.setImageDrawable(new vo2(drawable, drawable2));
        cke.h(aje.b5, wieVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        hua huaVar = this.a;
        int textHeight = ((i4 - i2) - huaVar.getTextHeight()) / 2;
        boolean z2 = ki6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - huaVar.getMeasuredWidth();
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
        huaVar.layout(M, textHeight, huaVar.getMeasuredWidth() + M, huaVar.getMeasuredHeight() + textHeight);
        if (!ki6.a0) {
            measuredWidth = nm.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - nm.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(vs8.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
        setMeasuredDimension(size, nm.M(50.0f));
    }
}
