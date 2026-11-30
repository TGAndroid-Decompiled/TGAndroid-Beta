package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class o23 extends FrameLayout {
    public final qoa a;
    public final ImageView b;
    public boolean c;
    public byte d;

    public o23(int i, kqb kqbVar, Context context) {
        super(context);
        int i2;
        this.d = i;
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        qoaVar.setTextSize(16);
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        qoaVar.setGravity(i2);
        int i3 = pqb.o6;
        nrb.W(qoaVar, i3, kqbVar);
        qoaVar.setTag(Integer.valueOf(i3));
        addView(qoaVar);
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
            canvas.drawLine(gl.M(this.d), getMeasuredHeight() - 1, gl.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), pqb.j0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int M;
        int measuredWidth;
        float f2;
        int i5 = i3 - i;
        qoa qoaVar = this.a;
        int textHeight = ((i4 - i2) - qoaVar.getTextHeight()) / 2;
        boolean z2 = sc6.a0;
        ImageView imageView = this.b;
        if (z2) {
            int measuredWidth2 = getMeasuredWidth() - qoaVar.getMeasuredWidth();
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
        qoaVar.layout(M, textHeight, qoaVar.getMeasuredWidth() + M, qoaVar.getMeasuredHeight() + textHeight);
        if (!sc6.a0) {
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
        this.a.measure(km8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
        setMeasuredDimension(size, gl.M(50.0f));
    }
}
