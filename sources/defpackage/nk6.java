package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class nk6 extends FrameLayout {
    public final qoa a;
    public final qoa b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public nk6(Context context) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        nrb.W(qoaVar, pqb.G6, null);
        qoaVar.setTextSize(16);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        qoaVar.setGravity(i);
        addView(qoaVar);
        qoa qoaVar2 = new qoa(context);
        this.b = qoaVar2;
        nrb.W(qoaVar2, pqb.I6, null);
        qoaVar2.setTextSize(16);
        qoaVar2.setGravity(sc6.a0 ? 3 : 5);
        addView(qoaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        nrb.s(imageView, pqb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        qoa qoaVar = this.a;
        nrb.W(qoaVar, i2, null);
        qoaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        nrb.s(imageView, i, null, mode);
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

    public qoa getTextView() {
        return this.a;
    }

    public qoa getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint;
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                pqb.k0.setColor(pqb.w0(null, i, false));
            }
            float M = gl.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                paint = pqb.k0;
            } else {
                paint = pqb.j0;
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
        qoa qoaVar = this.b;
        int textHeight = (i6 - qoaVar.getTextHeight()) / 2;
        if (sc6.a0) {
            i5 = gl.M(24.0f);
        } else {
            i5 = 0;
        }
        qoaVar.layout(i5, textHeight, qoaVar.getMeasuredWidth() + i5, qoaVar.getMeasuredHeight() + textHeight);
        qoa qoaVar2 = this.a;
        int textHeight2 = (i6 - qoaVar2.getTextHeight()) / 2;
        if (!sc6.a0) {
            M = gl.M(this.f);
        } else {
            M = gl.M(24.0f);
        }
        qoaVar2.layout(M, textHeight2, qoaVar2.getMeasuredWidth() + M, qoaVar2.getMeasuredHeight() + textHeight2);
        int M2 = gl.M(9.0f);
        boolean z2 = sc6.a0;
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
        this.b.measure(km8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        this.a.measure(km8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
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
