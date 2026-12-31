package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class vbb extends LinearLayout {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public vbb(Context context, wue wueVar, hyf hyfVar, hyf hyfVar2) {
        super(context);
        this.b = wueVar;
        this.f = hyfVar2;
        setOrientation(1);
        setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = ave.X5;
        int u0 = ave.u0(i, wueVar);
        int u02 = ave.u0(i, wueVar);
        int i2 = ave.c6;
        Drawable X = ave.X(u0, ave.s(u02, ave.u0(i2, wueVar)), 20, 20);
        xve M = bwe.M(i);
        xve p = bwe.p(i, i2);
        frameLayout.setBackground(X);
        bwe.j(frameLayout, X, M, p, wueVar);
        addView(frameLayout, g2i.o(-1, 72));
        frameLayout.addView(vei.g(context, 44), g2i.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, g2i.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pm.o());
        bwe.X(textView, ave.A6, wueVar);
        linearLayout.addView(textView, g2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, g2i.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131230879);
        bwe.s(imageView, ave.t6, wueVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, g2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        aa6 aa6Var = new aa6(context, wueVar);
        this.e = aa6Var;
        aa6Var.setTextSize(1, 14.0f);
        bwe.X(aa6Var, ave.v6, wueVar);
        bwe.G(aa6Var, ave.xi, wueVar);
        addView(aa6Var, g2i.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new p4f(hyfVar, (byte) 10));
    }

    public final void a(defpackage.avd r17, long r18, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vbb.a(avd, long, boolean):void");
    }

    public final void b(RectF rectF, int i) {
        FrameLayout frameLayout;
        wbb wbbVar = (wbb) this.f;
        if (i <= -1) {
            frameLayout = wbbVar.b;
        } else if (i >= 1) {
            frameLayout = wbbVar.f;
        } else {
            frameLayout = wbbVar.d;
        }
        rectF.set(frameLayout.getLeft(), frameLayout.getBottom() - pm.M(30.0f), frameLayout.getRight(), frameLayout.getBottom());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                wbb wbbVar = (wbb) this.f;
                RectF rectF = (RectF) this.b;
                b(rectF, (int) Math.floor(wbbVar.r));
                int ceil = (int) Math.ceil(wbbVar.r);
                RectF rectF2 = (RectF) this.c;
                b(rectF2, ceil);
                float f = wbbVar.r;
                float floor = f - ((float) Math.floor(f));
                RectF rectF3 = (RectF) this.d;
                pm.Z1(floor, rectF, rectF2, rectF3);
                Paint paint = (Paint) this.e;
                paint.setColor(ave.q1(0.15f, en2.f(wbbVar.n, -1, -16777216)));
                canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint);
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    public vbb(wbb wbbVar, Activity activity) {
        super(activity);
        this.f = wbbVar;
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Paint(1);
    }
}
