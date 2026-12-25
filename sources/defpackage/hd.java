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
    public final z6c a;
    public final yg0 b;
    public final le0 c;
    public final pn d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final ImageView n;
    public boolean r;

    public hd(int i, z6c z6cVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        le0 le0Var = new le0((z6c) null);
        this.c = le0Var;
        this.a = z6cVar;
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(8.0f));
        le0Var.r = cn.M(8.0f);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(yg0Var, eff.d(28, 28.0f, i2 | 16, 15.0f, 0.0f, 15.0f, 0.0f));
        pn pnVar = new pn(cn.M(28.0f), 7, yg0Var, false);
        this.d = pnVar;
        pnVar.y = Integer.valueOf(i);
        LinearLayout j = hd9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(d7c.u0(d7c.A6, z6cVar));
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView.setGravity(i3);
        j.addView(textView, eff.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(d7c.u0(d7c.s6, z6cVar));
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        if (uo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView2.setGravity(i4);
        j.addView(textView2, eff.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        boolean z = uo6.a0;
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
        addView(j, eff.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231010);
        int u0 = d7c.u0(d7c.vi, z6cVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u0, mode));
        if (uo6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        addView(imageView, eff.d(24, 24.0f, i5 | 16, 18.0f, 0.0f, 18.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232074);
        imageView2.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.g6, z6cVar), mode));
        if (uo6.a0) {
            imageView2.setScaleX(-1.0f);
        }
        addView(imageView2, eff.d(24, 24.0f, (uo6.a0 ? 3 : 5) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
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
            if (uo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(61.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (uo6.a0) {
                i = cn.M(61.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, d7c.V0(this.a));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(60.0f) + (this.r ? 1 : 0), 1073741824));
    }
}
