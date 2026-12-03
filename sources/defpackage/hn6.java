package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class hn6 extends FrameLayout {
    public final tra a;
    public final tra b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public hn6(Context context) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        tra traVar = new tra(context);
        this.a = traVar;
        uub.W(traVar, wtb.G6, null);
        traVar.setTextSize(16);
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        traVar.setGravity(i);
        addView(traVar);
        tra traVar2 = new tra(context);
        this.b = traVar2;
        uub.W(traVar2, wtb.I6, null);
        traVar2.setTextSize(16);
        traVar2.setGravity(of6.a0 ? 3 : 5);
        addView(traVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView, wtb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        tra traVar = this.a;
        uub.W(traVar, i2, null);
        traVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        uub.s(imageView, i, null, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = ol.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return ol.M(56.0f);
    }

    public tra getTextView() {
        return this.a;
    }

    public tra getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint;
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                wtb.k0.setColor(wtb.w0(null, i, false));
            }
            float M = ol.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                paint = wtb.k0;
            } else {
                paint = wtb.j0;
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
        tra traVar = this.b;
        int textHeight = (i6 - traVar.getTextHeight()) / 2;
        if (of6.a0) {
            i5 = ol.M(24.0f);
        } else {
            i5 = 0;
        }
        traVar.layout(i5, textHeight, traVar.getMeasuredWidth() + i5, traVar.getMeasuredHeight() + textHeight);
        tra traVar2 = this.a;
        int textHeight2 = (i6 - traVar2.getTextHeight()) / 2;
        if (!of6.a0) {
            M = ol.M(this.f);
        } else {
            M = ol.M(24.0f);
        }
        traVar2.layout(M, textHeight2, traVar2.getMeasuredWidth() + M, traVar2.getMeasuredHeight() + textHeight2);
        int M2 = ol.M(9.0f);
        boolean z2 = of6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = ol.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - ol.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = ol.M(48.0f);
        this.b.measure(np8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
        this.a.measure(np8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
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
