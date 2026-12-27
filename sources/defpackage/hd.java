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
public final class hd extends FrameLayout {
    public final krd a;
    public final vg0 b;
    public final je0 c;
    public final nn d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final ImageView n;
    public boolean r;

    public hd(int i, krd krdVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        je0 je0Var = new je0((krd) null);
        this.c = je0Var;
        this.a = krdVar;
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(8.0f));
        je0Var.r = an.M(8.0f);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(vg0Var, tzg.d(28, 28.0f, i2 | 16, 15.0f, 0.0f, 15.0f, 0.0f));
        nn nnVar = new nn(an.M(28.0f), 7, vg0Var, false);
        this.d = nnVar;
        nnVar.y = Integer.valueOf(i);
        LinearLayout j = de9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(ord.u0(ord.A6, krdVar));
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView.setGravity(i3);
        j.addView(textView, tzg.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(ord.u0(ord.s6, krdVar));
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        if (qo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView2.setGravity(i4);
        j.addView(textView2, tzg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        boolean z = qo6.a0;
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
        addView(j, tzg.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231010);
        int u0 = ord.u0(ord.vi, krdVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        if (qo6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        addView(imageView, tzg.d(24, 24.0f, i5 | 16, 18.0f, 0.0f, 18.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232074);
        imageView2.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.g6, krdVar), mode));
        if (qo6.a0) {
            imageView2.setScaleX(-1.0f);
        }
        addView(imageView2, tzg.d(24, 24.0f, (qo6.a0 ? 3 : 5) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
        setWillNotDraw(false);
    }

    public final void a(org.telegram.tgnet.tl.TL_agent.agentProvider r10, java.lang.String r11, boolean r12, boolean r13, boolean r14, boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd.a(org.telegram.tgnet.tl.TL_agent$agentProvider, java.lang.String, boolean, boolean, boolean, boolean):void");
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
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(61.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(61.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ord.V0(this.a));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(60.0f) + (this.r ? 1 : 0), 1073741824));
    }
}
