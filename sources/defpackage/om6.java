package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class om6 extends FrameLayout {
    public final era a;
    public final era b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public om6(Context context) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        era eraVar = new era(context);
        this.a = eraVar;
        cub.W(eraVar, etb.G6, null);
        eraVar.setTextSize(16);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        eraVar.setGravity(i);
        addView(eraVar);
        era eraVar2 = new era(context);
        this.b = eraVar2;
        cub.W(eraVar2, etb.I6, null);
        eraVar2.setTextSize(16);
        eraVar2.setGravity(ue6.a0 ? 3 : 5);
        addView(eraVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cub.s(imageView, etb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        era eraVar = this.a;
        cub.W(eraVar, i2, null);
        eraVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        cub.s(imageView, i, null, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = gl.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return gl.M(56.0f);
    }

    public era getTextView() {
        return this.a;
    }

    public era getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint;
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                etb.k0.setColor(etb.w0(null, i, false));
            }
            float M = gl.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                paint = etb.k0;
            } else {
                paint = etb.j0;
            }
            canvas.drawLine(M, measuredHeight, measuredWidth, measuredHeight2, paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int M;
        int measuredWidth;
        int i6 = i4 - i2;
        int i7 = i3 - i;
        era eraVar = this.b;
        int textHeight = (i6 - eraVar.getTextHeight()) / 2;
        if (ue6.a0) {
            i5 = gl.M(24.0f);
        } else {
            i5 = 0;
        }
        eraVar.layout(i5, textHeight, eraVar.getMeasuredWidth() + i5, eraVar.getMeasuredHeight() + textHeight);
        era eraVar2 = this.a;
        int textHeight2 = (i6 - eraVar2.getTextHeight()) / 2;
        if (!ue6.a0) {
            M = gl.M(this.f);
        } else {
            M = gl.M(24.0f);
        }
        eraVar2.layout(M, textHeight2, eraVar2.getMeasuredWidth() + M, eraVar2.getMeasuredHeight() + textHeight2);
        int M2 = gl.M(9.0f);
        boolean z2 = ue6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = gl.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - gl.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = gl.M(48.0f);
        this.b.measure(zo8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        this.a.measure(zo8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        setMeasuredDimension(size, getFullHeight() + (this.d ? 1 : 0));
    }

    public void setDividerColor(int i) {
        this.e = i;
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }

    public void setTextLeft(int i) {
        this.f = i;
        requestLayout();
    }
}
