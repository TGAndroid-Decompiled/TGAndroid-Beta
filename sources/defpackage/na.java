package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class na extends FrameLayout {
    public final dra a;
    public final ImageView b;

    public na(Context context, ysb ysbVar) {
        super(context);
        int i;
        dra draVar = new dra(context);
        this.a = draVar;
        draVar.setTextSize(16);
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        draVar.setGravity(i);
        int i2 = ctb.L6;
        aub.W(draVar, i2, ysbVar);
        draVar.setTag(Integer.valueOf(i2));
        addView(draVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        draVar.l(ve6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(2131232578);
        Drawable drawable2 = getResources().getDrawable(2131232579);
        int i3 = ctb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        aub.x(this, drawable, i3, ysbVar, mode);
        aub.x(this, drawable2, ctb.k7, ysbVar, mode);
        imageView.setImageDrawable(new co2(drawable, drawable2));
        aub.h(ctb.h5, ysbVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        dra draVar = this.a;
        int textHeight = ((i4 - i2) - draVar.getTextHeight()) / 2;
        boolean z2 = ve6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - draVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = measuredWidth2 - gl.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 68.0f;
            }
            M = gl.M(f);
        }
        draVar.layout(M, textHeight, draVar.getMeasuredWidth() + M, draVar.getMeasuredHeight() + textHeight);
        if (!ve6.a0) {
            measuredWidth = gl.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - gl.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(yo8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
        setMeasuredDimension(size, gl.M(50.0f));
    }
}
