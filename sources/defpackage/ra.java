package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ra extends FrameLayout {
    public final vva a;
    public final ImageView b;

    public ra(Context context, yxb yxbVar) {
        super(context);
        int i;
        vva vvaVar = new vva(context);
        this.a = vvaVar;
        vvaVar.setTextSize(16);
        if (hi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        vvaVar.setGravity(i);
        int i2 = cyb.F6;
        ezb.W(vvaVar, i2, yxbVar);
        vvaVar.setTag(Integer.valueOf(i2));
        addView(vvaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        vvaVar.l(hi6.M0(2131753590, null), false);
        Drawable drawable = getResources().getDrawable(2131232585);
        Drawable drawable2 = getResources().getDrawable(2131232586);
        int i3 = cyb.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ezb.x(this, drawable, i3, yxbVar, mode);
        ezb.x(this, drawable2, cyb.e7, yxbVar, mode);
        imageView.setImageDrawable(new lp2(drawable, drawable2));
        ezb.h(cyb.b5, yxbVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        vva vvaVar = this.a;
        int textHeight = ((i4 - i2) - vvaVar.getTextHeight()) / 2;
        boolean z2 = hi6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - vvaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = measuredWidth2 - bm.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = bm.M(f);
        }
        vvaVar.layout(M, textHeight, vvaVar.getMeasuredWidth() + M, vvaVar.getMeasuredHeight() + textHeight);
        if (!hi6.a0) {
            measuredWidth = bm.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - bm.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(ct8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
        setMeasuredDimension(size, bm.M(50.0f));
    }
}
