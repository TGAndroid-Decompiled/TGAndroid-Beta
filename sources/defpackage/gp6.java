package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class gp6 extends FrameLayout {
    public final qua a;
    public final qua b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final iwb h;

    public gp6(Context context, iwb iwbVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = iwbVar;
        qua quaVar = new qua(context);
        this.a = quaVar;
        lxb.W(quaVar, nwb.G6, iwbVar);
        quaVar.setTextSize(16);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        quaVar.setGravity(i);
        addView(quaVar);
        qua quaVar2 = new qua(context);
        this.b = quaVar2;
        lxb.W(quaVar2, nwb.I6, iwbVar);
        quaVar2.setTextSize(16);
        quaVar2.setGravity(kh6.a0 ? 3 : 5);
        addView(quaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        lxb.s(imageView, nwb.m6, iwbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        qua quaVar = this.a;
        iwb iwbVar = this.h;
        lxb.W(quaVar, i2, iwbVar);
        quaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        lxb.s(imageView, i, iwbVar, mode);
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

    public qua getTextView() {
        return this.a;
    }

    public qua getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint V0;
        if (this.d) {
            int i = this.e;
            iwb iwbVar = this.h;
            if (i != 0) {
                nwb.k0.setColor(nwb.w0(i, iwbVar));
            }
            float M = bm.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                V0 = nwb.k0;
            } else {
                V0 = nwb.V0("paintDivider", iwbVar);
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
        qua quaVar = this.b;
        int textHeight = (i6 - quaVar.getTextHeight()) / 2;
        if (kh6.a0) {
            i5 = bm.M(24.0f);
        } else {
            i5 = 0;
        }
        quaVar.layout(i5, textHeight, quaVar.getMeasuredWidth() + i5, quaVar.getMeasuredHeight() + textHeight);
        qua quaVar2 = this.a;
        int textHeight2 = (i6 - quaVar2.getTextHeight()) / 2;
        if (!kh6.a0) {
            M = bm.M(this.f);
        } else {
            M = bm.M(24.0f);
        }
        quaVar2.layout(M, textHeight2, quaVar2.getMeasuredWidth() + M, quaVar2.getMeasuredHeight() + textHeight2);
        int M2 = bm.M(9.0f);
        boolean z2 = kh6.a0;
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
        this.b.measure(js8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.a.measure(js8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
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
