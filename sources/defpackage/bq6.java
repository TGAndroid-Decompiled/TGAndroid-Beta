package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class bq6 extends FrameLayout {
    public final vva a;
    public final vva b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final yxb h;

    public bq6(Context context, yxb yxbVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = yxbVar;
        vva vvaVar = new vva(context);
        this.a = vvaVar;
        ezb.W(vvaVar, cyb.A6, yxbVar);
        vvaVar.setTextSize(16);
        if (hi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        vvaVar.setGravity(i);
        addView(vvaVar);
        vva vvaVar2 = new vva(context);
        this.b = vvaVar2;
        ezb.W(vvaVar2, cyb.C6, yxbVar);
        vvaVar2.setTextSize(16);
        vvaVar2.setGravity(hi6.a0 ? 3 : 5);
        addView(vvaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ezb.s(imageView, cyb.g6, yxbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        vva vvaVar = this.a;
        yxb yxbVar = this.h;
        ezb.W(vvaVar, i2, yxbVar);
        vvaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        ezb.s(imageView, i, yxbVar, mode);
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

    public vva getTextView() {
        return this.a;
    }

    public vva getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint T0;
        if (this.d) {
            int i = this.e;
            yxb yxbVar = this.h;
            if (i != 0) {
                cyb.i0.setColor(cyb.u0(i, yxbVar));
            }
            float M = bm.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                T0 = cyb.i0;
            } else {
                T0 = cyb.T0(yxbVar);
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
        vva vvaVar = this.b;
        int textHeight = (i6 - vvaVar.getTextHeight()) / 2;
        if (hi6.a0) {
            i5 = bm.M(24.0f);
        } else {
            i5 = 0;
        }
        vvaVar.layout(i5, textHeight, vvaVar.getMeasuredWidth() + i5, vvaVar.getMeasuredHeight() + textHeight);
        vva vvaVar2 = this.a;
        int textHeight2 = (i6 - vvaVar2.getTextHeight()) / 2;
        if (!hi6.a0) {
            M = bm.M(this.f);
        } else {
            M = bm.M(24.0f);
        }
        vvaVar2.layout(M, textHeight2, vvaVar2.getMeasuredWidth() + M, vvaVar2.getMeasuredHeight() + textHeight2);
        int M2 = bm.M(9.0f);
        boolean z2 = hi6.a0;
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
        this.b.measure(ct8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.a.measure(ct8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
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
