package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class fp6 extends FrameLayout {
    public final kua a;
    public final kua b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final ewb h;

    public fp6(Context context, ewb ewbVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = ewbVar;
        kua kuaVar = new kua(context);
        this.a = kuaVar;
        hxb.W(kuaVar, jwb.G6, ewbVar);
        kuaVar.setTextSize(16);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kuaVar.setGravity(i);
        addView(kuaVar);
        kua kuaVar2 = new kua(context);
        this.b = kuaVar2;
        hxb.W(kuaVar2, jwb.I6, ewbVar);
        kuaVar2.setTextSize(16);
        kuaVar2.setGravity(jh6.a0 ? 3 : 5);
        addView(kuaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(imageView, jwb.m6, ewbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        kua kuaVar = this.a;
        ewb ewbVar = this.h;
        hxb.W(kuaVar, i2, ewbVar);
        kuaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        hxb.s(imageView, i, ewbVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = am.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return am.M(56.0f);
    }

    public kua getTextView() {
        return this.a;
    }

    public kua getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint V0;
        if (this.d) {
            int i = this.e;
            ewb ewbVar = this.h;
            if (i != 0) {
                jwb.k0.setColor(jwb.w0(i, ewbVar));
            }
            float M = am.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                V0 = jwb.k0;
            } else {
                V0 = jwb.V0("paintDivider", ewbVar);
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
        kua kuaVar = this.b;
        int textHeight = (i6 - kuaVar.getTextHeight()) / 2;
        if (jh6.a0) {
            i5 = am.M(24.0f);
        } else {
            i5 = 0;
        }
        kuaVar.layout(i5, textHeight, kuaVar.getMeasuredWidth() + i5, kuaVar.getMeasuredHeight() + textHeight);
        kua kuaVar2 = this.a;
        int textHeight2 = (i6 - kuaVar2.getTextHeight()) / 2;
        if (!jh6.a0) {
            M = am.M(this.f);
        } else {
            M = am.M(24.0f);
        }
        kuaVar2.layout(M, textHeight2, kuaVar2.getMeasuredWidth() + M, kuaVar2.getMeasuredHeight() + textHeight2);
        int M2 = am.M(9.0f);
        boolean z2 = jh6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = am.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - am.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = am.M(48.0f);
        this.b.measure(zr8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
        this.a.measure(zr8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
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
