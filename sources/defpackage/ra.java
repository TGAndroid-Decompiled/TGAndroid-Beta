package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ra extends FrameLayout {
    public final q4b a;
    public final ImageView b;

    public ra(Context context, z6c z6cVar) {
        super(context);
        int i;
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        q4bVar.setTextSize(16);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        q4bVar.setGravity(i);
        int i2 = d7c.F6;
        f8c.W(q4bVar, i2, z6cVar);
        q4bVar.setTag(Integer.valueOf(i2));
        addView(q4bVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        q4bVar.l(uo6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(2131232590);
        Drawable drawable2 = getResources().getDrawable(2131232591);
        int i3 = d7c.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.x(this, drawable, i3, z6cVar, mode);
        f8c.x(this, drawable2, d7c.e7, z6cVar, mode);
        imageView.setImageDrawable(new qr2(drawable, drawable2));
        f8c.h(d7c.b5, z6cVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        q4b q4bVar = this.a;
        int textHeight = ((i4 - i2) - q4bVar.getTextHeight()) / 2;
        boolean z2 = uo6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - q4bVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = measuredWidth2 - cn.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = cn.M(f);
        }
        q4bVar.layout(M, textHeight, q4bVar.getMeasuredWidth() + M, q4bVar.getMeasuredHeight() + textHeight);
        if (!uo6.a0) {
            measuredWidth = cn.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - cn.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(k09.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
        setMeasuredDimension(size, cn.M(50.0f));
    }
}
