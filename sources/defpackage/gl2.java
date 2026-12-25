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
public final class gl2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public gl2(Context context, z6c z6cVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                v0c v0cVar = new v0c(context, 70, 0);
                frameLayout.addView(v0cVar, eff.c(-1.0f, -1));
                ded dedVar = new ded(170, context, false);
                this.b = dedVar;
                dedVar.setStarParticlesView(v0cVar);
                frameLayout.addView(dedVar, eff.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                dedVar.setPaused(false);
                addView(frameLayout, eff.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                yw2.t(textView, 1, 20.0f);
                int i = d7c.d5;
                f8c.X(textView, i, z6cVar);
                textView.setGravity(17);
                addView(textView, eff.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                f8c.X(textView2, i, z6cVar);
                textView2.setGravity(17);
                addView(textView2, eff.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new jhb(context, 70, 0), eff.c(-1.0f, -1));
                yg0 yg0Var = new yg0(context);
                this.b = yg0Var;
                yg0Var.setRoundRadius(cn.M(50.0f));
                frameLayout2.addView(yg0Var, eff.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, eff.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                yw2.t(textView3, 1, 20.0f);
                int i2 = d7c.d5;
                f8c.X(textView3, i2, z6cVar);
                textView3.setGravity(17);
                addView(textView3, eff.t(-2, -2, 1, 0, 2, 0, 0));
                tj6 tj6Var = new tj6(context, z6cVar);
                this.d = tj6Var;
                f8c.G(tj6Var, d7c.Rc, z6cVar);
                tj6Var.setTextSize(1, 14.0f);
                f8c.X(tj6Var, i2, z6cVar);
                tj6Var.setGravity(17);
                addView(tj6Var, eff.t(-2, -2, 1, 0, 9, 0, 18));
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
                paint.setColor(d7c.u0(d7c.c5, qVar.h0));
                int left = qVar.I[0].getLeft() - cn.M(13.0f);
                float M = cn.M(91.0f);
                e7 e7Var = qVar.J;
                if (e7Var.getVisibility() == 0) {
                    f = e7Var.getAlpha() * cn.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, cn.M(5.0f), left + ((int) (M + f)), cn.M(37.0f));
                canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), paint);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                yi9 yi9Var = (yi9) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int z = y50.z(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), cn.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) yi9Var.getLayoutParams();
                    if (z < cn.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (yi9Var.getVisibility() != i3) {
                        yi9Var.setVisibility(i3);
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

    public gl2(q qVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = qVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public gl2(hl2 hl2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = d7c.A6;
        z6c z6cVar = hl2Var.b;
        d7c.u0(i2, z6cVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        kp kpVar = new kp(context, false, true, false);
        this.c = kpVar;
        kpVar.setTextSize(cn.M(13.0f));
        f8c.U(kpVar, i2, z6cVar);
        kpVar.setIncludeFontPadding(false);
        kpVar.setTypeface(cn.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230875).mutate();
        f8c.x(this, mutate, i2, z6cVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (uo6.a0) {
            addView(view, eff.t(16, 16, 16, 11, 0, 3, 0));
            addView(kpVar, eff.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, eff.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, eff.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(kpVar, eff.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, eff.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = d7c.c6;
        Drawable W = d7c.W(d7c.u0(i3, z6cVar), 16, 16);
        b8c M = f8c.M(i3);
        setBackground(W);
        f8c.j(this, W, null, M, z6cVar);
        setClickable(true);
    }

    public gl2(Context context, TextView textView, TextView textView2, yi9 yi9Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = yi9Var;
    }

    public gl2(LaunchActivity launchActivity, int i, x7a x7aVar, mo0 mo0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(cn.M(17.0f), cn.M(17.0f), cn.M(17.0f), cn.M(17.0f));
        ho0 c = x7aVar.c(imageView, mo0Var, false);
        k09.s(c, cn.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) d7c.g0(cn.M(52.0f), 0, mr2.p(-1, 51)), cn.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, eff.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, eff.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    public gl2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                yg0 yg0Var = new yg0(context);
                this.b = yg0Var;
                yg0Var.setRoundRadius(cn.M(35.0f));
                addView(yg0Var, eff.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(cn.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, eff.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(cn.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, eff.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
