package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class cq6 extends FrameLayout {
    public final wva a;
    public final wva b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final ayb h;

    public cq6(Context context, ayb aybVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = aybVar;
        wva wvaVar = new wva(context);
        this.a = wvaVar;
        gzb.W(wvaVar, eyb.A6, aybVar);
        wvaVar.setTextSize(16);
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        wvaVar.setGravity(i);
        addView(wvaVar);
        wva wvaVar2 = new wva(context);
        this.b = wvaVar2;
        gzb.W(wvaVar2, eyb.C6, aybVar);
        wvaVar2.setTextSize(16);
        wvaVar2.setGravity(ii6.a0 ? 3 : 5);
        addView(wvaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gzb.s(imageView, eyb.g6, aybVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        wva wvaVar = this.a;
        ayb aybVar = this.h;
        gzb.W(wvaVar, i2, aybVar);
        wvaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        gzb.s(imageView, i, aybVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = bm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return bm.M(56.0f);
    }

    public wva getTextView() {
        return this.a;
    }

    public wva getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint T0;
        if (this.d) {
            int i = this.e;
            ayb aybVar = this.h;
            if (i != 0) {
                eyb.i0.setColor(eyb.u0(i, aybVar));
            }
            float M = bm.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                T0 = eyb.i0;
            } else {
                T0 = eyb.T0(aybVar);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth, measuredHeight2, T0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int M;
        int measuredWidth;
        int i6 = i4 - i2;
        int i7 = i3 - i;
        wva wvaVar = this.b;
        int textHeight = (i6 - wvaVar.getTextHeight()) / 2;
        if (ii6.a0) {
            i5 = bm.M(24.0f);
        } else {
            i5 = 0;
        }
        wvaVar.layout(i5, textHeight, wvaVar.getMeasuredWidth() + i5, wvaVar.getMeasuredHeight() + textHeight);
        wva wvaVar2 = this.a;
        int textHeight2 = (i6 - wvaVar2.getTextHeight()) / 2;
        if (!ii6.a0) {
            M = bm.M(this.f);
        } else {
            M = bm.M(24.0f);
        }
        wvaVar2.layout(M, textHeight2, wvaVar2.getMeasuredWidth() + M, wvaVar2.getMeasuredHeight() + textHeight2);
        int M2 = bm.M(9.0f);
        boolean z2 = ii6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = bm.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - bm.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(48.0f);
        this.b.measure(dt8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.a.measure(dt8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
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
