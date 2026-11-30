package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class rl6 extends FrameLayout {
    public final xpa a;
    public final xpa b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public rl6(Context context) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        vsb.W(xpaVar, xrb.G6, null);
        xpaVar.setTextSize(16);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xpaVar.setGravity(i);
        addView(xpaVar);
        xpa xpaVar2 = new xpa(context);
        this.b = xpaVar2;
        vsb.W(xpaVar2, xrb.I6, null);
        xpaVar2.setTextSize(16);
        xpaVar2.setGravity(xd6.a0 ? 3 : 5);
        addView(xpaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vsb.s(imageView, xrb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        xpa xpaVar = this.a;
        vsb.W(xpaVar, i2, null);
        xpaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        vsb.s(imageView, i, null, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = hl.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return hl.M(56.0f);
    }

    public xpa getTextView() {
        return this.a;
    }

    public xpa getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint;
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                xrb.k0.setColor(xrb.w0(null, i, false));
            }
            float M = hl.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                paint = xrb.k0;
            } else {
                paint = xrb.j0;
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
        xpa xpaVar = this.b;
        int textHeight = (i6 - xpaVar.getTextHeight()) / 2;
        if (xd6.a0) {
            i5 = hl.M(24.0f);
        } else {
            i5 = 0;
        }
        xpaVar.layout(i5, textHeight, xpaVar.getMeasuredWidth() + i5, xpaVar.getMeasuredHeight() + textHeight);
        xpa xpaVar2 = this.a;
        int textHeight2 = (i6 - xpaVar2.getTextHeight()) / 2;
        if (!xd6.a0) {
            M = hl.M(this.f);
        } else {
            M = hl.M(24.0f);
        }
        xpaVar2.layout(M, textHeight2, xpaVar2.getMeasuredWidth() + M, xpaVar2.getMeasuredHeight() + textHeight2);
        int M2 = hl.M(9.0f);
        boolean z2 = xd6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = hl.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - hl.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = hl.M(48.0f);
        this.b.measure(tn8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), 1073741824));
        this.a.measure(tn8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), 1073741824));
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
