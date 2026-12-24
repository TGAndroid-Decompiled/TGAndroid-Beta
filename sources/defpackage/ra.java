package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ra extends FrameLayout {
    public final p5b a;
    public final ImageView b;

    public ra(Context context, h8c h8cVar) {
        super(context);
        int i;
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        p5bVar.setTextSize(16);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        p5bVar.setGravity(i);
        int i2 = l8c.F6;
        n9c.W(p5bVar, i2, h8cVar);
        p5bVar.setTag(Integer.valueOf(i2));
        addView(p5bVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        p5bVar.l(xo6.M0(2131753558, null), false);
        Drawable drawable = getResources().getDrawable(2131232590);
        Drawable drawable2 = getResources().getDrawable(2131232591);
        int i3 = l8c.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.x(this, drawable, i3, h8cVar, mode);
        n9c.x(this, drawable2, l8c.e7, h8cVar, mode);
        imageView.setImageDrawable(new sr2(drawable, drawable2));
        n9c.h(l8c.b5, h8cVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        p5b p5bVar = this.a;
        int textHeight = ((i4 - i2) - p5bVar.getTextHeight()) / 2;
        boolean z2 = xo6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - p5bVar.getMeasuredWidth();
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
        p5bVar.layout(M, textHeight, p5bVar.getMeasuredWidth() + M, p5bVar.getMeasuredHeight() + textHeight);
        if (!xo6.a0) {
            measuredWidth = cn.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - cn.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(j19.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
        setMeasuredDimension(size, cn.M(50.0f));
    }
}
