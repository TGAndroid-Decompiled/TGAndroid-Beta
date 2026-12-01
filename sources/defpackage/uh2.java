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

    public uh2(Context context, atb atbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                umb umbVar = new umb(context, 70, 0);
                frameLayout.addView(umbVar, vxe.c(-1.0f, -1));
                jxc jxcVar = new jxc(170, context, false);
                this.b = jxcVar;
                jxcVar.setStarParticlesView(umbVar);
                frameLayout.addView(jxcVar, vxe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                jxcVar.setPaused(false);
                addView(frameLayout, vxe.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                et2.s(textView, 1, 20.0f);
                int i = etb.j5;
                cub.X(textView, i, atbVar);
                textView.setGravity(17);
                addView(textView, vxe.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                cub.X(textView2, i, atbVar);
                textView2.setGravity(17);
                addView(textView2, vxe.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new t3b(context, 70, 0), vxe.c(-1.0f, -1));
                ne0 ne0Var = new ne0(context);
                this.b = ne0Var;
                ne0Var.setRoundRadius(gl.M(50.0f));
                frameLayout2.addView(ne0Var, vxe.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, vxe.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                et2.s(textView3, 1, 20.0f);
                int i2 = etb.j5;
                cub.X(textView3, i2, atbVar);
                textView3.setGravity(17);
                addView(textView3, vxe.t(-2, -2, 1, 0, 2, 0, 0));
                t96 t96Var = new t96(context, atbVar);
                this.d = t96Var;
                cub.G(t96Var, etb.Xc, atbVar);
                t96Var.setTextSize(1, 14.0f);
                cub.X(t96Var, i2, atbVar);
                t96Var.setGravity(17);
                addView(t96Var, vxe.t(-2, -2, 1, 0, 9, 0, 18));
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
                paint.setColor(etb.v0(etb.i5, pVar.e0));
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
                w69 w69Var = (w69) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int y = m00.y(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), gl.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) w69Var.getLayoutParams();
                    if (y < gl.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (w69Var.getVisibility() != i3) {
                        w69Var.setVisibility(i3);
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

    public uh2(vh2 vh2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = etb.G6;
        atb atbVar = vh2Var.b;
        etb.v0(i2, atbVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            cub.s(imageView, i2, atbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        hn hnVar = new hn(context, false, true, false);
        this.c = hnVar;
        hnVar.setTextSize(gl.M(13.0f));
        cub.U(hnVar, i2, atbVar);
        hnVar.setIncludeFontPadding(false);
        hnVar.setTypeface(gl.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
        cub.x(this, mutate, i2, atbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (ue6.a0) {
            addView(view, vxe.t(16, 16, 16, 11, 0, 3, 0));
            addView(hnVar, vxe.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, vxe.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, vxe.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(hnVar, vxe.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, vxe.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = etb.i6;
        Drawable Y = etb.Y(etb.v0(i3, atbVar), 16, 16);
        ytb M = cub.M(i3);
        setBackground(Y);
        cub.j(this, Y, null, M, atbVar);
        setClickable(true);
    }

    public uh2(Context context, TextView textView, TextView textView2, w69 w69Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = w69Var;
    }

    public uh2(LaunchActivity launchActivity, int i, qv9 qv9Var, zl0 zl0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(gl.M(17.0f), gl.M(17.0f), gl.M(17.0f), gl.M(17.0f));
        ul0 c = qv9Var.c(imageView, zl0Var, false);
        zo8.r(c, gl.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) etb.h0(gl.M(52.0f), 0, yn2.o(-1, 51)), gl.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, vxe.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, vxe.t(-2, -2, 1, 0, 6, 0, 0));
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
                addView(ne0Var, vxe.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(gl.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, vxe.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(gl.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, vxe.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
