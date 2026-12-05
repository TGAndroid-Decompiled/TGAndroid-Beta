package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class tn6 extends FrameLayout {
    public final gta a;
    public final gta b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public tn6(Context context) {
        super(context);
        int i;
        this.e = 0;
        this.f = 71;
        gta gtaVar = new gta(context);
        this.a = gtaVar;
        jwb.W(gtaVar, lvb.G6, null);
        gtaVar.setTextSize(16);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        gtaVar.setGravity(i);
        addView(gtaVar);
        gta gtaVar2 = new gta(context);
        this.b = gtaVar2;
        jwb.W(gtaVar2, lvb.I6, null);
        gtaVar2.setTextSize(16);
        gtaVar2.setGravity(ag6.a0 ? 3 : 5);
        addView(gtaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        jwb.s(imageView, lvb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        gta gtaVar = this.a;
        jwb.W(gtaVar, i2, null);
        gtaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        jwb.s(imageView, i, null, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = pl.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return pl.M(56.0f);
    }

    public gta getTextView() {
        return this.a;
    }

    public gta getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint;
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                lvb.k0.setColor(lvb.w0(null, i, false));
            }
            float M = pl.M(this.f);
            float measuredHeight = getMeasuredHeight() - 1;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.e != 0) {
                paint = lvb.k0;
            } else {
                paint = lvb.j0;
            }
            canvas.drawLine(M, measuredHeight, measuredWidth, measuredHeight2, paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int M;
        int measuredWidth;
        int i6 = i4 - i2;
        int i7 = i3 - i;
        gta gtaVar = this.b;
        int textHeight = (i6 - gtaVar.getTextHeight()) / 2;
        if (ag6.a0) {
            i5 = pl.M(24.0f);
        } else {
            i5 = 0;
        }
        gtaVar.layout(i5, textHeight, gtaVar.getMeasuredWidth() + i5, gtaVar.getMeasuredHeight() + textHeight);
        gta gtaVar2 = this.a;
        int textHeight2 = (i6 - gtaVar2.getTextHeight()) / 2;
        if (!ag6.a0) {
            M = pl.M(this.f);
        } else {
            M = pl.M(24.0f);
        }
        gtaVar2.layout(M, textHeight2, gtaVar2.getMeasuredWidth() + M, gtaVar2.getMeasuredHeight() + textHeight2);
        int M2 = pl.M(9.0f);
        boolean z2 = ag6.a0;
        ImageView imageView = this.c;
        if (!z2) {
            measuredWidth = pl.M(21.0f);
        } else {
            measuredWidth = (i7 - imageView.getMeasuredWidth()) - pl.M(21.0f);
        }
        imageView.layout(measuredWidth, M2, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = pl.M(48.0f);
        this.b.measure(xq8.f(24.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
        this.a.measure(xq8.f(this.f + 24, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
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
