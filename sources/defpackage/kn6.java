package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class kn6 extends FrameLayout {
    public final kpa a;
    public final kpa b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final wue h;

    public kn6(Context context, wue wueVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = wueVar;
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        bwe.W(kpaVar, ave.A6, wueVar);
        kpaVar.setTextSize(16);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kpaVar.setGravity(i);
        addView(kpaVar);
        kpa kpaVar2 = new kpa(context);
        this.b = kpaVar2;
        bwe.W(kpaVar2, ave.C6, wueVar);
        kpaVar2.setTextSize(16);
        kpaVar2.setGravity(rf6.a0 ? 3 : 5);
        addView(kpaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.g6, wueVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        kpa kpaVar = this.a;
        wue wueVar = this.h;
        bwe.W(kpaVar, i2, wueVar);
        kpaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        bwe.s(imageView, i, wueVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = pm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return pm.M(56.0f);
    }

    public kpa getTextView() {
        return this.a;
    }

    public kpa getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint V0;
        if (this.d) {
            int i = this.e;
            wue wueVar = this.h;
            if (i != 0) {
                ave.i0.setColor(ave.u0(i, wueVar));
            }
            float M = pm.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                V0 = ave.i0;
            } else {
                V0 = ave.V0(wueVar);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth, measuredHeight2, V0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int M;
        int measuredWidth;
        int i6 = i4 - i2;
        int i7 = i3 - i;
        kpa kpaVar = this.b;
        int textHeight = (i6 - kpaVar.getTextHeight()) / 2;
        if (rf6.a0) {
            i5 = pm.M(24.0f);
        } else {
            i5 = 0;
        }
        kpaVar.layout(i5, textHeight, kpaVar.getMeasuredWidth() + i5, kpaVar.getMeasuredHeight() + textHeight);
        kpa kpaVar2 = this.a;
        int textHeight2 = (i6 - kpaVar2.getTextHeight()) / 2;
        if (!rf6.a0) {
            M = pm.M(this.f);
        } else {
            M = pm.M(24.0f);
        }
        kpaVar2.layout(M, textHeight2, kpaVar2.getMeasuredWidth() + M, kpaVar2.getMeasuredHeight() + textHeight2);
        int M2 = pm.M(9.0f);
        boolean z2 = rf6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = pm.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - pm.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = pm.M(48.0f);
        this.b.measure(qp8.g(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
        this.a.measure(qp8.g(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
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
