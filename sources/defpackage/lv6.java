package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class lv6 extends FrameLayout {
    public final t3b a;
    public final t3b b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final f6c h;

    public lv6(Context context, f6c f6cVar) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        this.h = f6cVar;
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        m7c.W(t3bVar, j6c.A6, f6cVar);
        t3bVar.setTextSize(16);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        t3bVar.setGravity(i);
        addView(t3bVar);
        t3b t3bVar2 = new t3b(context);
        this.b = t3bVar2;
        m7c.W(t3bVar2, j6c.C6, f6cVar);
        t3bVar2.setTextSize(16);
        t3bVar2.setGravity(on6.a0 ? 3 : 5);
        addView(t3bVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView, j6c.g6, f6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        t3b t3bVar = this.a;
        f6c f6cVar = this.h;
        m7c.W(t3bVar, i2, f6cVar);
        t3bVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        m7c.s(imageView, i, f6cVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = cm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return cm.M(56.0f);
    }

    public t3b getTextView() {
        return this.a;
    }

    public t3b getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint T0;
        if (this.d) {
            int i = this.e;
            f6c f6cVar = this.h;
            if (i != 0) {
                j6c.i0.setColor(j6c.u0(i, f6cVar));
            }
            float M = cm.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                T0 = j6c.i0;
            } else {
                T0 = j6c.T0(f6cVar);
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
        t3b t3bVar = this.b;
        int textHeight = (i6 - t3bVar.getTextHeight()) / 2;
        if (on6.a0) {
            i5 = cm.M(24.0f);
        } else {
            i5 = 0;
        }
        t3bVar.layout(i5, textHeight, t3bVar.getMeasuredWidth() + i5, t3bVar.getMeasuredHeight() + textHeight);
        t3b t3bVar2 = this.a;
        int textHeight2 = (i6 - t3bVar2.getTextHeight()) / 2;
        if (!on6.a0) {
            M = cm.M(this.f);
        } else {
            M = cm.M(24.0f);
        }
        t3bVar2.layout(M, textHeight2, t3bVar2.getMeasuredWidth() + M, t3bVar2.getMeasuredHeight() + textHeight2);
        int M2 = cm.M(9.0f);
        boolean z2 = on6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = cm.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - cm.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = cm.M(48.0f);
        this.b.measure(wz8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
        this.a.measure(wz8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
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
