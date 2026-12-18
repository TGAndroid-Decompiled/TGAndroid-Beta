package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ra extends FrameLayout {
    public final t3b a;
    public final ImageView b;

    public ra(Context context, f6c f6cVar) {
        super(context);
        int i;
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        t3bVar.setTextSize(16);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        t3bVar.setGravity(i);
        int i2 = j6c.F6;
        m7c.W(t3bVar, i2, f6cVar);
        t3bVar.setTag(Integer.valueOf(i2));
        addView(t3bVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        t3bVar.l(on6.M0(2131753590, null), false);
        Drawable drawable = getResources().getDrawable(2131232589);
        Drawable drawable2 = getResources().getDrawable(2131232590);
        int i3 = j6c.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.x(this, drawable, i3, f6cVar, mode);
        m7c.x(this, drawable2, j6c.e7, f6cVar, mode);
        imageView.setImageDrawable(new pq2(drawable, drawable2));
        m7c.h(j6c.b5, f6cVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        t3b t3bVar = this.a;
        int textHeight = ((i4 - i2) - t3bVar.getTextHeight()) / 2;
        boolean z2 = on6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - t3bVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = measuredWidth2 - cm.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = cm.M(f);
        }
        t3bVar.layout(M, textHeight, t3bVar.getMeasuredWidth() + M, t3bVar.getMeasuredHeight() + textHeight);
        if (!on6.a0) {
            measuredWidth = cm.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - cm.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(wz8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), 1073741824));
        setMeasuredDimension(size, cm.M(50.0f));
    }
}
