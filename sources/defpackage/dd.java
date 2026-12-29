package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class dd extends FrameLayout {
    public final ule a;
    public final cg0 b;
    public final sd0 c;
    public final an d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final ImageView n;
    public boolean r;

    public dd(int i, ule uleVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        sd0 sd0Var = new sd0((ule) null);
        this.c = sd0Var;
        this.a = uleVar;
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(8.0f));
        sd0Var.r = nm.M(8.0f);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(cg0Var, euh.d(28, 28.0f, i2 | 16, 15.0f, 0.0f, 15.0f, 0.0f));
        an anVar = new an(nm.M(28.0f), 7, cg0Var, false);
        this.d = anVar;
        anVar.y = Integer.valueOf(i);
        LinearLayout j = y69.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(yle.u0(yle.A6, uleVar));
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView.setGravity(i3);
        j.addView(textView, euh.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(yle.u0(yle.s6, uleVar));
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        if (fj6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView2.setGravity(i4);
        j.addView(textView2, euh.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        boolean z = fj6.a0;
        if (z) {
            f = 56.0f;
        } else {
            f = 61.0f;
        }
        if (z) {
            f2 = 61.0f;
        } else {
            f2 = 56.0f;
        }
        addView(j, euh.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231010);
        int u0 = yle.u0(yle.vi, uleVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        if (fj6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        addView(imageView, euh.d(24, 24.0f, i5 | 16, 18.0f, 0.0f, 18.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232074);
        imageView2.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.g6, uleVar), mode));
        if (fj6.a0) {
            imageView2.setScaleX(-1.0f);
        }
        addView(imageView2, euh.d(24, 24.0f, (fj6.a0 ? 3 : 5) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(defpackage.t7d r10, java.lang.String r11, boolean r12, boolean r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd.a(t7d, java.lang.String, boolean, boolean, boolean, boolean):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.b();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.r) {
            if (fj6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(61.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                i = nm.M(61.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, yle.V0(this.a));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(60.0f) + (this.r ? 1 : 0), 1073741824));
    }
}
