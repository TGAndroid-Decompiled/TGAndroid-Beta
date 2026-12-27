package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class ow6 extends FrameLayout {
    public final i5b a;
    public final i5b b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final krd h;

    public ow6(Context context, krd krdVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = krdVar;
        i5b i5bVar = new i5b(context);
        this.a = i5bVar;
        qsd.W(i5bVar, ord.A6, krdVar);
        i5bVar.setTextSize(16);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        i5bVar.setGravity(i);
        addView(i5bVar);
        i5b i5bVar2 = new i5b(context);
        this.b = i5bVar2;
        qsd.W(i5bVar2, ord.C6, krdVar);
        i5bVar2.setTextSize(16);
        i5bVar2.setGravity(qo6.a0 ? 3 : 5);
        addView(i5bVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(imageView, ord.g6, krdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        i5b i5bVar = this.a;
        krd krdVar = this.h;
        qsd.W(i5bVar, i2, krdVar);
        i5bVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        qsd.s(imageView, i, krdVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = an.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return an.M(56.0f);
    }

    public i5b getTextView() {
        return this.a;
    }

    public i5b getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint V0;
        if (this.d) {
            int i = this.e;
            krd krdVar = this.h;
            if (i != 0) {
                ord.i0.setColor(ord.u0(i, krdVar));
            }
            float M = an.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                V0 = ord.i0;
            } else {
                V0 = ord.V0(krdVar);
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
        i5b i5bVar = this.b;
        int textHeight = (i6 - i5bVar.getTextHeight()) / 2;
        if (qo6.a0) {
            i5 = an.M(24.0f);
        } else {
            i5 = 0;
        }
        i5bVar.layout(i5, textHeight, i5bVar.getMeasuredWidth() + i5, i5bVar.getMeasuredHeight() + textHeight);
        i5b i5bVar2 = this.a;
        int textHeight2 = (i6 - i5bVar2.getTextHeight()) / 2;
        if (!qo6.a0) {
            M = an.M(this.f);
        } else {
            M = an.M(24.0f);
        }
        i5bVar2.layout(M, textHeight2, i5bVar2.getMeasuredWidth() + M, i5bVar2.getMeasuredHeight() + textHeight2);
        int M2 = an.M(9.0f);
        boolean z2 = qo6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = an.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - an.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = an.M(48.0f);
        this.b.measure(g19.g(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
        this.a.measure(g19.g(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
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
