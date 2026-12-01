package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class om6 extends FrameLayout {
    public final ara a;
    public final ara b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public om6(Context context) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        ara araVar = new ara(context);
        this.a = araVar;
        xtb.W(araVar, zsb.G6, null);
        araVar.setTextSize(16);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        araVar.setGravity(i);
        addView(araVar);
        ara araVar2 = new ara(context);
        this.b = araVar2;
        xtb.W(araVar2, zsb.I6, null);
        araVar2.setTextSize(16);
        araVar2.setGravity(ue6.a0 ? 3 : 5);
        addView(araVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        xtb.s(imageView, zsb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        ara araVar = this.a;
        xtb.W(araVar, i2, null);
        araVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        xtb.s(imageView, i, null, mode);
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

    public ara getTextView() {
        return this.a;
    }

    public ara getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint;
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                zsb.k0.setColor(zsb.w0(null, i, false));
            }
            float M = gl.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                paint = zsb.k0;
            } else {
                paint = zsb.j0;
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
        ara araVar = this.b;
        int textHeight = (i6 - araVar.getTextHeight()) / 2;
        if (ue6.a0) {
            i5 = gl.M(24.0f);
        } else {
            i5 = 0;
        }
        araVar.layout(i5, textHeight, araVar.getMeasuredWidth() + i5, araVar.getMeasuredHeight() + textHeight);
        ara araVar2 = this.a;
        int textHeight2 = (i6 - araVar2.getTextHeight()) / 2;
        if (!ue6.a0) {
            M = gl.M(this.f);
        } else {
            M = gl.M(24.0f);
        }
        araVar2.layout(M, textHeight2, araVar2.getMeasuredWidth() + M, araVar2.getMeasuredHeight() + textHeight2);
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
        this.b.measure(vo8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        this.a.measure(vo8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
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
