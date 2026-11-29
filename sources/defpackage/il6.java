package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class il6 extends FrameLayout {
    public final yoa a;
    public final yoa b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public il6(Context context) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        asb.W(yoaVar, brb.G6, null);
        yoaVar.setTextSize(16);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        yoaVar.setGravity(i);
        addView(yoaVar);
        yoa yoaVar2 = new yoa(context);
        this.b = yoaVar2;
        asb.W(yoaVar2, brb.I6, null);
        yoaVar2.setTextSize(16);
        yoaVar2.setGravity(nd6.a0 ? 3 : 5);
        addView(yoaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView, brb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        yoa yoaVar = this.a;
        asb.W(yoaVar, i2, null);
        yoaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        asb.s(imageView, i, null, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int L = hm.L(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, L, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return hm.L(56.0f);
    }

    public yoa getTextView() {
        return this.a;
    }

    public yoa getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint;
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                brb.k0.setColor(brb.w0(null, i, false));
            }
            float L = hm.L(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                paint = brb.k0;
            } else {
                paint = brb.j0;
            }
            canvas.drawLine(L, measuredHeight, measuredWidth, measuredHeight2, paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int L;
        int measuredWidth;
        int i6 = i4 - i2;
        int i7 = i3 - i;
        yoa yoaVar = this.b;
        int textHeight = (i6 - yoaVar.getTextHeight()) / 2;
        if (nd6.a0) {
            i5 = hm.L(24.0f);
        } else {
            i5 = 0;
        }
        yoaVar.layout(i5, textHeight, yoaVar.getMeasuredWidth() + i5, yoaVar.getMeasuredHeight() + textHeight);
        yoa yoaVar2 = this.a;
        int textHeight2 = (i6 - yoaVar2.getTextHeight()) / 2;
        if (!nd6.a0) {
            L = hm.L(this.f);
        } else {
            L = hm.L(24.0f);
        }
        yoaVar2.layout(L, textHeight2, yoaVar2.getMeasuredWidth() + L, yoaVar2.getMeasuredHeight() + textHeight2);
        int L2 = hm.L(9.0f);
        boolean z2 = nd6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = hm.L(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - hm.L(21.0f);
        }
        imageView.layout(measuredWidth, L2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + L2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int L = hm.L(48.0f);
        this.b.measure(um8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
        this.a.measure(um8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(L, Integer.MIN_VALUE));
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
