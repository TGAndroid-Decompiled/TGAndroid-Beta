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
public final class ah2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public ah2(Context context, kqb kqbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                gkb gkbVar = new gkb(context, 70, 0);
                frameLayout.addView(gkbVar, que.c(-1.0f, -1));
                uuc uucVar = new uuc(170, context, false);
                this.b = uucVar;
                uucVar.setStarParticlesView(gkbVar);
                frameLayout.addView(uucVar, que.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                uucVar.setPaused(false);
                addView(frameLayout, que.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                ks2.t(textView, 1, 20.0f);
                int i = pqb.j5;
                nrb.X(textView, i, kqbVar);
                textView.setGravity(17);
                addView(textView, que.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                nrb.X(textView2, i, kqbVar);
                textView2.setGravity(17);
                addView(textView2, que.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new i1b(context, 70, 0), que.c(-1.0f, -1));
                de0 de0Var = new de0(context);
                this.b = de0Var;
                de0Var.setRoundRadius(gl.M(50.0f));
                frameLayout2.addView(de0Var, que.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, que.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                ks2.t(textView3, 1, 20.0f);
                int i2 = pqb.j5;
                nrb.X(textView3, i2, kqbVar);
                textView3.setGravity(17);
                addView(textView3, que.t(-2, -2, 1, 0, 2, 0, 0));
                s76 s76Var = new s76(context, kqbVar);
                this.d = s76Var;
                nrb.G(s76Var, pqb.Xc, kqbVar);
                s76Var.setTextSize(1, 14.0f);
                nrb.X(s76Var, i2, kqbVar);
                s76Var.setGravity(17);
                addView(s76Var, que.t(-2, -2, 1, 0, 9, 0, 18));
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
                paint.setColor(pqb.v0(pqb.i5, pVar.e0));
                int left = pVar.F[0].getLeft() - gl.M(13.0f);
                float M = gl.M(91.0f);
                c7 c7Var = pVar.G;
                if (c7Var.getVisibility() == 0) {
                    f = c7Var.getAlpha() * gl.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, gl.M(5.0f), left + ((int) (M + f)), gl.M(37.0f));
                canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), paint);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                m49 m49Var = (m49) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int y = b00.y(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), gl.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m49Var.getLayoutParams();
                    if (y < gl.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (m49Var.getVisibility() != i3) {
                        m49Var.setVisibility(i3);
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

    public ah2(p pVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = pVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public ah2(Context context, TextView textView, TextView textView2, m49 m49Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = m49Var;
    }

    public ah2(bh2 bh2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = pqb.G6;
        kqb kqbVar = bh2Var.b;
        pqb.v0(i2, kqbVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        hn hnVar = new hn(context, false, true, false);
        this.c = hnVar;
        hnVar.setTextSize(gl.M(13.0f));
        nrb.U(hnVar, i2, kqbVar);
        hnVar.setIncludeFontPadding(false);
        hnVar.setTypeface(gl.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        nrb.x(this, mutate, i2, kqbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (sc6.a0) {
            addView(view, que.t(16, 16, 16, 11, 0, 3, 0));
            addView(hnVar, que.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, que.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, que.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(hnVar, que.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, que.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = pqb.i6;
        Drawable Y = pqb.Y(pqb.v0(i3, kqbVar), 16, 16);
        jrb M = nrb.M(i3);
        setBackground(Y);
        nrb.j(this, Y, null, M, kqbVar);
        setClickable(true);
    }

    public ah2(LaunchActivity launchActivity, int i, gt9 gt9Var, ol0 ol0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(gl.M(17.0f), gl.M(17.0f), gl.M(17.0f), gl.M(17.0f));
        jl0 c = gt9Var.c(imageView, ol0Var, false);
        km8.r(c, gl.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) pqb.h0(gl.M(52.0f), 0, en2.o(-1, 51)), gl.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, que.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, que.t(-2, -2, 1, 0, 6, 0, 0));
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
                de0 de0Var = new de0(context);
                this.b = de0Var;
                de0Var.setRoundRadius(gl.M(35.0f));
                addView(de0Var, que.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(gl.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, que.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(gl.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, que.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
