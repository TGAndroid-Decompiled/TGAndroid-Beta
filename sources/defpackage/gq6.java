package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class gq6 extends FrameLayout {
    public final hua a;
    public final hua b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final wie h;

    public gq6(Context context, wie wieVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = wieVar;
        hua huaVar = new hua(context);
        this.a = huaVar;
        cke.W(huaVar, aje.A6, wieVar);
        huaVar.setTextSize(16);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        huaVar.setGravity(i);
        addView(huaVar);
        hua huaVar2 = new hua(context);
        this.b = huaVar2;
        cke.W(huaVar2, aje.C6, wieVar);
        huaVar2.setTextSize(16);
        huaVar2.setGravity(ki6.a0 ? 3 : 5);
        addView(huaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cke.s(imageView, aje.g6, wieVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        hua huaVar = this.a;
        wie wieVar = this.h;
        cke.W(huaVar, i2, wieVar);
        huaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        cke.s(imageView, i, wieVar, mode);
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

    public hua getTextView() {
        return this.a;
    }

    public hua getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint V0;
        if (this.d) {
            int i = this.e;
            wie wieVar = this.h;
            if (i != 0) {
                aje.i0.setColor(aje.u0(i, wieVar));
            }
            float M = nm.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                V0 = aje.i0;
            } else {
                V0 = aje.V0(wieVar);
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
        hua huaVar = this.b;
        int textHeight = (i6 - huaVar.getTextHeight()) / 2;
        if (ki6.a0) {
            i5 = nm.M(24.0f);
        } else {
            i5 = 0;
        }
        huaVar.layout(i5, textHeight, huaVar.getMeasuredWidth() + i5, huaVar.getMeasuredHeight() + textHeight);
        hua huaVar2 = this.a;
        int textHeight2 = (i6 - huaVar2.getTextHeight()) / 2;
        if (!ki6.a0) {
            M = nm.M(this.f);
        } else {
            M = nm.M(24.0f);
        }
        huaVar2.layout(M, textHeight2, huaVar2.getMeasuredWidth() + M, huaVar2.getMeasuredHeight() + textHeight2);
        int M2 = nm.M(9.0f);
        boolean z2 = ki6.a0;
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
        this.b.measure(vs8.g(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
        this.a.measure(vs8.g(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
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
