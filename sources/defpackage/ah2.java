package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.q;
import org.telegram.ui.LaunchActivity;
public final class ah2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public ah2(Context context, wue wueVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                xoe xoeVar = new xoe(context, 70, 0);
                frameLayout.addView(xoeVar, g2i.c(-1.0f, -1));
                b1g b1gVar = new b1g(170, context, false);
                this.b = b1gVar;
                b1gVar.setStarParticlesView(xoeVar);
                frameLayout.addView(b1gVar, g2i.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                b1gVar.setPaused(false);
                addView(frameLayout, g2i.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                os2.t(textView, 1, 20.0f);
                int i = ave.d5;
                bwe.X(textView, i, wueVar);
                textView.setGravity(17);
                addView(textView, g2i.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                bwe.X(textView2, i, wueVar);
                textView2.setGravity(17);
                addView(textView2, g2i.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new t1b(context, 70, 0), g2i.c(-1.0f, -1));
                wf0 wf0Var = new wf0(context);
                this.b = wf0Var;
                wf0Var.setRoundRadius(pm.M(50.0f));
                frameLayout2.addView(wf0Var, g2i.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, g2i.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                os2.t(textView3, 1, 20.0f);
                int i2 = ave.d5;
                bwe.X(textView3, i2, wueVar);
                textView3.setGravity(17);
                addView(textView3, g2i.t(-2, -2, 1, 0, 2, 0, 0));
                aa6 aa6Var = new aa6(context, wueVar);
                this.d = aa6Var;
                bwe.G(aa6Var, ave.Rc, wueVar);
                aa6Var.setTextSize(1, 14.0f);
                bwe.X(aa6Var, i2, wueVar);
                aa6Var.setGravity(17);
                addView(aa6Var, g2i.t(-2, -2, 1, 0, 9, 0, 18));
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        switch (this.a) {
            case 1:
                RectF rectF = (RectF) this.b;
                Paint paint = (Paint) this.c;
                q qVar = (q) this.d;
                paint.setColor(ave.u0(ave.c5, qVar.h0));
                int left = qVar.I[0].getLeft() - pm.M(13.0f);
                float M = pm.M(91.0f);
                e7 e7Var = qVar.J;
                if (e7Var.getVisibility() == 0) {
                    f = e7Var.getAlpha() * pm.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, pm.M(5.0f), left + ((int) (M + f)), pm.M(37.0f));
                canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        switch (this.a) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                d79 d79Var = (d79) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int z = c50.z(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), pm.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) d79Var.getLayoutParams();
                    if (z < pm.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (d79Var.getVisibility() != i3) {
                        d79Var.setVisibility(i3);
                    }
                    int max = Math.max(0, z);
                    layoutParams.height = max;
                    layoutParams.width = max;
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        switch (this.a) {
            case 5:
                ((ImageView) this.b).setOnClickListener(onClickListener);
                return;
            default:
                super.setOnClickListener(onClickListener);
                return;
        }
    }

    public ah2(q qVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = qVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public ah2(bh2 bh2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = ave.A6;
        wue wueVar = bh2Var.b;
        ave.u0(i2, wueVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            bwe.s(imageView, i2, wueVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        xo xoVar = new xo(context, false, true, false);
        this.c = xoVar;
        xoVar.setTextSize(pm.M(13.0f));
        bwe.U(xoVar, i2, wueVar);
        xoVar.setIncludeFontPadding(false);
        xoVar.setTypeface(pm.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230875).mutate();
        bwe.x(this, mutate, i2, wueVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (rf6.a0) {
            addView(view, g2i.t(16, 16, 16, 11, 0, 3, 0));
            addView(xoVar, g2i.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, g2i.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, g2i.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(xoVar, g2i.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, g2i.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = ave.c6;
        Drawable W = ave.W(ave.u0(i3, wueVar), 16, 16);
        xve M = bwe.M(i3);
        setBackground(W);
        bwe.j(this, W, null, M, wueVar);
        setClickable(true);
    }

    public ah2(Context context, TextView textView, TextView textView2, d79 d79Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = d79Var;
    }

    public ah2(LaunchActivity launchActivity, int i, yu9 yu9Var, hn0 hn0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(pm.M(17.0f), pm.M(17.0f), pm.M(17.0f), pm.M(17.0f));
        cn0 c = yu9Var.c(imageView, hn0Var, false);
        qp8.s(c, pm.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) ave.g0(pm.M(52.0f), 0, en2.p(-1, 51)), pm.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, g2i.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, g2i.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    public ah2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                wf0 wf0Var = new wf0(context);
                this.b = wf0Var;
                wf0Var.setRoundRadius(pm.M(35.0f));
                addView(wf0Var, g2i.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(pm.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, g2i.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(pm.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, g2i.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
