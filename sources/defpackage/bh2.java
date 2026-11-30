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
import org.telegram.ui.Components.p;
import org.telegram.ui.LaunchActivity;
public final class bh2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public bh2(Context context, trb trbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                olb olbVar = new olb(context, 70, 0);
                frameLayout.addView(olbVar, rwe.c(-1.0f, -1));
                ewc ewcVar = new ewc(170, context, false);
                this.b = ewcVar;
                ewcVar.setStarParticlesView(olbVar);
                frameLayout.addView(ewcVar, rwe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                ewcVar.setPaused(false);
                addView(frameLayout, rwe.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                ls2.s(textView, 1, 20.0f);
                int i = xrb.j5;
                vsb.X(textView, i, trbVar);
                textView.setGravity(17);
                addView(textView, rwe.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                vsb.X(textView2, i, trbVar);
                textView2.setGravity(17);
                addView(textView2, rwe.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new o2b(context, 70, 0), rwe.c(-1.0f, -1));
                de0 de0Var = new de0(context);
                this.b = de0Var;
                de0Var.setRoundRadius(hl.M(50.0f));
                frameLayout2.addView(de0Var, rwe.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, rwe.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                ls2.s(textView3, 1, 20.0f);
                int i2 = xrb.j5;
                vsb.X(textView3, i2, trbVar);
                textView3.setGravity(17);
                addView(textView3, rwe.t(-2, -2, 1, 0, 2, 0, 0));
                v86 v86Var = new v86(context, trbVar);
                this.d = v86Var;
                vsb.G(v86Var, xrb.Xc, trbVar);
                v86Var.setTextSize(1, 14.0f);
                vsb.X(v86Var, i2, trbVar);
                v86Var.setGravity(17);
                addView(v86Var, rwe.t(-2, -2, 1, 0, 9, 0, 18));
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
                p pVar = (p) this.d;
                paint.setColor(xrb.v0(xrb.i5, pVar.e0));
                int left = pVar.F[0].getLeft() - hl.M(13.0f);
                float M = hl.M(91.0f);
                c7 c7Var = pVar.G;
                if (c7Var.getVisibility() == 0) {
                    f = c7Var.getAlpha() * hl.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, hl.M(5.0f), left + ((int) (M + f)), hl.M(37.0f));
                canvas.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), paint);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                s59 s59Var = (s59) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int y = b00.y(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), hl.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) s59Var.getLayoutParams();
                    if (y < hl.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (s59Var.getVisibility() != i3) {
                        s59Var.setVisibility(i3);
                    }
                    int max = Math.max(0, y);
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

    public bh2(p pVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = pVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public bh2(Context context, TextView textView, TextView textView2, s59 s59Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = s59Var;
    }

    public bh2(ch2 ch2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = xrb.G6;
        trb trbVar = ch2Var.b;
        xrb.v0(i2, trbVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            vsb.s(imageView, i2, trbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        in inVar = new in(context, false, true, false);
        this.c = inVar;
        inVar.setTextSize(hl.M(13.0f));
        vsb.U(inVar, i2, trbVar);
        inVar.setIncludeFontPadding(false);
        inVar.setTypeface(hl.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        vsb.x(this, mutate, i2, trbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (xd6.a0) {
            addView(view, rwe.t(16, 16, 16, 11, 0, 3, 0));
            addView(inVar, rwe.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, rwe.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, rwe.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(inVar, rwe.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, rwe.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = xrb.i6;
        Drawable Y = xrb.Y(xrb.v0(i3, trbVar), 16, 16);
        rsb M = vsb.M(i3);
        setBackground(Y);
        vsb.j(this, Y, null, M, trbVar);
        setClickable(true);
    }

    public bh2(LaunchActivity launchActivity, int i, nu9 nu9Var, ol0 ol0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(hl.M(17.0f), hl.M(17.0f), hl.M(17.0f), hl.M(17.0f));
        jl0 c = nu9Var.c(imageView, ol0Var, false);
        tn8.r(c, hl.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) xrb.h0(hl.M(52.0f), 0, fn2.o(-1, 51)), hl.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, rwe.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, rwe.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    public bh2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                de0 de0Var = new de0(context);
                this.b = de0Var;
                de0Var.setRoundRadius(hl.M(35.0f));
                addView(de0Var, rwe.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(hl.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, rwe.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(hl.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, rwe.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
