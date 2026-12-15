package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class eq6 extends FrameLayout {
    public final yva a;
    public final yva b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final cyb h;

    public eq6(Context context, cyb cybVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = cybVar;
        yva yvaVar = new yva(context);
        this.a = yvaVar;
        izb.W(yvaVar, gyb.A6, cybVar);
        yvaVar.setTextSize(16);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        yvaVar.setGravity(i);
        addView(yvaVar);
        yva yvaVar2 = new yva(context);
        this.b = yvaVar2;
        izb.W(yvaVar2, gyb.C6, cybVar);
        yvaVar2.setTextSize(16);
        yvaVar2.setGravity(ki6.a0 ? 3 : 5);
        addView(yvaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        izb.s(imageView, gyb.g6, cybVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        yva yvaVar = this.a;
        cyb cybVar = this.h;
        izb.W(yvaVar, i2, cybVar);
        yvaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        izb.s(imageView, i, cybVar, mode);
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

    public yva getTextView() {
        return this.a;
    }

    public yva getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint T0;
        if (this.d) {
            int i = this.e;
            cyb cybVar = this.h;
            if (i != 0) {
                gyb.i0.setColor(gyb.u0(i, cybVar));
            }
            float M = bm.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                T0 = gyb.i0;
            } else {
                T0 = gyb.T0(cybVar);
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
        yva yvaVar = this.b;
        int textHeight = (i6 - yvaVar.getTextHeight()) / 2;
        if (ki6.a0) {
            i5 = bm.M(24.0f);
        } else {
            i5 = 0;
        }
        yvaVar.layout(i5, textHeight, yvaVar.getMeasuredWidth() + i5, yvaVar.getMeasuredHeight() + textHeight);
        yva yvaVar2 = this.a;
        int textHeight2 = (i6 - yvaVar2.getTextHeight()) / 2;
        if (!ki6.a0) {
            M = bm.M(this.f);
        } else {
            M = bm.M(24.0f);
        }
        yvaVar2.layout(M, textHeight2, yvaVar2.getMeasuredWidth() + M, yvaVar2.getMeasuredHeight() + textHeight2);
        int M2 = bm.M(9.0f);
        boolean z2 = ki6.a0;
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
        this.b.measure(ft8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.a.measure(ft8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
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
