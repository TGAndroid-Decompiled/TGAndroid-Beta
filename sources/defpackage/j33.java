package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class j33 extends FrameLayout {
    public final era a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public j33(int i, atb atbVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        era eraVar = new era(context);
        this.a = eraVar;
        eraVar.setTextSize(16);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        eraVar.setGravity(i2);
        int i3 = etb.o6;
        cub.W(eraVar, i3, atbVar);
        eraVar.setTag(Integer.valueOf(i3));
        addView(eraVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.c) {
            canvas.drawLine(gl.M(this.d), getMeasuredHeight() - 1, gl.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), etb.j0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        era eraVar = this.a;
        int textHeight = ((i4 - i2) - eraVar.getTextHeight()) / 2;
        boolean z2 = ue6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - eraVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f2 = this.d;
            } else {
                f2 = 25.0f;
            }
            M = measuredWidth2 - gl.M(f2);
        } else {
            if (imageView.getVisibility() == 0) {
                f = this.d;
            } else {
                f = 25.0f;
            }
            M = gl.M(f);
        }
        eraVar.layout(M, textHeight, eraVar.getMeasuredWidth() + M, eraVar.getMeasuredHeight() + textHeight);
        if (!ue6.a0) {
            measuredWidth = (gl.M(this.d) - imageView.getMeasuredWidth()) / 2;
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - gl.M(25.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = gl.a;
        this.a.measure(zo8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
        setMeasuredDimension(size, gl.M(50.0f));
    }
}
