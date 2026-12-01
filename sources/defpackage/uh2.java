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
public final class uh2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public uh2(Context context, ysb ysbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                tmb tmbVar = new tmb(context, 70, 0);
                frameLayout.addView(tmbVar, uxe.c(-1.0f, -1));
                ixc ixcVar = new ixc(170, context, false);
                this.b = ixcVar;
                ixcVar.setStarParticlesView(tmbVar);
                frameLayout.addView(ixcVar, uxe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                ixcVar.setPaused(false);
                addView(frameLayout, uxe.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                et2.s(textView, 1, 20.0f);
                int i = ctb.j5;
                aub.X(textView, i, ysbVar);
                textView.setGravity(17);
                addView(textView, uxe.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                aub.X(textView2, i, ysbVar);
                textView2.setGravity(17);
                addView(textView2, uxe.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new s3b(context, 70, 0), uxe.c(-1.0f, -1));
                ne0 ne0Var = new ne0(context);
                this.b = ne0Var;
                ne0Var.setRoundRadius(gl.M(50.0f));
                frameLayout2.addView(ne0Var, uxe.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, uxe.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                et2.s(textView3, 1, 20.0f);
                int i2 = ctb.j5;
                aub.X(textView3, i2, ysbVar);
                textView3.setGravity(17);
                addView(textView3, uxe.t(-2, -2, 1, 0, 2, 0, 0));
                t96 t96Var = new t96(context, ysbVar);
                this.d = t96Var;
                aub.G(t96Var, ctb.Xc, ysbVar);
                t96Var.setTextSize(1, 14.0f);
                aub.X(t96Var, i2, ysbVar);
                t96Var.setGravity(17);
                addView(t96Var, uxe.t(-2, -2, 1, 0, 9, 0, 18));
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
                paint.setColor(ctb.v0(ctb.i5, pVar.e0));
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
                u69 u69Var = (u69) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int y = m00.y(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), gl.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) u69Var.getLayoutParams();
                    if (y < gl.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (u69Var.getVisibility() != i3) {
                        u69Var.setVisibility(i3);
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

    public uh2(p pVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = pVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public uh2(Context context, TextView textView, TextView textView2, u69 u69Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = u69Var;
    }

    public uh2(vh2 vh2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = ctb.G6;
        ysb ysbVar = vh2Var.b;
        ctb.v0(i2, ysbVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            aub.s(imageView, i2, ysbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        hn hnVar = new hn(context, false, true, false);
        this.c = hnVar;
        hnVar.setTextSize(gl.M(13.0f));
        aub.U(hnVar, i2, ysbVar);
        hnVar.setIncludeFontPadding(false);
        hnVar.setTypeface(gl.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        aub.x(this, mutate, i2, ysbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (ve6.a0) {
            addView(view, uxe.t(16, 16, 16, 11, 0, 3, 0));
            addView(hnVar, uxe.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, uxe.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, uxe.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(hnVar, uxe.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, uxe.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = ctb.i6;
        Drawable Y = ctb.Y(ctb.v0(i3, ysbVar), 16, 16);
        wtb M = aub.M(i3);
        setBackground(Y);
        aub.j(this, Y, null, M, ysbVar);
        setClickable(true);
    }

    public uh2(LaunchActivity launchActivity, int i, pv9 pv9Var, zl0 zl0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(gl.M(17.0f), gl.M(17.0f), gl.M(17.0f), gl.M(17.0f));
        ul0 c = pv9Var.c(imageView, zl0Var, false);
        yo8.r(c, gl.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) ctb.h0(gl.M(52.0f), 0, yn2.o(-1, 51)), gl.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, uxe.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, uxe.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    public uh2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                ne0 ne0Var = new ne0(context);
                this.b = ne0Var;
                ne0Var.setRoundRadius(gl.M(35.0f));
                addView(ne0Var, uxe.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(gl.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, uxe.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(gl.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, uxe.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
