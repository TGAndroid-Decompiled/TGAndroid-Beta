package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class uq6 extends FrameLayout {
    public final xxa a;
    public final xxa b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final k0c h;

    public uq6(Context context, k0c k0cVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = k0cVar;
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        r1c.W(xxaVar, p0c.A6, k0cVar);
        xxaVar.setTextSize(16);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xxaVar.setGravity(i);
        addView(xxaVar);
        xxa xxaVar2 = new xxa(context);
        this.b = xxaVar2;
        r1c.W(xxaVar2, p0c.C6, k0cVar);
        xxaVar2.setTextSize(16);
        xxaVar2.setGravity(wi6.a0 ? 3 : 5);
        addView(xxaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        r1c.s(imageView, p0c.g6, k0cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        xxa xxaVar = this.a;
        k0c k0cVar = this.h;
        r1c.W(xxaVar, i2, k0cVar);
        xxaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        r1c.s(imageView, i, k0cVar, mode);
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

    public xxa getTextView() {
        return this.a;
    }

    public xxa getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint U0;
        if (this.d) {
            int i = this.e;
            k0c k0cVar = this.h;
            if (i != 0) {
                p0c.i0.setColor(p0c.u0(i, k0cVar));
            }
            float M = bm.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                U0 = p0c.i0;
            } else {
                U0 = p0c.U0(k0cVar);
            }
            canvas.drawLine(M, measuredHeight, measuredWidth, measuredHeight2, U0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int M;
        int measuredWidth;
        int i6 = i4 - i2;
        int i7 = i3 - i;
        xxa xxaVar = this.b;
        int textHeight = (i6 - xxaVar.getTextHeight()) / 2;
        if (wi6.a0) {
            i5 = bm.M(24.0f);
        } else {
            i5 = 0;
        }
        xxaVar.layout(i5, textHeight, xxaVar.getMeasuredWidth() + i5, xxaVar.getMeasuredHeight() + textHeight);
        xxa xxaVar2 = this.a;
        int textHeight2 = (i6 - xxaVar2.getTextHeight()) / 2;
        if (!wi6.a0) {
            M = bm.M(this.f);
        } else {
            M = bm.M(24.0f);
        }
        xxaVar2.layout(M, textHeight2, xxaVar2.getMeasuredWidth() + M, xxaVar2.getMeasuredHeight() + textHeight2);
        int M2 = bm.M(9.0f);
        boolean z2 = wi6.a0;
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
        this.b.measure(vu8.g(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.a.measure(vu8.g(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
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
