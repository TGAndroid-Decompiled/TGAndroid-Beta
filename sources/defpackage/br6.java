package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class br6 extends FrameLayout {
    public final bwa a;
    public final bwa b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final ule h;

    public br6(Context context, ule uleVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = uleVar;
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        ane.W(bwaVar, yle.A6, uleVar);
        bwaVar.setTextSize(16);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        bwaVar.setGravity(i);
        addView(bwaVar);
        bwa bwaVar2 = new bwa(context);
        this.b = bwaVar2;
        ane.W(bwaVar2, yle.C6, uleVar);
        bwaVar2.setTextSize(16);
        bwaVar2.setGravity(fj6.a0 ? 3 : 5);
        addView(bwaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ane.s(imageView, yle.g6, uleVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        bwa bwaVar = this.a;
        ule uleVar = this.h;
        ane.W(bwaVar, i2, uleVar);
        bwaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        ane.s(imageView, i, uleVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = nm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return nm.M(56.0f);
    }

    public bwa getTextView() {
        return this.a;
    }

    public bwa getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint V0;
        if (this.d) {
            int i = this.e;
            ule uleVar = this.h;
            if (i != 0) {
                yle.i0.setColor(yle.u0(i, uleVar));
            }
            float M = nm.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                V0 = yle.i0;
            } else {
                V0 = yle.V0(uleVar);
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
        bwa bwaVar = this.b;
        int textHeight = (i6 - bwaVar.getTextHeight()) / 2;
        if (fj6.a0) {
            i5 = nm.M(24.0f);
        } else {
            i5 = 0;
        }
        bwaVar.layout(i5, textHeight, bwaVar.getMeasuredWidth() + i5, bwaVar.getMeasuredHeight() + textHeight);
        bwa bwaVar2 = this.a;
        int textHeight2 = (i6 - bwaVar2.getTextHeight()) / 2;
        if (!fj6.a0) {
            M = nm.M(this.f);
        } else {
            M = nm.M(24.0f);
        }
        bwaVar2.layout(M, textHeight2, bwaVar2.getMeasuredWidth() + M, bwaVar2.getMeasuredHeight() + textHeight2);
        int M2 = nm.M(9.0f);
        boolean z2 = fj6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = nm.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - nm.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = nm.M(48.0f);
        this.b.measure(nu8.g(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
        this.a.measure(nu8.g(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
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
