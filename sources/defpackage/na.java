package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class na extends FrameLayout {
    public final qoa a;
    public final ImageView b;

    public na(Context context, kqb kqbVar) {
        super(context);
        int i;
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        qoaVar.setTextSize(16);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        qoaVar.setGravity(i);
        int i2 = pqb.L6;
        nrb.W(qoaVar, i2, kqbVar);
        qoaVar.setTag(Integer.valueOf(i2));
        addView(qoaVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        qoaVar.l(sc6.M0(2131753588, null), false);
        Drawable drawable = getResources().getDrawable(2131232578);
        Drawable drawable2 = getResources().getDrawable(2131232579);
        int i3 = pqb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.x(this, drawable, i3, kqbVar, mode);
        nrb.x(this, drawable2, pqb.k7, kqbVar, mode);
        imageView.setImageDrawable(new in2(drawable, drawable2));
        nrb.h(pqb.h5, kqbVar, this);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        int i5 = i3 - i;
        qoa qoaVar = this.a;
        int textHeight = ((i4 - i2) - qoaVar.getTextHeight()) / 2;
        boolean z2 = sc6.a0;
        float f = 23.0f;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - qoaVar.getMeasuredWidth();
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
        qoaVar.layout(M, textHeight, qoaVar.getMeasuredWidth() + M, qoaVar.getMeasuredHeight() + textHeight);
        if (!sc6.a0) {
            measuredWidth = gl.M(24.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - gl.M(24.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.a.measure(km8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
        setMeasuredDimension(size, gl.M(50.0f));
    }
}
