package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class sw6 extends FrameLayout {
    public final q4b a;
    public final q4b b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final z6c h;

    public sw6(Context context, z6c z6cVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = z6cVar;
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        f8c.W(q4bVar, d7c.A6, z6cVar);
        q4bVar.setTextSize(16);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        q4bVar.setGravity(i);
        addView(q4bVar);
        q4b q4bVar2 = new q4b(context);
        this.b = q4bVar2;
        f8c.W(q4bVar2, d7c.C6, z6cVar);
        q4bVar2.setTextSize(16);
        q4bVar2.setGravity(uo6.a0 ? 3 : 5);
        addView(q4bVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        f8c.s(imageView, d7c.g6, z6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        q4b q4bVar = this.a;
        z6c z6cVar = this.h;
        f8c.W(q4bVar, i2, z6cVar);
        q4bVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        f8c.s(imageView, i, z6cVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = cn.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return cn.M(56.0f);
    }

    public q4b getTextView() {
        return this.a;
    }

    public q4b getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint V0;
        if (this.d) {
            int i = this.e;
            z6c z6cVar = this.h;
            if (i != 0) {
                d7c.i0.setColor(d7c.u0(i, z6cVar));
            }
            float M = cn.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                V0 = d7c.i0;
            } else {
                V0 = d7c.V0(z6cVar);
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
        q4b q4bVar = this.b;
        int textHeight = (i6 - q4bVar.getTextHeight()) / 2;
        if (uo6.a0) {
            i5 = cn.M(24.0f);
        } else {
            i5 = 0;
        }
        q4bVar.layout(i5, textHeight, q4bVar.getMeasuredWidth() + i5, q4bVar.getMeasuredHeight() + textHeight);
        q4b q4bVar2 = this.a;
        int textHeight2 = (i6 - q4bVar2.getTextHeight()) / 2;
        if (!uo6.a0) {
            M = cn.M(this.f);
        } else {
            M = cn.M(24.0f);
        }
        q4bVar2.layout(M, textHeight2, q4bVar2.getMeasuredWidth() + M, q4bVar2.getMeasuredHeight() + textHeight2);
        int M2 = cn.M(9.0f);
        boolean z2 = uo6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = cn.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - cn.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = cn.M(48.0f);
        this.b.measure(k09.g(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
        this.a.measure(k09.g(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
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
